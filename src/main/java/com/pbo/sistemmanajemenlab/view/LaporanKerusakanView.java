package com.pbo.sistemmanajemenlab.view;

import com.pbo.sistemmanajemenlab.model.LaporanKerusakan;

import javafx.beans.property.SimpleStringProperty;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Text;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

/**
 * Lapisan View pada arsitektur MVC untuk halaman Pengelolaan Laporan Kerusakan.
 * Menampilkan antarmuka JavaFX tanpa mengandung logika bisnis.
 */
public class LaporanKerusakanView {

    private static final double PADDING_UTAMA = 15.0;
    private static final double PADDING_PANEL = 12.0;
    private static final double SPACING_UTAMA = 12.0;
    private static final double SPACING_FORM = 10.0;
    private static final double TINGGI_TABEL = 280.0;
    private static final double PADDING_KOLOM_TABEL = 30.0;
    private static final double LEBAR_FIELD_KETERANGAN = 320.0;

    private static final DateTimeFormatter FORMAT_TANGGAL = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    private static final String STYLE_PANEL = "-fx-border-color: #CCCCCC; -fx-border-radius: 5; -fx-background-color: #F9F9F9; -fx-background-radius: 5;";

    private final VBox root;
    private final Button btnKembaliDataAlat = new Button("← Dashboard");

    private final TextField txtCari = new TextField();
    private final Button btnCari = new Button("Cari");
    private final Button btnResetCari = new Button("Tampilkan Semua");

    private final TextField txtIdLaporan = new TextField();
    private final TextField txtNamaAlat = new TextField();
    private final DatePicker dpTanggal = new DatePicker(LocalDate.now());
    private final TextField txtKeterangan = new TextField();
    private final TextField txtUpdatedBy = new TextField();

    private final Button btnTambah = new Button("Tambah");
    private final Button btnEdit = new Button("Edit");
    private final Button btnHapus = new Button("Hapus");
    private final Button btnReset = new Button("Reset");
    private final VBox formBox;

    private final TableView<LaporanKerusakan> tableLaporan = new TableView<>();

    /**
     * Membangun seluruh komponen GUI halaman Pengelolaan Laporan Kerusakan.
     */
    public LaporanKerusakanView() {
        HBox topBar = buatTopBar();
        HBox searchBox = buatPanelPencarian();
        formBox = buatFormInput();
        konfigurasiTabel();

        root = new VBox(SPACING_UTAMA, topBar, searchBox, formBox, tableLaporan);
        root.setPadding(new Insets(PADDING_UTAMA));
        VBox.setVgrow(tableLaporan, Priority.ALWAYS);
    }

    private HBox buatTopBar() {
        btnKembaliDataAlat.setStyle("-fx-background-color: #455A64; -fx-text-fill: white; -fx-font-weight: bold;");

        Label lblJudul = new Label("Manajemen Laporan Kerusakan");
        lblJudul.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        Label lblSubjudul = new Label("Catat, Pantau, dan Kelola Laporan Kerusakan Perangkat Laboratorium Komputer");
        lblSubjudul.setStyle("-fx-font-size: 12px; -fx-text-fill: #666666;");

        VBox titleBox = new VBox(4, lblJudul, lblSubjudul);
        titleBox.setAlignment(Pos.CENTER);
        HBox.setHgrow(titleBox, Priority.ALWAYS);

        Region spacerKanan = new Region();
        spacerKanan.setMinWidth(110);

        HBox topBar = new HBox(10, btnKembaliDataAlat, titleBox, spacerKanan);
        topBar.setAlignment(Pos.CENTER);
        topBar.setPadding(new Insets(5, 0, 5, 0));
        return topBar;
    }

    private HBox buatPanelPencarian() {
        txtCari.setPromptText("Cari berdasarkan ID laporan, nama alat, tanggal, keterangan, atau petugas...");
        HBox.setHgrow(txtCari, Priority.ALWAYS);

        btnCari.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white; -fx-font-weight: bold;");
        btnResetCari.setStyle("-fx-background-color: #607D8B; -fx-text-fill: white;");

        HBox searchBox = new HBox(SPACING_FORM, new Label("Pencarian:"), txtCari, btnCari, btnResetCari);
        searchBox.setAlignment(Pos.CENTER_LEFT);
        searchBox.setPadding(new Insets(SPACING_FORM));
        searchBox.setStyle(STYLE_PANEL);
        return searchBox;
    }

    private VBox buatFormInput() {
        Label lblFormTitle = new Label("Form Laporan Kerusakan");
        lblFormTitle.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

        txtIdLaporan.setPromptText("Otomatis saat tambah data");
        txtIdLaporan.setEditable(false);
        txtIdLaporan.setStyle("-fx-background-color: #EEEEEE;");

        txtNamaAlat.setPromptText("Contoh: PC Client Lab 1 (PC-002)");
        dpTanggal.setPromptText("Pilih tanggal");
        txtKeterangan.setPromptText("Tuliskan deskripsi kerusakan alat...");
        txtKeterangan.setPrefWidth(LEBAR_FIELD_KETERANGAN);
        txtUpdatedBy.setPromptText("Otomatis sesuai role");
        txtUpdatedBy.setEditable(false);
        txtUpdatedBy.setStyle("-fx-background-color: #EEEEEE;");

        GridPane grid = new GridPane();
        grid.setHgap(12);
        grid.setVgap(SPACING_FORM);

        grid.add(new Label("ID Laporan:"), 0, 0);
        grid.add(txtIdLaporan, 1, 0);
        grid.add(new Label("Tanggal:"), 2, 0);
        grid.add(dpTanggal, 3, 0);

        grid.add(new Label("Nama Alat:"), 0, 1);
        grid.add(txtNamaAlat, 1, 1);
        grid.add(new Label("Diubah Oleh:"), 2, 1);
        grid.add(txtUpdatedBy, 3, 1);

        grid.add(new Label("Keterangan Kerusakan:"), 0, 2);
        grid.add(txtKeterangan, 1, 2, 3, 1);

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
        tableLaporan.setPrefHeight(TINGGI_TABEL);
        tableLaporan.setColumnResizePolicy(TableView.UNCONSTRAINED_RESIZE_POLICY);

        TableColumn<LaporanKerusakan, String> colId = new TableColumn<>("ID Laporan");
        colId.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getIdLaporan()));

        TableColumn<LaporanKerusakan, String> colNamaAlat = new TableColumn<>("Nama Alat");
        colNamaAlat.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getNamaAlat()));

        TableColumn<LaporanKerusakan, String> colTanggal = new TableColumn<>("Tanggal");
        colTanggal.setCellValueFactory(data -> {
            LocalDate tgl = data.getValue().getTanggal();
            return new SimpleStringProperty(tgl != null ? tgl.format(FORMAT_TANGGAL) : "-");
        });
        colTanggal.setStyle("-fx-alignment: CENTER;");

        TableColumn<LaporanKerusakan, String> colKeterangan = new TableColumn<>("Keterangan Kerusakan");
        colKeterangan.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getKeterangan()));

        TableColumn<LaporanKerusakan, String> colUpdatedBy = new TableColumn<>("Diubah Oleh");
        colUpdatedBy.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getUpdatedBy()));

        tableLaporan.getColumns().addAll(colId, colNamaAlat, colTanggal, colKeterangan, colUpdatedBy);
    }

    /**
     * Menyesuaikan lebar seluruh kolom tabel secara otomatis agar isi laporan terbaca jelas.
     */
    public void sesuaikanLebarKolom() {
        for (TableColumn<LaporanKerusakan, ?> col : tableLaporan.getColumns()) {
            Text textHeader = new Text(col.getText());
            double maxLebar = textHeader.getLayoutBounds().getWidth();

            for (int i = 0; i < tableLaporan.getItems().size(); i++) {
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
     * Mengosongkan seluruh kolom input form serta membersihkan seleksi tabel.
     *
     * @param idOtomatis ID laporan berikutnya yang akan ditampilkan pada field ID
     */
    public void resetForm(String idOtomatis) {
        tableLaporan.getSelectionModel().clearSelection();
        txtIdLaporan.setText(idOtomatis);
        txtNamaAlat.clear();
        dpTanggal.setValue(LocalDate.now());
        txtKeterangan.clear();
        txtUpdatedBy.clear();
    }

    /**
     * Membatasi hak akses tombol pada halaman Laporan Kerusakan.
     * Jika {@code terbatas} bernilai true (misalnya untuk Mahasiswa), tombol Edit dan Hapus disembunyikan
     * sehingga pengguna hanya dapat melakukan Tambah dan Reset.
     *
     * @param terbatas true untuk membatasi hanya Tambah dan Reset, false untuk CRUD penuh
     */
    public void aturAksesTerbatasTambahReset(boolean terbatas) {
        btnEdit.setVisible(!terbatas);
        btnEdit.setManaged(!terbatas);
        btnHapus.setVisible(!terbatas);
        btnHapus.setManaged(!terbatas);
    }

    /**
     * Mengatur mode hak akses penuh, terbatas (Tambah dan Reset saja), atau hanya-baca (Read-Only).
     *
     * @param readOnly         true untuk menyembunyikan form CRUD (misal Kepala Lab)
     * @param hanyaTambahReset true untuk menyembunyikan Edit dan Hapus (misal Mahasiswa)
     */
    public void aturModeAkses(boolean readOnly, boolean hanyaTambahReset) {
        formBox.setVisible(!readOnly);
        formBox.setManaged(!readOnly);
        aturAksesTerbatasTambahReset(hanyaTambahReset);
    }

    /**
     * Menampilkan dialog informasi, peringatan, atau kesalahan kepada pengguna.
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
     * Menampilkan dialog konfirmasi penghapusan data kepada pengguna.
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

    public Button getBtnKembaliDataAlat() {
        return btnKembaliDataAlat;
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

    public TextField getTxtIdLaporan() {
        return txtIdLaporan;
    }

    public TextField getTxtNamaAlat() {
        return txtNamaAlat;
    }

    public DatePicker getDpTanggal() {
        return dpTanggal;
    }

    public TextField getTxtKeterangan() {
        return txtKeterangan;
    }

    public TextField getTxtUpdatedBy() {
        return txtUpdatedBy;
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

    public TableView<LaporanKerusakan> getTableLaporan() {
        return tableLaporan;
    }
}
