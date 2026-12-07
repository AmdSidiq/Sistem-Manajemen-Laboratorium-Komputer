package com.pbo.sistemmanajemenlab.view;

import com.pbo.sistemmanajemenlab.model.JadwalPenggunaan;
import com.pbo.sistemmanajemenlab.model.Ruangan;
import com.pbo.sistemmanajemenlab.model.RuanganModel;
import javafx.beans.property.SimpleStringProperty;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;
import javafx.scene.text.Text;
import javafx.util.StringConverter;

/** Tampilan JavaFX untuk pengelolaan penggunaan dan jadwal laboratorium. */
public class JadwalPenggunaanView {
    private static final double PADDING_UTAMA = 15.0;
    private static final double PADDING_PANEL = 12.0;
    private static final double SPACING_UTAMA = 12.0;
    private static final double SPACING_FORM = 10.0;
    private static final double TINGGI_TABEL = 260.0;
    private static final double PADDING_KOLOM_TABEL = 30.0;
    private static final String STYLE_PANEL = "-fx-border-color: #CCCCCC; -fx-border-radius: 5; -fx-background-color: #F9F9F9; -fx-background-radius: 5;";
    private final VBox root;
    private final Button btnKembaliRuangan = new Button("← Ruangan Lab");
    private final TextField txtCari = new TextField();
    private final Button btnCari = new Button("Cari");
    private final Button btnResetCari = new Button("Tampilkan Semua");
    private final TextField txtId = new TextField();
    private final DatePicker dpTanggal = new DatePicker(LocalDate.now());
    private final TextField txtWaktuMulai = new TextField();
    private final TextField txtDurasi = new TextField();
    private final ComboBox<Ruangan> cmbRuangan;
    private final TextField txtNamaPeminjam = new TextField();
    private final TextField txtKeterangan = new TextField();
    private final Button btnTambah = new Button("Tambah");
    private final Button btnEdit = new Button("Edit");
    private final Button btnHapus = new Button("Hapus");
    private final Button btnReset = new Button("Reset");
    private final VBox panelForm;
    private final TableView<JadwalPenggunaan> tableJadwal = new TableView<>();
    private static final DateTimeFormatter JAM = DateTimeFormatter.ofPattern("HH:mm");

    public JadwalPenggunaanView(RuanganModel ruanganModel) {
        cmbRuangan = new ComboBox<>(ruanganModel.getDaftarRuangan());
        Label judul = new Label("Pengelolaan Penggunaan dan Jadwal Laboratorium");
        judul.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        Label subjudul = new Label("Atur jadwal penggunaan ruangan dan hindari bentrok waktu.");
        subjudul.setStyle("-fx-text-fill: #666666;");
        VBox title = new VBox(4, judul, subjudul); title.setAlignment(Pos.CENTER); HBox.setHgrow(title, Priority.ALWAYS);
        btnKembaliRuangan.setStyle("-fx-background-color: #455A64; -fx-text-fill: white; -fx-font-weight: bold;");
        HBox header = new HBox(SPACING_FORM, btnKembaliRuangan, title); header.setAlignment(Pos.CENTER); header.setPadding(new Insets(5, 0, 5, 0));

        txtCari.setPromptText("Cari ID, tanggal, ruangan, atau peminjam..."); HBox.setHgrow(txtCari, Priority.ALWAYS);
        btnCari.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white; -fx-font-weight: bold;");
        btnResetCari.setStyle("-fx-background-color: #607D8B; -fx-text-fill: white;");
        HBox pencarian = new HBox(SPACING_FORM, new Label("Pencarian:"), txtCari, btnCari, btnResetCari);
        pencarian.setAlignment(Pos.CENTER_LEFT); pencarian.setPadding(new Insets(SPACING_FORM)); pencarian.setStyle(STYLE_PANEL);

        txtId.setEditable(false); txtId.setStyle("-fx-background-color: #EEEEEE;");
        txtWaktuMulai.setPromptText("HH:mm, contoh 08:00"); txtDurasi.setPromptText("Menit, contoh 120");
        cmbRuangan.setPromptText("-- Pilih Ruangan --");
        cmbRuangan.setPrefWidth(210.0);
        cmbRuangan.setConverter(new StringConverter<Ruangan>() {
            @Override public String toString(Ruangan ruangan) { return ruangan == null ? "" : ruangan.getNamaRuangan(); }
            @Override public Ruangan fromString(String nilai) { return null; }
        });
        txtNamaPeminjam.setPromptText("Nama peminjam"); txtKeterangan.setPromptText("Keperluan penggunaan");
        GridPane form = new GridPane(); form.setHgap(12); form.setVgap(SPACING_FORM);
        form.addRow(0, new Label("ID Jadwal:"), txtId, new Label("Tanggal:"), dpTanggal);
        form.addRow(1, new Label("Waktu Mulai:"), txtWaktuMulai, new Label("Durasi (menit):"), txtDurasi);
        form.addRow(2, new Label("Ruangan:"), cmbRuangan, new Label("Nama Peminjam:"), txtNamaPeminjam);
        form.add(new Label("Keterangan:"), 0, 3); form.add(txtKeterangan, 1, 3, 3, 1);
        btnTambah.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-weight: bold;");
        btnEdit.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white; -fx-font-weight: bold;");
        btnHapus.setStyle("-fx-background-color: #F44336; -fx-text-fill: white; -fx-font-weight: bold;");
        btnReset.setStyle("-fx-background-color: #FF9800; -fx-text-fill: white;");
        HBox tombol = new HBox(SPACING_FORM, btnTambah, btnEdit, btnHapus, btnReset);
        tombol.setAlignment(Pos.CENTER_LEFT); tombol.setPadding(new Insets(5, 0, 0, 0));
        Label judulForm = new Label("Form Jadwal Penggunaan"); judulForm.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
        panelForm = new VBox(SPACING_FORM, judulForm, form, tombol);
        panelForm.setPadding(new Insets(PADDING_PANEL)); panelForm.setStyle(STYLE_PANEL);
        konfigurasiTabel();
        root = new VBox(SPACING_UTAMA, header, pencarian, panelForm, tableJadwal); root.setPadding(new Insets(PADDING_UTAMA)); VBox.setVgrow(tableJadwal, Priority.ALWAYS);
    }

    @SuppressWarnings("unchecked") private void konfigurasiTabel() {
        tableJadwal.setPrefHeight(TINGGI_TABEL);
        tableJadwal.setColumnResizePolicy(TableView.UNCONSTRAINED_RESIZE_POLICY);
        tableJadwal.getColumns().addAll(kolom("ID", j -> j.getIdJadwal()), kolom("Tanggal", j -> j.getTanggal().toString()),
                kolom("Mulai", j -> j.getWaktuMulai().format(JAM)), kolom("Selesai", j -> j.getWaktuSelesai().format(JAM)),
                kolom("Durasi", j -> j.getDurasiMenit() + " menit"), kolom("Ruangan", JadwalPenggunaan::getRuangan),
                kolom("Peminjam", JadwalPenggunaan::getNamaPeminjam), kolom("Keterangan", JadwalPenggunaan::getKeterangan));
    }
    private TableColumn<JadwalPenggunaan, String> kolom(String nama, java.util.function.Function<JadwalPenggunaan, String> nilai) {
        TableColumn<JadwalPenggunaan, String> kolom = new TableColumn<>(nama); kolom.setCellValueFactory(d -> new SimpleStringProperty(nilai.apply(d.getValue()))); return kolom;
    }
    /** Menyesuaikan lebar tabel dengan isi kolom, sama seperti halaman lain. */
    public void sesuaikanLebarKolom() {
        for (TableColumn<JadwalPenggunaan, ?> kolom : tableJadwal.getColumns()) {
            double lebar = new Text(kolom.getText()).getLayoutBounds().getWidth();
            for (int i = 0; i < tableJadwal.getItems().size(); i++) {
                Object nilai = kolom.getCellData(i);
                if (nilai != null) lebar = Math.max(lebar, new Text(nilai.toString()).getLayoutBounds().getWidth());
            }
            kolom.setPrefWidth(lebar + PADDING_KOLOM_TABEL);
            kolom.setMinWidth(lebar + PADDING_KOLOM_TABEL);
        }
    }
    public void resetForm(String id) { tableJadwal.getSelectionModel().clearSelection(); txtId.setText(id); dpTanggal.setValue(LocalDate.now()); txtWaktuMulai.clear(); txtDurasi.clear(); cmbRuangan.setValue(null); txtNamaPeminjam.clear(); txtKeterangan.clear(); }

    /**
     * Mengatur mode tampilan hanya-baca (Read-Only) dengan menyembunyikan form CRUD.
     *
     * @param readOnly true untuk mode Read-Only (misal Mahasiswa), false untuk CRUD penuh
     */
    public void aturAksesReadOnly(boolean readOnly) {
        panelForm.setVisible(!readOnly);
        panelForm.setManaged(!readOnly);
    }

    /**
     * Mengatur mode hak akses halaman Penggunaan &amp; Jadwal Lab: Read-Only, hanya Tambah, atau CRUD penuh.
     *
     * @param readOnly    true untuk menyembunyikan seluruh form CRUD (Kepala Lab / Mahasiswa)
     * @param hanyaTambah true untuk hanya menampilkan tombol Tambah (Petugas)
     */
    public void aturModeAkses(boolean readOnly, boolean hanyaTambah) {
        aturAksesReadOnly(readOnly);
        btnEdit.setVisible(!hanyaTambah);
        btnEdit.setManaged(!hanyaTambah);
        btnHapus.setVisible(!hanyaTambah);
        btnHapus.setManaged(!hanyaTambah);
        btnReset.setVisible(!hanyaTambah);
        btnReset.setManaged(!hanyaTambah);
    }
    public void tampilkanAlert(Alert.AlertType tipe, String judul, String pesan) { Alert a = new Alert(tipe); a.setTitle(judul); a.setHeaderText(null); a.setContentText(pesan); a.showAndWait(); }
    public boolean tampilkanKonfirmasi(String judul, String pesan) { Alert a = new Alert(Alert.AlertType.CONFIRMATION, pesan, ButtonType.OK, ButtonType.CANCEL); a.setTitle(judul); return a.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK; }
    public VBox getRoot() { return root; } public Button getBtnKembaliRuangan() { return btnKembaliRuangan; } public TextField getTxtCari() { return txtCari; } public Button getBtnCari() { return btnCari; } public Button getBtnResetCari() { return btnResetCari; } public TextField getTxtId() { return txtId; } public DatePicker getDpTanggal() { return dpTanggal; } public TextField getTxtWaktuMulai() { return txtWaktuMulai; } public TextField getTxtDurasi() { return txtDurasi; } public ComboBox<Ruangan> getCmbRuangan() { return cmbRuangan; } public TextField getTxtNamaPeminjam() { return txtNamaPeminjam; } public TextField getTxtKeterangan() { return txtKeterangan; } public Button getBtnTambah() { return btnTambah; } public Button getBtnEdit() { return btnEdit; } public Button getBtnHapus() { return btnHapus; } public Button getBtnReset() { return btnReset; } public TableView<JadwalPenggunaan> getTableJadwal() { return tableJadwal; }
}
