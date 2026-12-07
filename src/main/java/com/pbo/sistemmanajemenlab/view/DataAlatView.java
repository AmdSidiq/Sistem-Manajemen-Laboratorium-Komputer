package com.pbo.sistemmanajemenlab.view;

import com.pbo.sistemmanajemenlab.model.DataAlatRow;
import com.pbo.sistemmanajemenlab.model.InventarisModel;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Text;

import java.util.Optional;

/**
 * Lapisan View pada arsitektur MVC untuk Sistem Manajemen Laboratorium Komputer.
 * Bertanggung jawab penuh atas tata letak dan komponen antarmuka pengguna (JavaFX)
 * tanpa mengandung logika bisnis.
 */
public class DataAlatView {

    private static final double PADDING_UTAMA = 15.0;
    private static final double PADDING_PANEL = 12.0;
    private static final double SPACING_UTAMA = 12.0;
    private static final double SPACING_FORM = 10.0;
    private static final double LEBAR_COMBO = 220.0;
    private static final double TINGGI_TABEL = 280.0;
    private static final double PADDING_KOLOM_TABEL = 30.0;

    private static final String STYLE_PANEL = "-fx-border-color: #CCCCCC; -fx-border-radius: 5; -fx-background-color: #F9F9F9; -fx-background-radius: 5;";

    private final VBox root;
    private final Button btnKeDashboard = new Button("← Dashboard");
    private final Button btnKeLaporanKerusakan = new Button("Laporan Kerusakan →");
    private final Button btnKeRuanganLab = new Button("Ruangan Lab →");
    private final Button btnKeManajemenUser = new Button("Manajemen User →");
    private final TextField txtCari = new TextField();
    private final Button btnCari = new Button("Cari");
    private final Button btnResetCari = new Button("Tampilkan Semua");

    private final ComboBox<String> cmbKategori = new ComboBox<>(
            FXCollections.observableArrayList(InventarisModel.KATEGORI_KOMPUTER, InventarisModel.KATEGORI_PROYEKTOR));
    private final TextField txtId = new TextField();
    private final TextField txtNama = new TextField();
    private final ComboBox<String> cmbKondisi = new ComboBox<>(
            FXCollections.observableArrayList("Baik", "Rusak Ringan", "Rusak Berat"));
    private final TextField txtJumlah = new TextField();
    private final TextField txtUpdatedBy = new TextField();

    private final TextField txtProcessor = new TextField();
    private final TextField txtRam = new TextField();
    private final TextField txtStorage = new TextField();
    private final GridPane gridKomputer = new GridPane();

    private final TextField txtResolusi = new TextField();
    private final TextField txtLumens = new TextField();
    private final GridPane gridProyektor = new GridPane();

    private final Button btnTambah = new Button("Tambah");
    private final Button btnEdit = new Button("Edit");
    private final Button btnHapus = new Button("Hapus");
    private final Button btnReset = new Button("Reset");
    private final Button btnTogglePinjam = new Button("Pinjam / Kembalikan");

    private final TableView<DataAlatRow> tableAlat = new TableView<>();

    /**
     * Membangun seluruh komponen tampilan GUI JavaFX untuk Manajemen Data Alat.
     */
    public DataAlatView() {
        HBox headerBox = buatHeader();
        HBox searchBox = buatPanelPencarian();
        VBox formBox = buatFormInput();
        konfigurasiTabel();

        root = new VBox(SPACING_UTAMA, headerBox, searchBox, formBox, tableAlat);
        root.setPadding(new Insets(PADDING_UTAMA));
        VBox.setVgrow(tableAlat, Priority.ALWAYS);
    }

    private HBox buatHeader() {
        btnKeDashboard.setStyle("-fx-background-color: #455A64; -fx-text-fill: white; -fx-font-weight: bold;");

        Label lblJudul = new Label("Sistem Manajemen Laboratorium Komputer");
        lblJudul.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        Label lblSubjudul = new Label("Kelola Inventaris, Spesifikasi, dan Status Peminjaman Perangkat Lab Komputer");
        lblSubjudul.setStyle("-fx-font-size: 12px; -fx-text-fill: #666666;");

        VBox titleBox = new VBox(4, lblJudul, lblSubjudul);
        titleBox.setAlignment(Pos.CENTER);
        HBox.setHgrow(titleBox, Priority.ALWAYS);

        btnKeLaporanKerusakan.setStyle("-fx-background-color: #E65100; -fx-text-fill: white; -fx-font-weight: bold;");
        btnKeRuanganLab.setStyle("-fx-background-color: #00897B; -fx-text-fill: white; -fx-font-weight: bold;");
        btnKeManajemenUser.setStyle("-fx-background-color: #3949AB; -fx-text-fill: white; -fx-font-weight: bold;");

        HBox navBox = new HBox(8, btnKeLaporanKerusakan, btnKeRuanganLab, btnKeManajemenUser);
        navBox.setAlignment(Pos.CENTER_RIGHT);

        HBox topBar = new HBox(10, btnKeDashboard, titleBox, navBox);
        topBar.setAlignment(Pos.CENTER);
        topBar.setPadding(new Insets(5, 0, 5, 0));
        return topBar;
    }

    private HBox buatPanelPencarian() {
        txtCari.setPromptText("Cari alat berdasarkan ID, nama, kategori, kondisi, atau petugas...");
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
        Label lblFormTitle = new Label("Form Data Alat");
        lblFormTitle.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

        cmbKategori.setPromptText("-- Pilih Kategori --");
        cmbKategori.setPrefWidth(LEBAR_COMBO);

        txtId.setPromptText("Otomatis setelah pilih kategori");
        txtId.setEditable(false);
        txtId.setStyle("-fx-background-color: #EEEEEE;");

        txtNama.setPromptText("Contoh: PC Workstation Lab 2");

        cmbKondisi.setPromptText("-- Pilih Kondisi --");
        cmbKondisi.setPrefWidth(LEBAR_COMBO);

        txtJumlah.setPromptText("Contoh: 1");
        txtUpdatedBy.setPromptText("Nama petugas (misal: Admin)");

        GridPane gridUmum = buatGridUmum();
        konfigurasiGridKomputer();
        konfigurasiGridProyektor();
        HBox tombolBox = buatPanelTombol();

        VBox formBox = new VBox(SPACING_FORM, lblFormTitle, gridUmum, gridKomputer, gridProyektor, tombolBox);
        formBox.setPadding(new Insets(PADDING_PANEL));
        formBox.setStyle(STYLE_PANEL);
        return formBox;
    }

    private GridPane buatGridUmum() {
        GridPane gridUmum = new GridPane();
        gridUmum.setHgap(12);
        gridUmum.setVgap(SPACING_FORM);

        gridUmum.add(new Label("Kategori:"), 0, 0);
        gridUmum.add(cmbKategori, 1, 0);
        gridUmum.add(new Label("ID Alat:"), 2, 0);
        gridUmum.add(txtId, 3, 0);

        gridUmum.add(new Label("Nama Alat:"), 0, 1);
        gridUmum.add(txtNama, 1, 1);
        gridUmum.add(new Label("Kondisi:"), 2, 1);
        gridUmum.add(cmbKondisi, 3, 1);

        gridUmum.add(new Label("Jumlah Unit:"), 0, 2);
        gridUmum.add(txtJumlah, 1, 2);
        gridUmum.add(new Label("Diubah Oleh:"), 2, 2);
        gridUmum.add(txtUpdatedBy, 3, 2);
        return gridUmum;
    }

    private void konfigurasiGridKomputer() {
        txtProcessor.setPromptText("Contoh: Intel Core i5-12400");
        txtRam.setPromptText("Contoh: 16");
        txtStorage.setPromptText("Contoh: 512 GB SSD");

        gridKomputer.setHgap(SPACING_FORM);
        gridKomputer.setVgap(8);
        gridKomputer.add(new Label("Processor:"), 0, 0);
        gridKomputer.add(txtProcessor, 1, 0);
        gridKomputer.add(new Label("RAM (GB):"), 2, 0);
        gridKomputer.add(txtRam, 3, 0);
        gridKomputer.add(new Label("Storage:"), 0, 1);
        gridKomputer.add(txtStorage, 1, 1);
        gridKomputer.setVisible(false);
        gridKomputer.setManaged(false);
    }

    private void konfigurasiGridProyektor() {
        txtResolusi.setPromptText("Contoh: 1920x1080 (Full HD)");
        txtLumens.setPromptText("Contoh: 4000");

        gridProyektor.setHgap(SPACING_FORM);
        gridProyektor.setVgap(8);
        gridProyektor.add(new Label("Resolusi:"), 0, 0);
        gridProyektor.add(txtResolusi, 1, 0);
        gridProyektor.add(new Label("Kecerahan (Lumens):"), 2, 0);
        gridProyektor.add(txtLumens, 3, 0);
        gridProyektor.setVisible(false);
        gridProyektor.setManaged(false);
    }

    private HBox buatPanelTombol() {
        btnTambah.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-weight: bold;");
        btnEdit.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white; -fx-font-weight: bold;");
        btnHapus.setStyle("-fx-background-color: #F44336; -fx-text-fill: white; -fx-font-weight: bold;");
        btnReset.setStyle("-fx-background-color: #FF9800; -fx-text-fill: white;");
        btnTogglePinjam.setStyle("-fx-background-color: #9C27B0; -fx-text-fill: white;");

        HBox tombolBox = new HBox(SPACING_FORM, btnTambah, btnEdit, btnHapus, btnReset, new Separator(), btnTogglePinjam);
        tombolBox.setAlignment(Pos.CENTER_LEFT);
        tombolBox.setPadding(new Insets(5, 0, 0, 0));
        return tombolBox;
    }

    @SuppressWarnings("unchecked")
    private void konfigurasiTabel() {
        tableAlat.setPrefHeight(TINGGI_TABEL);
        tableAlat.setColumnResizePolicy(TableView.UNCONSTRAINED_RESIZE_POLICY);

        TableColumn<DataAlatRow, String> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getAlat().getIdAlat()));

        TableColumn<DataAlatRow, String> colNama = new TableColumn<>("Nama Alat");
        colNama.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getAlat().getNamaAlat()));

        TableColumn<DataAlatRow, String> colKategori = new TableColumn<>("Kategori");
        colKategori.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getKategori()));

        TableColumn<DataAlatRow, String> colKondisi = new TableColumn<>("Kondisi");
        colKondisi.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getAlat().getKondisi()));

        TableColumn<DataAlatRow, String> colJumlah = new TableColumn<>("Jumlah");
        colJumlah.setCellValueFactory(data -> new SimpleStringProperty(String.valueOf(data.getValue().getJumlah())));
        colJumlah.setStyle("-fx-alignment: CENTER;");

        TableColumn<DataAlatRow, String> colSpesifikasi = new TableColumn<>("Spesifikasi");
        colSpesifikasi.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getSpesifikasi()));

        TableColumn<DataAlatRow, String> colStatus = new TableColumn<>("Status");
        colStatus.setCellValueFactory(data -> new SimpleStringProperty(
                data.getValue().getAlat().isTersedia() ? "Tersedia" : "Dipinjam"));
        colStatus.setStyle("-fx-alignment: CENTER;");

        TableColumn<DataAlatRow, String> colUpdatedBy = new TableColumn<>("Diubah Oleh");
        colUpdatedBy.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getUpdatedBy()));

        tableAlat.getColumns().addAll(colId, colNama, colKategori, colKondisi, colJumlah, colSpesifikasi, colStatus, colUpdatedBy);
    }

    /**
     * Menyesuaikan lebar seluruh kolom tabel secara otomatis agar teks header dan sel terbaca jelas.
     */
    public void sesuaikanLebarKolom() {
        for (TableColumn<DataAlatRow, ?> col : tableAlat.getColumns()) {
            Text textHeader = new Text(col.getText());
            double maxLebar = textHeader.getLayoutBounds().getWidth();

            for (int i = 0; i < tableAlat.getItems().size(); i++) {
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
     * Menampilkan atau menyembunyikan form spesifikasi sesuai kategori yang dipilih.
     *
     * @param kategori nama kategori yang dipilih
     */
    public void aturVisibilitasSpesifikasi(String kategori) {
        boolean isKomputer = InventarisModel.KATEGORI_KOMPUTER.equals(kategori);
        boolean isProyektor = InventarisModel.KATEGORI_PROYEKTOR.equals(kategori);

        gridKomputer.setVisible(isKomputer);
        gridKomputer.setManaged(isKomputer);
        gridProyektor.setVisible(isProyektor);
        gridProyektor.setManaged(isProyektor);
    }

    /**
     * Mengosongkan seluruh inputan form serta membersihkan seleksi tabel.
     */
    public void resetForm() {
        tableAlat.getSelectionModel().clearSelection();
        txtId.setDisable(false);
        cmbKategori.setValue(null);
        txtId.clear();
        txtNama.clear();
        cmbKondisi.setValue(null);
        txtJumlah.clear();
        txtUpdatedBy.clear();
        txtProcessor.clear();
        txtRam.clear();
        txtStorage.clear();
        txtResolusi.clear();
        txtLumens.clear();
        aturVisibilitasSpesifikasi(null);
    }

    /**
     * Menampilkan pop-up dialog informasi, peringatan, atau error kepada pengguna.
     *
     * @param tipe  jenis dialog {@link Alert.AlertType}
     * @param judul judul jendela dialog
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
     * Menampilkan dialog konfirmasi Ya/Tidak kepada pengguna.
     *
     * @param judul judul dialog konfirmasi
     * @param pesan pertanyaan konfirmasi
     * @return true jika pengguna menekan tombol OK, false jika dibatalkan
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

    public Button getBtnKeDashboard() {
        return btnKeDashboard;
    }

    public Button getBtnKeLaporanKerusakan() {
        return btnKeLaporanKerusakan;
    }

    public Button getBtnKeRuanganLab() {
        return btnKeRuanganLab;
    }

    public Button getBtnKeManajemenUser() {
        return btnKeManajemenUser;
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

    public ComboBox<String> getCmbKategori() {
        return cmbKategori;
    }

    public TextField getTxtId() {
        return txtId;
    }

    public TextField getTxtNama() {
        return txtNama;
    }

    public ComboBox<String> getCmbKondisi() {
        return cmbKondisi;
    }

    public TextField getTxtJumlah() {
        return txtJumlah;
    }

    public TextField getTxtUpdatedBy() {
        return txtUpdatedBy;
    }

    public TextField getTxtProcessor() {
        return txtProcessor;
    }

    public TextField getTxtRam() {
        return txtRam;
    }

    public TextField getTxtStorage() {
        return txtStorage;
    }

    public TextField getTxtResolusi() {
        return txtResolusi;
    }

    public TextField getTxtLumens() {
        return txtLumens;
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

    public Button getBtnTogglePinjam() {
        return btnTogglePinjam;
    }

    public TableView<DataAlatRow> getTableAlat() {
        return tableAlat;
    }
}
