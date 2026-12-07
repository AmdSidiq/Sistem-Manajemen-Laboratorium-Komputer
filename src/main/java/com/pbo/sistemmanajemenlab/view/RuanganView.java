package com.pbo.sistemmanajemenlab.view;

import com.pbo.sistemmanajemenlab.model.Ruangan;
import com.pbo.sistemmanajemenlab.model.RuanganModel;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Text;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

/**
 * Lapisan View pada arsitektur MVC untuk halaman Pengelolaan Data Ruangan Laboratorium.
 * Menampilkan antarmuka JavaFX tanpa mengandung logika bisnis.
 */
public class RuanganView {

    private static final double PADDING_UTAMA = 15.0;
    private static final double PADDING_PANEL = 12.0;
    private static final double SPACING_UTAMA = 12.0;
    private static final double SPACING_FORM = 10.0;
    private static final double LEBAR_COMBO = 210.0;
    private static final double TINGGI_TABEL = 260.0;
    private static final double PADDING_KOLOM_TABEL = 30.0;

    private static final DateTimeFormatter FORMAT_TANGGAL = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    private static final String STYLE_PANEL = "-fx-border-color: #CCCCCC; -fx-border-radius: 5; -fx-background-color: #F9F9F9; -fx-background-radius: 5;";

    private final VBox root;
    private final Button btnKeDataAlat = new Button("← Data Alat");
    private final Button btnKeLaporanKerusakan = new Button("Laporan Kerusakan →");
    private final Button btnKeJadwalPenggunaan = new Button("Jadwal Penggunaan →");

    private final TextField txtCari = new TextField();
    private final Button btnCari = new Button("Cari");
    private final Button btnResetCari = new Button("Tampilkan Semua");

    private final DatePicker dpCekTanggal = new DatePicker(LocalDate.now());
    private final Button btnCekStatus = new Button("Cek Status Tanggal");

    private final TextField txtIdRuangan = new TextField();
    private final TextField txtNamaRuangan = new TextField();
    private final TextField txtKapasitas = new TextField();
    private final ComboBox<String> cmbKeterangan = new ComboBox<>(FXCollections.observableArrayList(
            RuanganModel.KETERANGAN_BAIK, RuanganModel.KETERANGAN_PERAWATAN, RuanganModel.KETERANGAN_PERBAIKAN));
    private final ComboBox<String> cmbStatus = new ComboBox<>(FXCollections.observableArrayList(
            RuanganModel.STATUS_TERSEDIA, RuanganModel.STATUS_DIPAKAI, RuanganModel.STATUS_DALAM_PERBAIKAN));
    private final DatePicker dpMulaiPerbaikan = new DatePicker();

    private final Button btnTambah = new Button("Tambah");
    private final Button btnEdit = new Button("Edit");
    private final Button btnHapus = new Button("Hapus");
    private final Button btnReset = new Button("Reset");

    private final TableView<Ruangan> tableRuangan = new TableView<>();

    /**
     * Membangun seluruh komponen GUI halaman Pengelolaan Data Ruangan Laboratorium.
     */
    public RuanganView() {
        HBox topBar = buatTopBar();
        VBox panelCariDanCek = buatPanelCariDanCek();
        VBox formBox = buatFormInput();
        konfigurasiTabel();

        root = new VBox(SPACING_UTAMA, topBar, panelCariDanCek, formBox, tableRuangan);
        root.setPadding(new Insets(PADDING_UTAMA));
        VBox.setVgrow(tableRuangan, Priority.ALWAYS);
    }

    private HBox buatTopBar() {
        btnKeDataAlat.setStyle("-fx-background-color: #455A64; -fx-text-fill: white; -fx-font-weight: bold;");
        btnKeLaporanKerusakan.setStyle("-fx-background-color: #E65100; -fx-text-fill: white; -fx-font-weight: bold;");
        btnKeJadwalPenggunaan.setStyle("-fx-background-color: #5E35B1; -fx-text-fill: white; -fx-font-weight: bold;");

        Label lblJudul = new Label("Manajemen Data Ruangan Laboratorium");
        lblJudul.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        Label lblSubjudul = new Label("Kelola Informasi Ruangan, Kapasitas, Perbaikan, dan Cek Status per Tanggal");
        lblSubjudul.setStyle("-fx-font-size: 12px; -fx-text-fill: #666666;");

        VBox titleBox = new VBox(4, lblJudul, lblSubjudul);
        titleBox.setAlignment(Pos.CENTER);
        HBox.setHgrow(titleBox, Priority.ALWAYS);

        HBox navigasiKanan = new HBox(8, btnKeLaporanKerusakan, btnKeJadwalPenggunaan);
        HBox topBar = new HBox(10, btnKeDataAlat, titleBox, navigasiKanan);
        topBar.setAlignment(Pos.CENTER);
        topBar.setPadding(new Insets(5, 0, 5, 0));
        return topBar;
    }

    private VBox buatPanelCariDanCek() {
        txtCari.setPromptText("Cari ruangan berdasarkan ID, nama ruangan, kapasitas, keterangan, atau status...");
        HBox.setHgrow(txtCari, Priority.ALWAYS);

        btnCari.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white; -fx-font-weight: bold;");
        btnResetCari.setStyle("-fx-background-color: #607D8B; -fx-text-fill: white;");

        HBox searchRow = new HBox(SPACING_FORM, new Label("Pencarian:"), txtCari, btnCari, btnResetCari);
        searchRow.setAlignment(Pos.CENTER_LEFT);

        dpCekTanggal.setPromptText("Pilih tanggal");
        btnCekStatus.setStyle("-fx-background-color: #009688; -fx-text-fill: white; -fx-font-weight: bold;");

        HBox cekStatusRow = new HBox(SPACING_FORM,
                new Label("Cek Status Ruangan Berdasarkan Tanggal:"), dpCekTanggal, btnCekStatus);
        cekStatusRow.setAlignment(Pos.CENTER_LEFT);

        VBox box = new VBox(8, searchRow, cekStatusRow);
        box.setPadding(new Insets(SPACING_FORM));
        box.setStyle(STYLE_PANEL);
        return box;
    }

    private VBox buatFormInput() {
        Label lblFormTitle = new Label("Form Data Ruangan");
        lblFormTitle.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

        txtIdRuangan.setPromptText("Otomatis saat tambah data");
        txtIdRuangan.setEditable(false);
        txtIdRuangan.setStyle("-fx-background-color: #EEEEEE;");

        txtNamaRuangan.setPromptText("Contoh: Lab Komputer 1");
        txtKapasitas.setPromptText("Contoh: 35");

        cmbKeterangan.setPromptText("-- Pilih Keterangan --");
        cmbKeterangan.setPrefWidth(LEBAR_COMBO);

        cmbStatus.setPromptText("-- Pilih Status --");
        cmbStatus.setPrefWidth(LEBAR_COMBO);

        dpMulaiPerbaikan.setPromptText("Opsional (jika diperbaiki)");

        GridPane grid = new GridPane();
        grid.setHgap(12);
        grid.setVgap(SPACING_FORM);

        grid.add(new Label("ID Ruangan:"), 0, 0);
        grid.add(txtIdRuangan, 1, 0);
        grid.add(new Label("Nama Ruangan:"), 2, 0);
        grid.add(txtNamaRuangan, 3, 0);

        grid.add(new Label("Kapasitas:"), 0, 1);
        grid.add(txtKapasitas, 1, 1);
        grid.add(new Label("Keterangan:"), 2, 1);
        grid.add(cmbKeterangan, 3, 1);

        grid.add(new Label("Status:"), 0, 2);
        grid.add(cmbStatus, 1, 2);
        grid.add(new Label("Mulai Perbaikan:"), 2, 2);
        grid.add(dpMulaiPerbaikan, 3, 2);

        btnTambah.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-weight: bold;");
        btnEdit.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white; -fx-font-weight: bold;");
        btnHapus.setStyle("-fx-background-color: #F44336; -fx-text-fill: white; -fx-font-weight: bold;");
        btnReset.setStyle("-fx-background-color: #FF9800; -fx-text-fill: white;");

        HBox tombolBox = new HBox(SPACING_FORM, btnTambah, btnEdit, btnHapus, btnReset);
        tombolBox.setAlignment(Pos.CENTER_LEFT);
        tombolBox.setPadding(new Insets(5, 0, 0, 0));

        VBox formBox = new VBox(SPACING_FORM, lblFormTitle, grid, tombolBox);
        formBox.setPadding(new Insets(PADDING_PANEL));
        formBox.setStyle(STYLE_PANEL);
        return formBox;
    }

    @SuppressWarnings("unchecked")
    private void konfigurasiTabel() {
        tableRuangan.setPrefHeight(TINGGI_TABEL);
        tableRuangan.setColumnResizePolicy(TableView.UNCONSTRAINED_RESIZE_POLICY);

        TableColumn<Ruangan, String> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getIdRuangan()));

        TableColumn<Ruangan, String> colNama = new TableColumn<>("Nama Ruangan");
        colNama.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getNamaRuangan()));

        TableColumn<Ruangan, String> colKapasitas = new TableColumn<>("Kapasitas");
        colKapasitas.setCellValueFactory(data -> new SimpleStringProperty(String.valueOf(data.getValue().getKapasitas())));
        colKapasitas.setStyle("-fx-alignment: CENTER;");

        TableColumn<Ruangan, String> colKeterangan = new TableColumn<>("Keterangan");
        colKeterangan.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getKeterangan()));

        TableColumn<Ruangan, String> colStatus = new TableColumn<>("Status");
        colStatus.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getStatus()));
        colStatus.setStyle("-fx-alignment: CENTER;");

        TableColumn<Ruangan, String> colPerbaikan = new TableColumn<>("Mulai Perbaikan");
        colPerbaikan.setCellValueFactory(data -> {
            LocalDate tgl = data.getValue().getTanggalMulaiPerbaikan();
            return new SimpleStringProperty(tgl != null ? tgl.format(FORMAT_TANGGAL) : "-");
        });
        colPerbaikan.setStyle("-fx-alignment: CENTER;");

        tableRuangan.getColumns().addAll(colId, colNama, colKapasitas, colKeterangan, colStatus, colPerbaikan);
    }

    /**
     * Menyesuaikan lebar seluruh kolom tabel secara otomatis agar teks terbaca jelas.
     */
    public void sesuaikanLebarKolom() {
        for (TableColumn<Ruangan, ?> col : tableRuangan.getColumns()) {
            Text textHeader = new Text(col.getText());
            double maxLebar = textHeader.getLayoutBounds().getWidth();

            for (int i = 0; i < tableRuangan.getItems().size(); i++) {
                Object cellData = col.getCellData(i);
                if (cellData != null) {
                    Text textCell = new Text(cellData.toString());
                    double lebarCell = textCell.getLayoutBounds().getWidth();
                    if (lebarCell > maxLebar) {
                        maxLebar = lebarCell;
                    }
                }
            }

            double lebarFinal = maxLebar + PADDING_KOLOM_TABEL;
            col.setPrefWidth(lebarFinal);
            col.setMinWidth(lebarFinal);
        }
    }

    /**
     * Mengosongkan seluruh isian form serta membersihkan seleksi tabel.
     *
     * @param idOtomatis ID ruangan berikutnya yang ditampilkan pada field ID
     */
    public void resetForm(String idOtomatis) {
        tableRuangan.getSelectionModel().clearSelection();
        txtIdRuangan.setText(idOtomatis);
        txtNamaRuangan.clear();
        txtKapasitas.clear();
        cmbKeterangan.setValue(null);
        cmbStatus.setValue(null);
        dpMulaiPerbaikan.setValue(null);
    }

    /**
     * Menampilkan dialog informasi, peringatan, atau error kepada pengguna.
     *
     * @param tipe  jenis dialog {@link Alert.AlertType}
     * @param judul judul dialog
     * @param pesan isi pesan yang ditampilkan
     */
    public void tampilkanAlert(Alert.AlertType tipe, String judul, String pesan) {
        Alert alert = new Alert(tipe);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }

    /**
     * Menampilkan dialog konfirmasi penghapusan ruangan.
     *
     * @param judul judul dialog konfirmasi
     * @param pesan pertanyaan konfirmasi
     * @return true jika pengguna memilih OK, false jika dibatalkan
     */
    public boolean tampilkanKonfirmasi(String judul, String pesan) {
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle(judul);
        confirm.setHeaderText(null);
        confirm.setContentText(pesan);
        Optional<ButtonType> result = confirm.showAndWait();
        return result.isPresent() && result.get() == ButtonType.OK;
    }

    public VBox getRoot() {
        return root;
    }

    public Button getBtnKeDataAlat() {
        return btnKeDataAlat;
    }

    public Button getBtnKeLaporanKerusakan() {
        return btnKeLaporanKerusakan;
    }

    public Button getBtnKeJadwalPenggunaan() {
        return btnKeJadwalPenggunaan;
    }

    public TextField getTxtCari() {
        return txtCari;
    }

    public Button getBtnCari() {
        return btnCari;
    }

    public Button getBtnResetCari() {
        return btnResetCari;
    }

    public DatePicker getDpCekTanggal() {
        return dpCekTanggal;
    }

    public Button getBtnCekStatus() {
        return btnCekStatus;
    }

    public TextField getTxtIdRuangan() {
        return txtIdRuangan;
    }

    public TextField getTxtNamaRuangan() {
        return txtNamaRuangan;
    }

    public TextField getTxtKapasitas() {
        return txtKapasitas;
    }

    public ComboBox<String> getCmbKeterangan() {
        return cmbKeterangan;
    }

    public ComboBox<String> getCmbStatus() {
        return cmbStatus;
    }

    public DatePicker getDpMulaiPerbaikan() {
        return dpMulaiPerbaikan;
    }

    public Button getBtnTambah() {
        return btnTambah;
    }

    public Button getBtnEdit() {
        return btnEdit;
    }

    public Button getBtnHapus() {
        return btnHapus;
    }

    public Button getBtnReset() {
        return btnReset;
    }

    public TableView<Ruangan> getTableRuangan() {
        return tableRuangan;
    }
}
