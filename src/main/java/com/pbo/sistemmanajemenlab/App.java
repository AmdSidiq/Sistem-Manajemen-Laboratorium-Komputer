package com.pbo.sistemmanajemenlab;

import com.pbo.sistemmanajemenlab.model.Alat;
import com.pbo.sistemmanajemenlab.model.Komputer;
import com.pbo.sistemmanajemenlab.model.Proyektor;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;

public class App extends Application {

    private static Scene scene;
    private ArrayList<Alat> daftarAlat = new ArrayList<>();
    private TextArea txtAreaDaftar;

    @Override
    public void start(Stage primaryStage) {

        // DATA AWAL
        daftarAlat.add(new Komputer("PC-001", "PC Workstation Lab 1", "Baik", "Intel Core i7-12700", 32, "1 TB NVMe SSD"));
        daftarAlat.add(new Komputer("PC-002", "PC Client Lab 1", "Baik", "Intel Core i5-11400", 16, "512 GB SSD"));
        daftarAlat.add(new Komputer("PC-003", "PC Client Lab 2", "Rusak Ringan", "Intel Core i3-10100", 8, "256 GB SSD"));
        daftarAlat.add(new Komputer("PC-004", "Laptop HP Victus", "Baik", "Intel Core i7-11300", 16, "512 GB SSD"));
        daftarAlat.add(new Komputer("PC-005", "Laptop HP Victus", "Baik", "Intel Core i7-11300", 16, "512 GB SSD"));
        daftarAlat.add(new Proyektor("PRJ-001", "Proyektor Epson EB-E01", "Baik", "1024x768 (XGA)", 3300));
        daftarAlat.add(new Proyektor("PRJ-002", "Proyektor BenQ MX560", "Baik", "1920x1080 (Full HD)", 4000));
        daftarAlat.add(new Proyektor("PRJ-003", "Proyektor InFocus IN112x", "Rusak Ringan", "800x600 (SVGA)", 3800));
        daftarAlat.add(new Proyektor("PRJ-004", "Proyektor Acer X1123HP", "Baik", "800x600 (SVGA)", 4000));
        daftarAlat.add(new Proyektor("PRJ-005", "Proyektor ViewSonic PA503W", "Baik", "1280x800 (WXGA)", 3800));

        // ========================================================================
        // DESAIN ANTARMUKA (GUI)
        // Menggunakan VBox, HBox, GridPane, Label, TextField, Button, ComboBox
        // ========================================================================

        // --- HEADER ---
        Label lblJudul = new Label("Sistem Manajemen Laboratorium Komputer");
        lblJudul.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        Label lblSubjudul = new Label("Aplikasi Pengelolaan Inventaris dan Peminjaman Perangkat Laboratorium Berbasis JavaFX");
        lblSubjudul.setStyle("-fx-font-size: 12px; -fx-text-fill: #666666;");

        VBox headerBox = new VBox(5, lblJudul, lblSubjudul);
        headerBox.setAlignment(Pos.CENTER);
        headerBox.setPadding(new Insets(15, 0, 10, 0));

        // --- FORM TAMBAH ALAT (GridPane Layout) ---
        Label lblFormTitle = new Label("Form Tambah Alat Baru");
        lblFormTitle.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

        Label lblKategori = new Label("Kategori:");
        ComboBox<String> cmbKategori = new ComboBox<>(FXCollections.observableArrayList("Komputer / PC Lab", "Proyektor Lab"));
        cmbKategori.setPromptText("-- Pilih Kategori --");
        cmbKategori.setPrefWidth(220);

        Label lblId = new Label("ID Alat:");
        TextField txtId = new TextField();
        txtId.setPromptText("Contoh: PC-006 atau PRJ-006");

        Label lblNama = new Label("Nama Alat:");
        TextField txtNama = new TextField();
        txtNama.setPromptText("Contoh: PC Client Lab 3");

        Label lblKondisi = new Label("Kondisi:");
        ComboBox<String> cmbKondisi = new ComboBox<>(FXCollections.observableArrayList("Baik", "Rusak Ringan", "Rusak Berat"));
        cmbKondisi.setPromptText("-- Pilih Kondisi --");
        cmbKondisi.setPrefWidth(220);

        // Field dinamis untuk Komputer
        Label lblProcessor = new Label("Processor:");
        TextField txtProcessor = new TextField();
        txtProcessor.setPromptText("Contoh: Intel Core i5-11400");

        Label lblRam = new Label("RAM (GB):");
        TextField txtRam = new TextField();
        txtRam.setPromptText("Contoh: 16");

        Label lblStorage = new Label("Storage:");
        TextField txtStorage = new TextField();
        txtStorage.setPromptText("Contoh: 512 GB SSD");

        // Field dinamis untuk Proyektor
        Label lblResolusi = new Label("Resolusi:");
        TextField txtResolusi = new TextField();
        txtResolusi.setPromptText("Contoh: 1920x1080 (Full HD)");

        Label lblLumens = new Label("Kecerahan (Lumens):");
        TextField txtLumens = new TextField();
        txtLumens.setPromptText("Contoh: 4000");

        // Baris field spesifik: awalnya semua disembunyikan
        HBox rowProcessor = new HBox(10, lblProcessor, txtProcessor);
        rowProcessor.setAlignment(Pos.CENTER_LEFT);
        HBox rowRam = new HBox(10, lblRam, txtRam);
        rowRam.setAlignment(Pos.CENTER_LEFT);
        HBox rowStorage = new HBox(10, lblStorage, txtStorage);
        rowStorage.setAlignment(Pos.CENTER_LEFT);
        HBox rowResolusi = new HBox(10, lblResolusi, txtResolusi);
        rowResolusi.setAlignment(Pos.CENTER_LEFT);
        HBox rowLumens = new HBox(10, lblLumens, txtLumens);
        rowLumens.setAlignment(Pos.CENTER_LEFT);

        VBox fieldKomputer = new VBox(8, rowProcessor, rowRam, rowStorage);
        VBox fieldProyektor = new VBox(8, rowResolusi, rowLumens);
        fieldKomputer.setVisible(false);
        fieldKomputer.setManaged(false);
        fieldProyektor.setVisible(false);
        fieldProyektor.setManaged(false);

        // ========================================================================
        // EVENT HANDLING (setOnAction)
        // ========================================================================

        // Event: Saat ComboBox kategori berubah, tampilkan field yang sesuai
        cmbKategori.setOnAction(e -> {
            String selected = cmbKategori.getValue();
            if ("Komputer / PC Lab".equals(selected)) {
                fieldKomputer.setVisible(true);
                fieldKomputer.setManaged(true);
                fieldProyektor.setVisible(false);
                fieldProyektor.setManaged(false);
            } else if ("Proyektor Lab".equals(selected)) {
                fieldKomputer.setVisible(false);
                fieldKomputer.setManaged(false);
                fieldProyektor.setVisible(true);
                fieldProyektor.setManaged(true);
            }
        });

        // Tombol-tombol aksi
        Button btnTambah = new Button("Tambah Alat");
        btnTambah.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-weight: bold;");
        Button btnReset = new Button("Reset Form");
        btnReset.setStyle("-fx-background-color: #FF9800; -fx-text-fill: white;");

        HBox containerTombolForm = new HBox(10, btnTambah, btnReset);
        containerTombolForm.setAlignment(Pos.CENTER_LEFT);

        // Susun form menggunakan GridPane
        GridPane gridForm = new GridPane();
        gridForm.setHgap(10);
        gridForm.setVgap(10);
        gridForm.setPadding(new Insets(10));

        gridForm.add(lblKategori, 0, 0);
        gridForm.add(cmbKategori, 1, 0);
        gridForm.add(lblId, 0, 1);
        gridForm.add(txtId, 1, 1);
        gridForm.add(lblNama, 0, 2);
        gridForm.add(txtNama, 1, 2);
        gridForm.add(lblKondisi, 0, 3);
        gridForm.add(cmbKondisi, 1, 3);

        VBox formSection = new VBox(10, lblFormTitle, gridForm, fieldKomputer, fieldProyektor, containerTombolForm);
        formSection.setPadding(new Insets(10));
        formSection.setStyle("-fx-border-color: #CCCCCC; -fx-border-radius: 5; -fx-background-color: #F9F9F9; -fx-background-radius: 5;");

        // --- AREA DAFTAR ALAT ---
        Label lblDaftarTitle = new Label("Daftar Alat Laboratorium Komputer");
        lblDaftarTitle.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

        txtAreaDaftar = new TextArea();
        txtAreaDaftar.setEditable(false);
        txtAreaDaftar.setPrefHeight(200);
        txtAreaDaftar.setStyle("-fx-font-family: 'Consolas'; -fx-font-size: 12px;");

        Button btnLihatSemua = new Button("Tampilkan Semua Alat");
        btnLihatSemua.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white; -fx-font-weight: bold;");

        // --- AREA AKSI CEPAT (Cari, Pinjam, Kembalikan) ---
        Label lblAksiTitle = new Label("Aksi Cepat");
        lblAksiTitle.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

        Label lblIdAksi = new Label("ID Alat:");
        TextField txtIdAksi = new TextField();
        txtIdAksi.setPromptText("Masukkan ID Alat");
        txtIdAksi.setPrefWidth(180);

        Button btnCari = new Button("Cari");
        btnCari.setStyle("-fx-background-color: #607D8B; -fx-text-fill: white;");
        Button btnPinjam = new Button("Pinjam");
        btnPinjam.setStyle("-fx-background-color: #9C27B0; -fx-text-fill: white;");
        Button btnKembali = new Button("Kembalikan");
        btnKembali.setStyle("-fx-background-color: #009688; -fx-text-fill: white;");

        HBox aksiRow = new HBox(10, lblIdAksi, txtIdAksi, btnCari, btnPinjam, btnKembali);
        aksiRow.setAlignment(Pos.CENTER_LEFT);
        aksiRow.setPadding(new Insets(5, 0, 5, 0));

        VBox daftarSection = new VBox(10, lblDaftarTitle, btnLihatSemua, lblAksiTitle, aksiRow, txtAreaDaftar);
        daftarSection.setPadding(new Insets(10));
        daftarSection.setStyle("-fx-border-color: #CCCCCC; -fx-border-radius: 5; -fx-background-color: #F9F9F9; -fx-background-radius: 5;");

        // ========================================================================
        //EVENT HANDLING - Logika Tombol
        // ========================================================================

        // Event: Tombol "Tampilkan Semua Alat"
        btnLihatSemua.setOnAction(e -> {
            if (daftarAlat.isEmpty()) {
                txtAreaDaftar.setText("Belum ada alat yang tersimpan di lab.");
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append("=== DAFTAR SELURUH ALAT LABORATORIUM KOMPUTER ===\n");
                for (int i = 0; i < daftarAlat.size(); i++) {
                    sb.append("\n[Data Alat ke-").append(i + 1).append("]\n");
                    sb.append("  ID Alat    : ").append(daftarAlat.get(i).getIdAlat()).append("\n");
                    sb.append("  Nama Alat  : ").append(daftarAlat.get(i).getNamaAlat()).append("\n");
                    sb.append("  Kondisi    : ").append(daftarAlat.get(i).getKondisi()).append("\n");
                    sb.append("  Status     : ").append(daftarAlat.get(i).isTersedia() ? "Tersedia di Lab" : "Sedang Dipinjam").append("\n");

                    if (daftarAlat.get(i) instanceof Komputer) {
                        Komputer k = (Komputer) daftarAlat.get(i);
                        sb.append("  Kategori   : Komputer / PC Lab\n");
                        sb.append("  Processor  : ").append(k.getProcessor()).append("\n");
                        sb.append("  RAM        : ").append(k.getRamGb()).append(" GB\n");
                        sb.append("  Penyimpanan: ").append(k.getStorage()).append("\n");
                    } else if (daftarAlat.get(i) instanceof Proyektor) {
                        Proyektor p = (Proyektor) daftarAlat.get(i);
                        sb.append("  Kategori   : Proyektor Lab\n");
                        sb.append("  Resolusi   : ").append(p.getResolusi()).append("\n");
                        sb.append("  Kecerahan  : ").append(p.getKecerahanLumens()).append(" Lumens\n");
                    }
                }
                txtAreaDaftar.setText(sb.toString());
            }
        });

        // Event: Tombol "Cari"
        btnCari.setOnAction(e -> {
            String idCari = txtIdAksi.getText().trim();

            // VALIDASI - Cek kolom kosong
            if (idCari.isEmpty()) {
                tampilkanAlert(Alert.AlertType.WARNING, "Peringatan", "Kolom ID Alat harus diisi terlebih dahulu!");
                return;
            }

            boolean ditemukan = false;
            for (int i = 0; i < daftarAlat.size(); i++) {
                if (daftarAlat.get(i).getIdAlat().equalsIgnoreCase(idCari)) {
                    txtAreaDaftar.setText(">> Alat Ditemukan:\n" + daftarAlat.get(i).getInfo());
                    ditemukan = true;
                    break;
                }
            }

            if (!ditemukan) {
                tampilkanAlert(Alert.AlertType.WARNING, "Tidak Ditemukan", "Alat dengan ID '" + idCari + "' tidak ditemukan di lab.");
            }
        });

        // Event: Tombol "Pinjam"
        btnPinjam.setOnAction(e -> {
            String idPinjam = txtIdAksi.getText().trim();

            if (idPinjam.isEmpty()) {
                tampilkanAlert(Alert.AlertType.WARNING, "Peringatan", "Kolom ID Alat harus diisi terlebih dahulu!");
                return;
            }

            boolean statusPinjam = false;
            for (int i = 0; i < daftarAlat.size(); i++) {
                if (daftarAlat.get(i).getIdAlat().equalsIgnoreCase(idPinjam)) {
                    statusPinjam = true;
                    if (daftarAlat.get(i).isTersedia()) {
                        daftarAlat.get(i).setTersedia(false);
                        tampilkanAlert(Alert.AlertType.INFORMATION, "Peminjaman Berhasil",
                                "Alat '" + daftarAlat.get(i).getNamaAlat() + "' berhasil dipinjam!");
                    } else {
                        tampilkanAlert(Alert.AlertType.WARNING, "Gagal Meminjam",
                                "Alat ini sedang dipinjam oleh pengguna lain!");
                    }
                    break;
                }
            }

            if (!statusPinjam) {
                tampilkanAlert(Alert.AlertType.WARNING, "Tidak Ditemukan", "Alat dengan ID '" + idPinjam + "' tidak ditemukan di lab.");
            }
        });

        // Event: Tombol "Kembalikan"
        btnKembali.setOnAction(e -> {
            String idKembali = txtIdAksi.getText().trim();

            if (idKembali.isEmpty()) {
                tampilkanAlert(Alert.AlertType.WARNING, "Peringatan", "Kolom ID Alat harus diisi terlebih dahulu!");
                return;
            }

            boolean statusKembali = false;
            for (int i = 0; i < daftarAlat.size(); i++) {
                if (daftarAlat.get(i).getIdAlat().equalsIgnoreCase(idKembali)) {
                    statusKembali = true;
                    if (!daftarAlat.get(i).isTersedia()) {
                        daftarAlat.get(i).setTersedia(true);
                        tampilkanAlert(Alert.AlertType.INFORMATION, "Pengembalian Berhasil",
                                "Alat '" + daftarAlat.get(i).getNamaAlat() + "' telah berhasil dikembalikan ke lab!");
                    } else {
                        tampilkanAlert(Alert.AlertType.INFORMATION, "Informasi",
                                "Alat ini sudah ada di laboratorium (tidak sedang dipinjam).");
                    }
                    break;
                }
            }

            if (!statusKembali) {
                tampilkanAlert(Alert.AlertType.WARNING, "Tidak Ditemukan", "Alat dengan ID '" + idKembali + "' tidak ditemukan di lab.");
            }
        });

        // ========================================================================
        // VALIDASI & ALERT + ERROR HANDLING (try-catch)
        // ========================================================================

        // Event: Tombol "Tambah Alat"
        btnTambah.setOnAction(e -> {
            String kategori = cmbKategori.getValue();
            String id = txtId.getText().trim();
            String nama = txtNama.getText().trim();
            String kondisi = cmbKondisi.getValue();

            // Validasi kolom kosong
            if (kategori == null || kategori.isEmpty()) {
                tampilkanAlert(Alert.AlertType.WARNING, "Peringatan", "Pilih kategori alat terlebih dahulu!");
                return;
            }
            if (id.isEmpty() || nama.isEmpty()) {
                tampilkanAlert(Alert.AlertType.WARNING, "Peringatan", "Kolom ID Alat dan Nama Alat wajib diisi!");
                return;
            }
            if (kondisi == null || kondisi.isEmpty()) {
                tampilkanAlert(Alert.AlertType.WARNING, "Peringatan", "Pilih kondisi alat terlebih dahulu!");
                return;
            }

            // Validasi ID duplikat
            for (int i = 0; i < daftarAlat.size(); i++) {
                if (daftarAlat.get(i).getIdAlat().equalsIgnoreCase(id)) {
                    tampilkanAlert(Alert.AlertType.WARNING, "ID Duplikat", "Alat dengan ID '" + id + "' sudah terdaftar di inventaris lab!");
                    return;
                }
            }

            if ("Komputer / PC Lab".equals(kategori)) {
                String processor = txtProcessor.getText().trim();
                String strRam = txtRam.getText().trim();
                String storage = txtStorage.getText().trim();

                if (processor.isEmpty() || strRam.isEmpty() || storage.isEmpty()) {
                    tampilkanAlert(Alert.AlertType.WARNING, "Peringatan", "Seluruh kolom spesifikasi Komputer wajib diisi!");
                    return;
                }

                // Error Handling: try-catch untuk konversi angka RAM
                try {
                    int ram = Integer.parseInt(strRam);

                    if (ram <= 0) {
                        tampilkanAlert(Alert.AlertType.WARNING, "Peringatan", "Kapasitas RAM harus lebih dari 0!");
                        return;
                    }

                    Komputer komputerBaru = new Komputer(id, nama, kondisi, processor, ram, storage);
                    daftarAlat.add(komputerBaru);
                    tampilkanAlert(Alert.AlertType.INFORMATION, "Berhasil",
                            "Data Komputer berhasil ditambahkan ke inventaris lab!\n\n"
                            + "ID   : " + id + "\n"
                            + "Nama : " + nama + "\n"
                            + "Kondisi: " + kondisi);
                    resetForm(cmbKategori, txtId, txtNama, cmbKondisi, txtProcessor, txtRam, txtStorage, txtResolusi, txtLumens, fieldKomputer, fieldProyektor);

                } catch (NumberFormatException ex) {
                    tampilkanAlert(Alert.AlertType.ERROR, "Kesalahan Format", "Format RAM tidak valid! Masukkan angka bulat (contoh: 16).");
                }

            } else if ("Proyektor Lab".equals(kategori)) {
                String resolusi = txtResolusi.getText().trim();
                String strLumens = txtLumens.getText().trim();

                if (resolusi.isEmpty() || strLumens.isEmpty()) {
                    tampilkanAlert(Alert.AlertType.WARNING, "Peringatan", "Seluruh kolom spesifikasi Proyektor wajib diisi!");
                    return;
                }

                // Error Handling: try-catch untuk konversi angka Lumens
                try {
                    int lumens = Integer.parseInt(strLumens);

                    if (lumens <= 0) {
                        tampilkanAlert(Alert.AlertType.WARNING, "Peringatan", "Nilai kecerahan (Lumens) harus lebih dari 0!");
                        return;
                    }

                    Proyektor proyektorBaru = new Proyektor(id, nama, kondisi, resolusi, lumens);
                    daftarAlat.add(proyektorBaru);
                    tampilkanAlert(Alert.AlertType.INFORMATION, "Berhasil",
                            "Data Proyektor berhasil ditambahkan ke inventaris lab!\n\n"
                            + "ID   : " + id + "\n"
                            + "Nama : " + nama + "\n"
                            + "Kondisi: " + kondisi);
                    resetForm(cmbKategori, txtId, txtNama, cmbKondisi, txtProcessor, txtRam, txtStorage, txtResolusi, txtLumens, fieldKomputer, fieldProyektor);

                } catch (NumberFormatException ex) {
                    tampilkanAlert(Alert.AlertType.ERROR, "Kesalahan Format", "Format Lumens tidak valid! Masukkan angka bulat (contoh: 4000).");
                }
            }
        });

        // Event: Tombol "Reset Form"
        btnReset.setOnAction(e -> {
            resetForm(cmbKategori, txtId, txtNama, cmbKondisi, txtProcessor, txtRam, txtStorage, txtResolusi, txtLumens, fieldKomputer, fieldProyektor);
        });

        // ========================================================================
        // KONFIGURASI SCENE & STAGE
        // ========================================================================

        VBox root = new VBox(15, headerBox, formSection, daftarSection);
        root.setPadding(new Insets(15));

        ScrollPane scrollPane = new ScrollPane(root);
        scrollPane.setFitToWidth(true);

        scene = new Scene(scrollPane, 680, 720);
        primaryStage.setTitle("Sistem Manajemen Laboratorium Komputer");
        primaryStage.setScene(scene);
        primaryStage.setResizable(true);
        primaryStage.show();
    }

    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    // Helper method: Menampilkan dialog Alert (sesuai modul Pert. 14)
    private void tampilkanAlert(Alert.AlertType tipe, String judul, String pesan) {
        Alert alert = new Alert(tipe);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }

    // Helper method: Mereset seluruh isian form ke kondisi awal
    private void resetForm(ComboBox<String> cmbKategori, TextField txtId, TextField txtNama,
                           ComboBox<String> cmbKondisi, TextField txtProcessor, TextField txtRam,
                           TextField txtStorage, TextField txtResolusi, TextField txtLumens,
                           VBox fieldKomputer, VBox fieldProyektor) {
        cmbKategori.setValue(null);
        cmbKategori.setPromptText("-- Pilih Kategori --");
        txtId.clear();
        txtNama.clear();
        cmbKondisi.setValue(null);
        cmbKondisi.setPromptText("-- Pilih Kondisi --");
        txtProcessor.clear();
        txtRam.clear();
        txtStorage.clear();
        txtResolusi.clear();
        txtLumens.clear();
        fieldKomputer.setVisible(false);
        fieldKomputer.setManaged(false);
        fieldProyektor.setVisible(false);
        fieldProyektor.setManaged(false);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
