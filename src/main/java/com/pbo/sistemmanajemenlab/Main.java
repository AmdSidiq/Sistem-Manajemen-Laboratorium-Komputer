package com.pbo.sistemmanajemenlab;

import com.pbo.sistemmanajemenlab.model.Alat;
import com.pbo.sistemmanajemenlab.model.Komputer;
import com.pbo.sistemmanajemenlab.model.Proyektor;

import java.util.ArrayList;
import java.util.Optional;
import java.util.Scanner;

import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class Main {

    public static void main(String[] args) {

        // Menggunakan ArrayList untuk menampung koleksi objek Alat laboratorium komputer
        ArrayList<Alat> daftarAlat = new ArrayList<>();

        // Instansiasi Object dari Subclass (Komputer & Proyektor) dan disimpan pada referensi Superclass (Alat)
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

        // SCANNER & CONTROL
        Scanner scanner = new Scanner(System.in);
        boolean running = true; // Variabel kontrol perulangan WHILE

        System.out.println("=====================================================");
        System.out.println("      SISTEM MANAJEMEN LABORATORIUM KOMPUTER         ");
        System.out.println("=====================================================");

        // CONTROL FLOW: WHILE LOOP
        while (running) {
            System.out.println("\n-------------------- MENU UTAMA --------------------");
            System.out.println("1. Tampilkan Semua Alat Lab Komputer");
            System.out.println("2. Tambah Alat Baru");
            System.out.println("3. Cari Alat Berdasarkan ID");
            System.out.println("4. Pinjam Alat");
            System.out.println("5. Kembalikan Alat");
            System.out.println("0. Keluar Program");
            System.out.println("----------------------------------------------------");
            System.out.print("Pilih opsi menu [0-5]: ");

            int pilihan = -1;

            // CONTROL FLOW: IF / ELSE untuk validasi input angka
            if (scanner.hasNextInt()) {
                pilihan = scanner.nextInt();
                scanner.nextLine(); // membersihkan newline buffer
            } else {
                System.out.println(">> Peringatan: Masukkan angka menu yang valid!");
                scanner.nextLine(); // membersihkan input salah
                continue;
            }

            // CONTROL FLOW: SWITCH-CASE
            switch (pilihan) {
                case 1:
                    // --- 1. TAMPILKAN SEMUA ALAT ---
                    System.out.println("\n=== DAFTAR SELURUH ALAT LABORATORIUM KOMPUTER ===");
                    if (daftarAlat.isEmpty()) {
                        System.out.println("Belum ada alat yang tersimpan di lab.");
                    } else {
                        // CONTROL FLOW: FOR LOOP
                        for (int i = 0; i < daftarAlat.size(); i++) {
                            System.out.println("\n[Data Alat ke-" + (i + 1) + "]");
                            // Memanggil method yang telah di-override di Subclass
                            daftarAlat.get(i).tampilkanInfo();
                        }
                    }
                    break;

                case 2:
                    // --- 2. TAMBAH ALAT BARU ---
                    System.out.println("\n=== TAMBAH ALAT BARU KE LAB KOMPUTER ===");
                    System.out.println("Pilih Kategori Alat:");
                    System.out.println("1. Komputer / PC Lab");
                    System.out.println("2. Proyektor Lab");
                    System.out.print("Pilihan [1/2]: ");

                    int kategori = -1;
                    if (scanner.hasNextInt()) {
                        kategori = scanner.nextInt();
                        scanner.nextLine();
                    } else {
                        System.out.println(">> Input pilihan kategori tidak valid!");
                        scanner.nextLine();
                        break;
                    }

                    // Input atribut umum (Superclass Alat)
                    System.out.print("Masukkan ID Alat   : ");
                    String id = scanner.nextLine();
                    System.out.print("Masukkan Nama Alat : ");
                    String nama = scanner.nextLine();
                    System.out.print("Masukkan Kondisi (Baik / Rusak Ringan / Rusak Berat): ");
                    String kondisi = scanner.nextLine();

                    // CONTROL FLOW: IF - ELSE IF - ELSE
                    if (kategori == 1) {
                        // Input spesifik komputer
                        System.out.print("Masukkan Processor (misal: Intel Core i5): ");
                        String processor = scanner.nextLine();
                        System.out.print("Masukkan Kapasitas RAM (GB): ");
                        int ram = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Masukkan Penyimpanan/Storage (misal: 512 GB SSD): ");
                        String storage = scanner.nextLine();

                        // Instansiasi Object Komputer (Subclass)
                        Komputer komputerBaru = new Komputer(id, nama, kondisi, processor, ram, storage);
                        daftarAlat.add(komputerBaru);
                        System.out.println(">> Sukses: Data Komputer berhasil ditambahkan ke inventaris lab!");

                    } else if (kategori == 2) {
                        // Input spesifik proyektor
                        System.out.print("Masukkan Resolusi (misal: 1920x1080): ");
                        String resolusi = scanner.nextLine();
                        System.out.print("Masukkan Tingkat Kecerahan (Lumens): ");
                        int lumens = scanner.nextInt();
                        scanner.nextLine();

                        // Instansiasi Object Proyektor (Subclass)
                        Proyektor proyektorBaru = new Proyektor(id, nama, kondisi, resolusi, lumens);
                        daftarAlat.add(proyektorBaru);
                        System.out.println(">> Sukses: Data Proyektor berhasil ditambahkan ke inventaris lab!");

                    } else {
                        System.out.println(">> Kategori tidak dikenali! Penambahan dibatalkan.");
                    }
                    break;

                case 3:
                    // --- 3. CARI ALAT BERDASARKAN ID ---
                    System.out.println("\n=== PENCARIAN ALAT LAB KOMPUTER ===");
                    System.out.print("Masukkan ID Alat yang ingin dicari: ");
                    String cariId = scanner.nextLine();

                    boolean ditemukan = false;
                    for (int i = 0; i < daftarAlat.size(); i++) {
                        if (daftarAlat.get(i).getIdAlat().equalsIgnoreCase(cariId)) {
                            System.out.println("\n>> Alat Ditemukan:");
                            daftarAlat.get(i).tampilkanInfo();
                            ditemukan = true;
                            break;
                        }
                    }

                    if (!ditemukan) {
                        System.out.println(">> Alat dengan ID '" + cariId + "' tidak ditemukan di lab.");
                    }
                    break;

                case 4:
                    // --- 4. PINJAM ALAT ---
                    System.out.println("\n=== PEMINJAMAN ALAT LAB KOMPUTER ===");
                    System.out.print("Masukkan ID Alat yang ingin dipinjam: ");
                    String pinjamId = scanner.nextLine();

                    boolean statusPinjam = false;
                    for (int i = 0; i < daftarAlat.size(); i++) {
                        if (daftarAlat.get(i).getIdAlat().equalsIgnoreCase(pinjamId)) {
                            statusPinjam = true;
                            if (daftarAlat.get(i).isTersedia()) {
                                daftarAlat.get(i).setTersedia(false);
                                System.out.println(">> Sukses: Alat '" + daftarAlat.get(i).getNamaAlat() + "' berhasil dipinjam!");
                            } else {
                                System.out.println(">> Gagal: Alat ini sedang dipinjam oleh pengguna lain!");
                            }
                            break;
                        }
                    }

                    if (!statusPinjam) {
                        System.out.println(">> Alat dengan ID '" + pinjamId + "' tidak ditemukan di lab.");
                    }
                    break;

                case 5:
                    // --- 5. KEMBALIKAN ALAT ---
                    System.out.println("\n=== PENGEMBALIAN ALAT LAB KOMPUTER ===");
                    System.out.print("Masukkan ID Alat yang ingin dikembalikan: ");
                    String kembaliId = scanner.nextLine();

                    boolean statusKembali = false;
                    for (int i = 0; i < daftarAlat.size(); i++) {
                        if (daftarAlat.get(i).getIdAlat().equalsIgnoreCase(kembaliId)) {
                            statusKembali = true;
                            if (!daftarAlat.get(i).isTersedia()) {
                                daftarAlat.get(i).setTersedia(true);
                                System.out.println(">> Sukses: Alat '" + daftarAlat.get(i).getNamaAlat() + "' telah berhasil dikembalikan ke lab!");
                            } else {
                                System.out.println(">> Informasi: Alat ini sudah ada di laboratorium (tidak sedang dipinjam).");
                            }
                            break;
                        }
                    }

                    if (!statusKembali) {
                        System.out.println(">> Alat dengan ID '" + kembaliId + "' tidak ditemukan di lab.");
                    }
                    break;

                case 0:
                    // --- KELUAR ---
                    System.out.println("\nTerima kasih telah menggunakan Sistem Manajemen Laboratorium Komputer!");
                    System.out.println("Program selesai.");
                    running = false;
                    break;

                default:
                    System.out.println(">> Menu tidak valid! Masukkan angka antara 0 sampai 5.");
                    break;
            }
        }

        scanner.close();
    }

    public static void launchDataAlat(String[] args) {
        Application.launch(DataAlatGui.class, args);
    }

    /**
     * GUI Pengelolaan Data Alat Laboratorium Komputer
     */
    public static class DataAlatGui extends Application {

        public static class DataAlatRow {
            private Alat alat;
            private int jumlah;
            private String updatedBy;

            public DataAlatRow(Alat alat, int jumlah, String updatedBy) {
                this.alat = alat;
                this.jumlah = jumlah;
                this.updatedBy = updatedBy;
            }

            public Alat getAlat() {
                return alat;
            }

            public void setAlat(Alat alat) {
                this.alat = alat;
            }

            public int getJumlah() {
                return jumlah;
            }

            public void setJumlah(int jumlah) {
                this.jumlah = jumlah;
            }

            public String getUpdatedBy() {
                return updatedBy;
            }

            public void setUpdatedBy(String updatedBy) {
                this.updatedBy = updatedBy;
            }

            public String getKategori() {
                if (alat instanceof Komputer) {
                    return "Komputer / PC Lab";
                } else if (alat instanceof Proyektor) {
                    return "Proyektor Lab";
                }
                return "Alat Umum";
            }

            public String getSpesifikasi() {
                if (alat instanceof Komputer) {
                    Komputer k = (Komputer) alat;
                    return k.getProcessor() + " | " + k.getRamGb() + " GB RAM | " + k.getStorage();
                } else if (alat instanceof Proyektor) {
                    Proyektor p = (Proyektor) alat;
                    return p.getResolusi() + " | " + p.getKecerahanLumens() + " Lumens";
                }
                return "-";
            }
        }

        private final ObservableList<DataAlatRow> masterData = FXCollections.observableArrayList();
        private FilteredList<DataAlatRow> filteredData;
        private TableView<DataAlatRow> tableAlat;

        @Override
        public void start(Stage primaryStage) {
            isiDataAwal();

            // ==================== HEADER ====================
            Label lblJudul = new Label("Sistem Manajemen Laboratorium Komputer");
            lblJudul.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
            Label lblSubjudul = new Label("Kelola Inventaris, Spesifikasi, dan Status Peminjaman Perangkat Lab Komputer");
            lblSubjudul.setStyle("-fx-font-size: 12px; -fx-text-fill: #666666;");

            VBox headerBox = new VBox(4, lblJudul, lblSubjudul);
            headerBox.setAlignment(Pos.CENTER);
            headerBox.setPadding(new Insets(10, 0, 5, 0));

            // ==================== PENCARIAN ====================
            TextField txtCari = new TextField();
            txtCari.setPromptText("Cari alat berdasarkan ID, nama, kategori, kondisi, atau petugas...");
            HBox.setHgrow(txtCari, Priority.ALWAYS);

            Button btnCari = new Button("Cari");
            btnCari.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white; -fx-font-weight: bold;");
            Button btnResetCari = new Button("Tampilkan Semua");
            btnResetCari.setStyle("-fx-background-color: #607D8B; -fx-text-fill: white;");

            HBox searchBox = new HBox(10, new Label("Pencarian:"), txtCari, btnCari, btnResetCari);
            searchBox.setAlignment(Pos.CENTER_LEFT);
            searchBox.setPadding(new Insets(10));
            searchBox.setStyle("-fx-border-color: #CCCCCC; -fx-border-radius: 5; -fx-background-color: #F9F9F9; -fx-background-radius: 5;");

            // ==================== FORM INPUT CRUD ====================
            Label lblFormTitle = new Label("Form Data Alat");
            lblFormTitle.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

            ComboBox<String> cmbKategori = new ComboBox<>(FXCollections.observableArrayList("Komputer / PC Lab", "Proyektor Lab"));
            cmbKategori.setPromptText("-- Pilih Kategori --");
            cmbKategori.setPrefWidth(220);

            TextField txtId = new TextField();
            txtId.setPromptText("Otomatis setelah pilih kategori");
            txtId.setEditable(false);
            txtId.setStyle("-fx-background-color: #EEEEEE;");

            TextField txtNama = new TextField();
            txtNama.setPromptText("Contoh: PC Workstation Lab 2");

            ComboBox<String> cmbKondisi = new ComboBox<>(FXCollections.observableArrayList("Baik", "Rusak Ringan", "Rusak Berat"));
            cmbKondisi.setPromptText("-- Pilih Kondisi --");
            cmbKondisi.setPrefWidth(220);

            TextField txtJumlah = new TextField();
            txtJumlah.setPromptText("Contoh: 1");

            TextField txtUpdatedBy = new TextField();
            txtUpdatedBy.setPromptText("Nama petugas (misal: Admin)");

            // Field khusus Komputer
            TextField txtProcessor = new TextField();
            txtProcessor.setPromptText("Contoh: Intel Core i5-12400");
            TextField txtRam = new TextField();
            txtRam.setPromptText("Contoh: 16");
            TextField txtStorage = new TextField();
            txtStorage.setPromptText("Contoh: 512 GB SSD");

            GridPane gridKomputer = new GridPane();
            gridKomputer.setHgap(10);
            gridKomputer.setVgap(8);
            gridKomputer.add(new Label("Processor:"), 0, 0);
            gridKomputer.add(txtProcessor, 1, 0);
            gridKomputer.add(new Label("RAM (GB):"), 2, 0);
            gridKomputer.add(txtRam, 3, 0);
            gridKomputer.add(new Label("Storage:"), 0, 1);
            gridKomputer.add(txtStorage, 1, 1);
            gridKomputer.setVisible(false);
            gridKomputer.setManaged(false);

            // Field khusus Proyektor
            TextField txtResolusi = new TextField();
            txtResolusi.setPromptText("Contoh: 1920x1080 (Full HD)");
            TextField txtLumens = new TextField();
            txtLumens.setPromptText("Contoh: 4000");

            GridPane gridProyektor = new GridPane();
            gridProyektor.setHgap(10);
            gridProyektor.setVgap(8);
            gridProyektor.add(new Label("Resolusi:"), 0, 0);
            gridProyektor.add(txtResolusi, 1, 0);
            gridProyektor.add(new Label("Kecerahan (Lumens):"), 2, 0);
            gridProyektor.add(txtLumens, 3, 0);
            gridProyektor.setVisible(false);
            gridProyektor.setManaged(false);

            GridPane gridUmum = new GridPane();
            gridUmum.setHgap(12);
            gridUmum.setVgap(10);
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

            // Tombol CRUD + Pinjam/Kembalikan
            Button btnTambah = new Button("Tambah");
            btnTambah.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-weight: bold;");
            Button btnEdit = new Button("Edit");
            btnEdit.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white; -fx-font-weight: bold;");
            Button btnHapus = new Button("Hapus");
            btnHapus.setStyle("-fx-background-color: #F44336; -fx-text-fill: white; -fx-font-weight: bold;");
            Button btnReset = new Button("Reset");
            btnReset.setStyle("-fx-background-color: #FF9800; -fx-text-fill: white;");
            Button btnTogglePinjam = new Button("Pinjam / Kembalikan");
            btnTogglePinjam.setStyle("-fx-background-color: #9C27B0; -fx-text-fill: white;");

            HBox tombolBox = new HBox(10, btnTambah, btnEdit, btnHapus, btnReset, new Separator(), btnTogglePinjam);
            tombolBox.setAlignment(Pos.CENTER_LEFT);
            tombolBox.setPadding(new Insets(5, 0, 0, 0));

            VBox formBox = new VBox(10, lblFormTitle, gridUmum, gridKomputer, gridProyektor, tombolBox);
            formBox.setPadding(new Insets(12));
            formBox.setStyle("-fx-border-color: #CCCCCC; -fx-border-radius: 5; -fx-background-color: #F9F9F9; -fx-background-radius: 5;");

            // ==================== TABEL DATA ALAT ====================
            tableAlat = new TableView<>();
            tableAlat.setPrefHeight(280);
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

            filteredData = new FilteredList<>(masterData, p -> true);
            tableAlat.setItems(filteredData);
            sesuaikanLebarKolom(tableAlat);

            // ==================== EVENT HANDLING ====================

            cmbKategori.setOnAction(e -> {
                String selected = cmbKategori.getValue();
                boolean isKomputer = "Komputer / PC Lab".equals(selected);
                boolean isProyektor = "Proyektor Lab".equals(selected);

                gridKomputer.setVisible(isKomputer);
                gridKomputer.setManaged(isKomputer);
                gridProyektor.setVisible(isProyektor);
                gridProyektor.setManaged(isProyektor);

                if (selected != null && tableAlat.getSelectionModel().getSelectedItem() == null) {
                    txtId.setText(generateIdAlat(selected));
                }
            });

            tableAlat.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
                if (newSel != null) {
                    Alat alat = newSel.getAlat();
                    txtId.setText(alat.getIdAlat());
                    txtId.setDisable(true);
                    txtNama.setText(alat.getNamaAlat());
                    cmbKondisi.setValue(alat.getKondisi());
                    txtJumlah.setText(String.valueOf(newSel.getJumlah()));
                    txtUpdatedBy.setText(newSel.getUpdatedBy());

                    if (alat instanceof Komputer) {
                        Komputer k = (Komputer) alat;
                        cmbKategori.setValue("Komputer / PC Lab");
                        gridKomputer.setVisible(true);
                        gridKomputer.setManaged(true);
                        gridProyektor.setVisible(false);
                        gridProyektor.setManaged(false);
                        txtProcessor.setText(k.getProcessor());
                        txtRam.setText(String.valueOf(k.getRamGb()));
                        txtStorage.setText(k.getStorage());
                    } else if (alat instanceof Proyektor) {
                        Proyektor p = (Proyektor) alat;
                        cmbKategori.setValue("Proyektor Lab");
                        gridKomputer.setVisible(false);
                        gridKomputer.setManaged(false);
                        gridProyektor.setVisible(true);
                        gridProyektor.setManaged(true);
                        txtResolusi.setText(p.getResolusi());
                        txtLumens.setText(String.valueOf(p.getKecerahanLumens()));
                    }
                }
            });

            Runnable aksiCari = () -> {
                String keyword = txtCari.getText().trim().toLowerCase();
                filteredData.setPredicate(row -> {
                    if (keyword.isEmpty()) {
                        return true;
                    }
                    return row.getAlat().getIdAlat().toLowerCase().contains(keyword)
                            || row.getAlat().getNamaAlat().toLowerCase().contains(keyword)
                            || row.getKategori().toLowerCase().contains(keyword)
                            || row.getAlat().getKondisi().toLowerCase().contains(keyword)
                            || row.getSpesifikasi().toLowerCase().contains(keyword)
                            || row.getUpdatedBy().toLowerCase().contains(keyword);
                });
            };
            btnCari.setOnAction(e -> aksiCari.run());
            txtCari.setOnAction(e -> aksiCari.run());

            btnResetCari.setOnAction(e -> {
                txtCari.clear();
                filteredData.setPredicate(p -> true);
            });

            Runnable aksiReset = () -> {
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
                gridKomputer.setVisible(false);
                gridKomputer.setManaged(false);
                gridProyektor.setVisible(false);
                gridProyektor.setManaged(false);
            };
            btnReset.setOnAction(e -> aksiReset.run());

            btnTambah.setOnAction(e -> {
                String kategori = cmbKategori.getValue();
                String nama = txtNama.getText().trim();
                String kondisi = cmbKondisi.getValue();
                String strJumlah = txtJumlah.getText().trim();
                String updatedBy = txtUpdatedBy.getText().trim();

                if (kategori == null || nama.isEmpty() || kondisi == null || strJumlah.isEmpty() || updatedBy.isEmpty()) {
                    tampilkanAlert(Alert.AlertType.WARNING, "Peringatan", "Seluruh kolom umum (Kategori, Nama, Kondisi, Jumlah, Diubah Oleh) wajib diisi!");
                    return;
                }

                String id = generateIdAlat(kategori);
                txtId.setText(id);

                int jumlah;
                try {
                    jumlah = Integer.parseInt(strJumlah);
                    if (jumlah <= 0) {
                        tampilkanAlert(Alert.AlertType.WARNING, "Peringatan", "Jumlah unit harus lebih dari 0!");
                        return;
                    }
                } catch (NumberFormatException ex) {
                    tampilkanAlert(Alert.AlertType.ERROR, "Kesalahan Format", "Format Jumlah harus berupa angka bulat!");
                    return;
                }

                if ("Komputer / PC Lab".equals(kategori)) {
                    String processor = txtProcessor.getText().trim();
                    String strRam = txtRam.getText().trim();
                    String storage = txtStorage.getText().trim();

                    if (processor.isEmpty() || strRam.isEmpty() || storage.isEmpty()) {
                        tampilkanAlert(Alert.AlertType.WARNING, "Peringatan", "Seluruh kolom spesifikasi Komputer wajib diisi!");
                        return;
                    }

                    try {
                        int ram = Integer.parseInt(strRam);
                        if (ram <= 0) {
                            tampilkanAlert(Alert.AlertType.WARNING, "Peringatan", "Kapasitas RAM harus lebih dari 0!");
                            return;
                        }
                        Alat baru = new Komputer(id, nama, kondisi, processor, ram, storage);
                        masterData.add(new DataAlatRow(baru, jumlah, updatedBy));
                        sesuaikanLebarKolom(tableAlat);
                        tampilkanAlert(Alert.AlertType.INFORMATION, "Berhasil", "Data Komputer '" + nama + "' berhasil ditambahkan!");
                        aksiReset.run();
                    } catch (NumberFormatException ex) {
                        tampilkanAlert(Alert.AlertType.ERROR, "Kesalahan Format", "Format RAM harus berupa angka bulat!");
                    }
                } else if ("Proyektor Lab".equals(kategori)) {
                    String resolusi = txtResolusi.getText().trim();
                    String strLumens = txtLumens.getText().trim();

                    if (resolusi.isEmpty() || strLumens.isEmpty()) {
                        tampilkanAlert(Alert.AlertType.WARNING, "Peringatan", "Seluruh kolom spesifikasi Proyektor wajib diisi!");
                        return;
                    }

                    try {
                        int lumens = Integer.parseInt(strLumens);
                        if (lumens <= 0) {
                            tampilkanAlert(Alert.AlertType.WARNING, "Peringatan", "Kecerahan (Lumens) harus lebih dari 0!");
                            return;
                        }
                        Alat baru = new Proyektor(id, nama, kondisi, resolusi, lumens);
                        masterData.add(new DataAlatRow(baru, jumlah, updatedBy));
                        sesuaikanLebarKolom(tableAlat);
                        tampilkanAlert(Alert.AlertType.INFORMATION, "Berhasil", "Data Proyektor '" + nama + "' berhasil ditambahkan!");
                        aksiReset.run();
                    } catch (NumberFormatException ex) {
                        tampilkanAlert(Alert.AlertType.ERROR, "Kesalahan Format", "Format Lumens harus berupa angka bulat!");
                    }
                }
            });

            btnEdit.setOnAction(e -> {
                DataAlatRow selected = tableAlat.getSelectionModel().getSelectedItem();
                if (selected == null) {
                    tampilkanAlert(Alert.AlertType.WARNING, "Peringatan", "Pilih terlebih dahulu baris data alat di tabel yang ingin diubah!");
                    return;
                }

                String kategori = cmbKategori.getValue();
                String nama = txtNama.getText().trim();
                String kondisi = cmbKondisi.getValue();
                String strJumlah = txtJumlah.getText().trim();
                String updatedBy = txtUpdatedBy.getText().trim();

                if (kategori == null || nama.isEmpty() || kondisi == null || strJumlah.isEmpty() || updatedBy.isEmpty()) {
                    tampilkanAlert(Alert.AlertType.WARNING, "Peringatan", "Seluruh kolom umum wajib diisi!");
                    return;
                }

                int jumlah;
                try {
                    jumlah = Integer.parseInt(strJumlah);
                    if (jumlah <= 0) {
                        tampilkanAlert(Alert.AlertType.WARNING, "Peringatan", "Jumlah unit harus lebih dari 0!");
                        return;
                    }
                } catch (NumberFormatException ex) {
                    tampilkanAlert(Alert.AlertType.ERROR, "Kesalahan Format", "Format Jumlah harus berupa angka bulat!");
                    return;
                }

                boolean statusSebelumnya = selected.getAlat().isTersedia();
                String id = selected.getAlat().getIdAlat();

                if ("Komputer / PC Lab".equals(kategori)) {
                    String processor = txtProcessor.getText().trim();
                    String strRam = txtRam.getText().trim();
                    String storage = txtStorage.getText().trim();

                    if (processor.isEmpty() || strRam.isEmpty() || storage.isEmpty()) {
                        tampilkanAlert(Alert.AlertType.WARNING, "Peringatan", "Seluruh kolom spesifikasi Komputer wajib diisi!");
                        return;
                    }

                    try {
                        int ram = Integer.parseInt(strRam);
                        if (ram <= 0) {
                            tampilkanAlert(Alert.AlertType.WARNING, "Peringatan", "Kapasitas RAM harus lebih dari 0!");
                            return;
                        }
                        Alat updated = new Komputer(id, nama, kondisi, processor, ram, storage);
                        updated.setTersedia(statusSebelumnya);
                        selected.setAlat(updated);
                        selected.setJumlah(jumlah);
                        selected.setUpdatedBy(updatedBy);
                        tableAlat.refresh();
                        sesuaikanLebarKolom(tableAlat);
                        tampilkanAlert(Alert.AlertType.INFORMATION, "Berhasil", "Data alat '" + id + "' berhasil diperbarui!");
                        aksiReset.run();
                    } catch (NumberFormatException ex) {
                        tampilkanAlert(Alert.AlertType.ERROR, "Kesalahan Format", "Format RAM harus berupa angka bulat!");
                    }
                } else if ("Proyektor Lab".equals(kategori)) {
                    String resolusi = txtResolusi.getText().trim();
                    String strLumens = txtLumens.getText().trim();

                    if (resolusi.isEmpty() || strLumens.isEmpty()) {
                        tampilkanAlert(Alert.AlertType.WARNING, "Peringatan", "Seluruh kolom spesifikasi Proyektor wajib diisi!");
                        return;
                    }

                    try {
                        int lumens = Integer.parseInt(strLumens);
                        if (lumens <= 0) {
                            tampilkanAlert(Alert.AlertType.WARNING, "Peringatan", "Kecerahan (Lumens) harus lebih dari 0!");
                            return;
                        }
                        Alat updated = new Proyektor(id, nama, kondisi, resolusi, lumens);
                        updated.setTersedia(statusSebelumnya);
                        selected.setAlat(updated);
                        selected.setJumlah(jumlah);
                        selected.setUpdatedBy(updatedBy);
                        tableAlat.refresh();
                        sesuaikanLebarKolom(tableAlat);
                        tampilkanAlert(Alert.AlertType.INFORMATION, "Berhasil", "Data alat '" + id + "' berhasil diperbarui!");
                        aksiReset.run();
                    } catch (NumberFormatException ex) {
                        tampilkanAlert(Alert.AlertType.ERROR, "Kesalahan Format", "Format Lumens harus berupa angka bulat!");
                    }
                }
            });

            btnHapus.setOnAction(e -> {
                DataAlatRow selected = tableAlat.getSelectionModel().getSelectedItem();
                if (selected == null) {
                    tampilkanAlert(Alert.AlertType.WARNING, "Peringatan", "Pilih terlebih dahulu baris data alat di tabel yang ingin dihapus!");
                    return;
                }

                Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
                confirm.setTitle("Konfirmasi Hapus");
                confirm.setHeaderText(null);
                confirm.setContentText("Yakin ingin menghapus alat '" + selected.getAlat().getNamaAlat() + "' (" + selected.getAlat().getIdAlat() + ")?");
                Optional<ButtonType> result = confirm.showAndWait();

                if (result.isPresent() && result.get() == ButtonType.OK) {
                    masterData.remove(selected);
                    aksiReset.run();
                    tampilkanAlert(Alert.AlertType.INFORMATION, "Berhasil", "Data alat berhasil dihapus!");
                }
            });

            btnTogglePinjam.setOnAction(e -> {
                DataAlatRow selected = tableAlat.getSelectionModel().getSelectedItem();
                if (selected == null) {
                    tampilkanAlert(Alert.AlertType.WARNING, "Peringatan", "Pilih baris alat di tabel terlebih dahulu!");
                    return;
                }

                Alat alat = selected.getAlat();
                if (alat.isTersedia()) {
                    alat.setTersedia(false);
                    tampilkanAlert(Alert.AlertType.INFORMATION, "Peminjaman Berhasil",
                            "Alat '" + alat.getNamaAlat() + "' berhasil dipinjam!");
                } else {
                    alat.setTersedia(true);
                    tampilkanAlert(Alert.AlertType.INFORMATION, "Pengembalian Berhasil",
                            "Alat '" + alat.getNamaAlat() + "' telah dikembalikan ke lab!");
                }
                tableAlat.refresh();
            });

            txtNama.setOnAction(e -> btnTambah.fire());
            txtUpdatedBy.setOnAction(e -> {
                if (tableAlat.getSelectionModel().getSelectedItem() != null) {
                    btnEdit.fire();
                } else {
                    btnTambah.fire();
                }
            });

            // ==================== ROOT & SCENE ====================
            VBox root = new VBox(12, headerBox, searchBox, formBox, tableAlat);
            root.setPadding(new Insets(15));
            VBox.setVgrow(tableAlat, Priority.ALWAYS);

            Scene scene = new Scene(root, 1120, 700);
            primaryStage.setTitle("Sistem Manajemen Laboratorium Komputer");
            primaryStage.setMinWidth(900);
            primaryStage.setScene(scene);
            primaryStage.show();
        }

        private void sesuaikanLebarKolom(TableView<DataAlatRow> table) {
            for (TableColumn<DataAlatRow, ?> col : table.getColumns()) {
                javafx.scene.text.Text textHeader = new javafx.scene.text.Text(col.getText());
                double maxLebar = textHeader.getLayoutBounds().getWidth();

                for (int i = 0; i < table.getItems().size(); i++) {
                    Object cellData = col.getCellData(i);
                    if (cellData != null) {
                        javafx.scene.text.Text textCell = new javafx.scene.text.Text(cellData.toString());
                        double lebarCell = textCell.getLayoutBounds().getWidth();
                        if (lebarCell > maxLebar) {
                            maxLebar = lebarCell;
                        }
                    }
                }

                double lebarFinal = maxLebar + 30.0;
                col.setPrefWidth(lebarFinal);
                col.setMinWidth(lebarFinal);
            }
        }

        private void isiDataAwal() {
            masterData.add(new DataAlatRow(new Komputer("PC-001", "PC Workstation Lab 1", "Baik", "Intel Core i7-12700", 32, "1 TB NVMe SSD"), 10, "Admin"));
            masterData.add(new DataAlatRow(new Komputer("PC-002", "PC Client Lab 1", "Baik", "Intel Core i5-11400", 16, "512 GB SSD"), 25, "Admin"));
            masterData.add(new DataAlatRow(new Komputer("PC-003", "PC Client Lab 2", "Rusak Ringan", "Intel Core i3-10100", 8, "256 GB SSD"), 2, "Petugas"));
            masterData.add(new DataAlatRow(new Komputer("PC-004", "Laptop HP Victus", "Baik", "Intel Core i7-11300", 16, "512 GB SSD"), 5, "Admin"));
            masterData.add(new DataAlatRow(new Proyektor("PRJ-001", "Proyektor Epson EB-E01", "Baik", "1024x768 (XGA)", 3300), 2, "Admin"));
            masterData.add(new DataAlatRow(new Proyektor("PRJ-002", "Proyektor BenQ MX560", "Baik", "1920x1080 (Full HD)", 4000), 1, "Petugas"));
            masterData.add(new DataAlatRow(new Proyektor("PRJ-003", "Proyektor InFocus IN112x", "Rusak Ringan", "800x600 (SVGA)", 3800), 1, "Petugas"));
        }

        private String generateIdAlat(String kategori) {
            String prefix = "Komputer / PC Lab".equals(kategori) ? "PC-" : "PRJ-";
            int maxNum = 0;
            for (DataAlatRow row : masterData) {
                String existingId = row.getAlat().getIdAlat();
                if (existingId != null && existingId.toUpperCase().startsWith(prefix)) {
                    try {
                        int num = Integer.parseInt(existingId.substring(prefix.length()));
                        if (num > maxNum) {
                            maxNum = num;
                        }
                    } catch (NumberFormatException ignored) {
                        // Abaikan ID lama yang tidak mengikuti pola angka
                    }
                }
            }
            return String.format("%s%03d", prefix, maxNum + 1);
        }

        private void tampilkanAlert(Alert.AlertType tipe, String judul, String pesan) {
            Alert alert = new Alert(tipe);
            alert.setTitle(judul);
            alert.setHeaderText(null);
            alert.setContentText(pesan);
            alert.showAndWait();
        }
    }
}
