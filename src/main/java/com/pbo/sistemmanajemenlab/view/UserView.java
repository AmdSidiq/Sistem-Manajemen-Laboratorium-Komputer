package com.pbo.sistemmanajemenlab.view;

import com.pbo.sistemmanajemenlab.model.User;
import com.pbo.sistemmanajemenlab.model.UserModel;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Text;

import java.util.Optional;

/**
 * Lapisan View pada arsitektur MVC untuk halaman Manajemen Pengguna (User Management).
 * Menampilkan antarmuka JavaFX untuk mengelola akun pengguna tanpa mengandung logika bisnis.
 */
public class UserView {

    private static final double PADDING_UTAMA = 15.0;
    private static final double PADDING_PANEL = 12.0;
    private static final double SPACING_UTAMA = 12.0;
    private static final double SPACING_FORM = 10.0;
    private static final double LEBAR_COMBO = 210.0;
    private static final double TINGGI_TABEL = 280.0;
    private static final double PADDING_KOLOM_TABEL = 30.0;

    private static final String STYLE_PANEL = "-fx-border-color: #CCCCCC; -fx-border-radius: 5; -fx-background-color: #F9F9F9; -fx-background-radius: 5;";

    private final VBox root;
    private final Button btnKeDataAlat = new Button("← Data Alat");
    private final Button btnKeLaporanKerusakan = new Button("Laporan Kerusakan");
    private final Button btnKeRuanganLab = new Button("Ruangan Lab");

    private final TextField txtCari = new TextField();
    private final Button btnCari = new Button("Cari");
    private final Button btnResetCari = new Button("Tampilkan Semua");

    private final TextField txtIdUser = new TextField();
    private final TextField txtUsername = new TextField();
    private final TextField txtPassword = new TextField();
    private final ComboBox<String> cmbRole = new ComboBox<>(FXCollections.observableArrayList(
            UserModel.ROLE_ADMIN, UserModel.ROLE_PETUGAS, UserModel.ROLE_KEPALA_LAB, UserModel.ROLE_MAHASISWA));

    private final Button btnTambah = new Button("Tambah");
    private final Button btnEdit = new Button("Edit");
    private final Button btnHapus = new Button("Hapus");
    private final Button btnReset = new Button("Reset");

    private final TableView<User> tableUser = new TableView<>();

    /**
     * Membangun seluruh komponen GUI halaman Manajemen Pengguna.
     */
    public UserView() {
        HBox topBar = buatTopBar();
        HBox searchBox = buatPanelPencarian();
        VBox formBox = buatFormInput();
        konfigurasiTabel();

        root = new VBox(SPACING_UTAMA, topBar, searchBox, formBox, tableUser);
        root.setPadding(new Insets(PADDING_UTAMA));
        VBox.setVgrow(tableUser, Priority.ALWAYS);
    }

    private HBox buatTopBar() {
        btnKeDataAlat.setStyle("-fx-background-color: #455A64; -fx-text-fill: white; -fx-font-weight: bold;");
        btnKeLaporanKerusakan.setStyle("-fx-background-color: #E65100; -fx-text-fill: white; -fx-font-weight: bold;");
        btnKeRuanganLab.setStyle("-fx-background-color: #00897B; -fx-text-fill: white; -fx-font-weight: bold;");

        Label lblJudul = new Label("Manajemen Pengguna (User Management)");
        lblJudul.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        Label lblSubjudul = new Label("Kelola Akun Pengguna, Password, dan Role Hak Akses Aplikasi");
        lblSubjudul.setStyle("-fx-font-size: 12px; -fx-text-fill: #666666;");

        VBox titleBox = new VBox(4, lblJudul, lblSubjudul);
        titleBox.setAlignment(Pos.CENTER);
        HBox.setHgrow(titleBox, Priority.ALWAYS);

        HBox navKanan = new HBox(8, btnKeLaporanKerusakan, btnKeRuanganLab);
        navKanan.setAlignment(Pos.CENTER_RIGHT);

        HBox topBar = new HBox(10, btnKeDataAlat, titleBox, navKanan);
        topBar.setAlignment(Pos.CENTER);
        topBar.setPadding(new Insets(5, 0, 5, 0));
        return topBar;
    }

    private HBox buatPanelPencarian() {
        txtCari.setPromptText("Cari pengguna berdasarkan ID, username, atau role...");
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
        Label lblFormTitle = new Label("Form Data Pengguna");
        lblFormTitle.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

        txtIdUser.setPromptText("Otomatis saat tambah data");
        txtIdUser.setEditable(false);
        txtIdUser.setStyle("-fx-background-color: #EEEEEE;");

        txtUsername.setPromptText("Contoh: admin01");
        txtPassword.setPromptText("Masukkan password");

        cmbRole.setPromptText("-- Pilih Role --");
        cmbRole.setPrefWidth(LEBAR_COMBO);

        GridPane grid = new GridPane();
        grid.setHgap(12);
        grid.setVgap(SPACING_FORM);

        grid.add(new Label("ID User:"), 0, 0);
        grid.add(txtIdUser, 1, 0);
        grid.add(new Label("Username:"), 2, 0);
        grid.add(txtUsername, 3, 0);

        grid.add(new Label("Password:"), 0, 1);
        grid.add(txtPassword, 1, 1);
        grid.add(new Label("Role:"), 2, 1);
        grid.add(cmbRole, 3, 1);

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
        tableUser.setPrefHeight(TINGGI_TABEL);
        tableUser.setColumnResizePolicy(TableView.UNCONSTRAINED_RESIZE_POLICY);

        TableColumn<User, String> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getIdUser()));

        TableColumn<User, String> colUsername = new TableColumn<>("Username");
        colUsername.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getUsername()));

        TableColumn<User, String> colPassword = new TableColumn<>("Password");
        colPassword.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getPassword()));

        TableColumn<User, String> colRole = new TableColumn<>("Role");
        colRole.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getRole()));
        colRole.setStyle("-fx-alignment: CENTER;");

        tableUser.getColumns().addAll(colId, colUsername, colPassword, colRole);
    }

    /**
     * Menyesuaikan lebar seluruh kolom tabel secara otomatis agar isi data terbaca jelas.
     */
    public void sesuaikanLebarKolom() {
        for (TableColumn<User, ?> col : tableUser.getColumns()) {
            Text textHeader = new Text(col.getText());
            double maxLebar = textHeader.getLayoutBounds().getWidth();

            for (int i = 0; i < tableUser.getItems().size(); i++) {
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
     * @param idOtomatis ID user berikutnya yang ditampilkan pada field ID
     */
    public void resetForm(String idOtomatis) {
        tableUser.getSelectionModel().clearSelection();
        txtIdUser.setText(idOtomatis);
        txtUsername.clear();
        txtPassword.clear();
        cmbRole.setValue(null);
    }

    /**
     * Menampilkan dialog informasi atau peringatan kepada pengguna.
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
     * Menampilkan dialog konfirmasi penghapusan akun pengguna.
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

    public Button getBtnKeRuanganLab() {
        return btnKeRuanganLab;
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

    public TextField getTxtIdUser() {
        return txtIdUser;
    }

    public TextField getTxtUsername() {
        return txtUsername;
    }

    public TextField getTxtPassword() {
        return txtPassword;
    }

    public ComboBox<String> getCmbRole() {
        return cmbRole;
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

    public TableView<User> getTableUser() {
        return tableUser;
    }
}
