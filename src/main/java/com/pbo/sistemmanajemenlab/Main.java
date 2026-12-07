package com.pbo.sistemmanajemenlab;

import com.pbo.sistemmanajemenlab.controller.DashboardController;
import com.pbo.sistemmanajemenlab.controller.DataAlatController;
import com.pbo.sistemmanajemenlab.controller.LaporanKerusakanController;
import com.pbo.sistemmanajemenlab.controller.LoginController;
import com.pbo.sistemmanajemenlab.controller.RuanganController;
import com.pbo.sistemmanajemenlab.controller.JadwalPenggunaanController;
import com.pbo.sistemmanajemenlab.controller.UserController;
import com.pbo.sistemmanajemenlab.model.Alat;
import com.pbo.sistemmanajemenlab.model.InventarisModel;
import com.pbo.sistemmanajemenlab.model.Komputer;
import com.pbo.sistemmanajemenlab.model.LaporanKerusakanModel;
import com.pbo.sistemmanajemenlab.model.LoginModel;
import com.pbo.sistemmanajemenlab.model.Proyektor;
import com.pbo.sistemmanajemenlab.model.RuanganModel;
import com.pbo.sistemmanajemenlab.model.JadwalPenggunaanModel;
import com.pbo.sistemmanajemenlab.model.UserModel;
import com.pbo.sistemmanajemenlab.session.Session;
import com.pbo.sistemmanajemenlab.view.DashboardView;
import com.pbo.sistemmanajemenlab.view.DataAlatView;
import com.pbo.sistemmanajemenlab.view.LaporanKerusakanView;
import com.pbo.sistemmanajemenlab.view.LoginView;
import com.pbo.sistemmanajemenlab.view.RuanganView;
import com.pbo.sistemmanajemenlab.view.JadwalPenggunaanView;
import com.pbo.sistemmanajemenlab.view.UserView;

import java.util.ArrayList;
import java.util.Scanner;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Kelas utama Sistem Manajemen Laboratorium Komputer.
 * Menyediakan mode terminal interaktif (Scanner) dan titik masuk GUI JavaFX berbasis MVC.
 */
public class Main {

    private static final int MENU_LIHAT = 1;
    private static final int MENU_TAMBAH = 2;
    private static final int MENU_CARI = 3;
    private static final int MENU_PINJAM = 4;
    private static final int MENU_KEMBALIKAN = 5;
    private static final int MENU_KELUAR = 0;

    private static final int KATEGORI_KOMPUTER = 1;
    private static final int KATEGORI_PROYEKTOR = 2;
    private static final int INPUT_TIDAK_VALID = -1;

    /**
     * Titik masuk program mode terminal berbasis Scanner dan Control Flow.
     *
     * @param args argumen baris perintah
     */
    public static void main(String[] args) {
        ArrayList<Alat> daftarAlat = new ArrayList<>();
        isiDataAwalTerminal(daftarAlat);

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("=====================================================");
        System.out.println("      SISTEM MANAJEMEN LABORATORIUM KOMPUTER         ");
        System.out.println("=====================================================");

        while (running) {
            tampilkanMenuUtama();
            int pilihan = bacaAngka(scanner);
            if (pilihan == INPUT_TIDAK_VALID) {
                System.out.println(">> Peringatan: Masukkan angka menu yang valid!");
                continue;
            }

            switch (pilihan) {
                case MENU_LIHAT:
                    tampilkanSemuaAlat(daftarAlat);
                    break;
                case MENU_TAMBAH:
                    tambahAlatBaru(scanner, daftarAlat);
                    break;
                case MENU_CARI:
                    cariAlatTerminal(scanner, daftarAlat);
                    break;
                case MENU_PINJAM:
                    pinjamAlatTerminal(scanner, daftarAlat);
                    break;
                case MENU_KEMBALIKAN:
                    kembalikanAlatTerminal(scanner, daftarAlat);
                    break;
                case MENU_KELUAR:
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

    private static void isiDataAwalTerminal(ArrayList<Alat> daftarAlat) {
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
    }

    private static void tampilkanMenuUtama() {
        System.out.println("\n-------------------- MENU UTAMA --------------------");
        System.out.println("1. Tampilkan Semua Alat Lab Komputer");
        System.out.println("2. Tambah Alat Baru");
        System.out.println("3. Cari Alat Berdasarkan ID");
        System.out.println("4. Pinjam Alat");
        System.out.println("5. Kembalikan Alat");
        System.out.println("0. Keluar Program");
        System.out.println("----------------------------------------------------");
        System.out.print("Pilih opsi menu [0-5]: ");
    }

    private static int bacaAngka(Scanner scanner) {
        if (scanner.hasNextInt()) {
            int nilai = scanner.nextInt();
            scanner.nextLine();
            return nilai;
        }
        scanner.nextLine();
        return INPUT_TIDAK_VALID;
    }

    private static void tampilkanSemuaAlat(ArrayList<Alat> daftarAlat) {
        System.out.println("\n=== DAFTAR SELURUH ALAT LABORATORIUM KOMPUTER ===");
        if (daftarAlat.isEmpty()) {
            System.out.println("Belum ada alat yang tersimpan di lab.");
            return;
        }
        for (int i = 0; i < daftarAlat.size(); i++) {
            System.out.println("\n[Data Alat ke-" + (i + 1) + "]");
            daftarAlat.get(i).tampilkanInfo();
        }
    }

    private static void tambahAlatBaru(Scanner scanner, ArrayList<Alat> daftarAlat) {
        System.out.println("\n=== TAMBAH ALAT BARU KE LAB KOMPUTER ===");
        System.out.println("Pilih Kategori Alat:");
        System.out.println("1. Komputer / PC Lab");
        System.out.println("2. Proyektor Lab");
        System.out.print("Pilihan [1/2]: ");

        int kategori = bacaAngka(scanner);
        if (kategori != KATEGORI_KOMPUTER && kategori != KATEGORI_PROYEKTOR) {
            System.out.println(">> Input pilihan kategori tidak valid!");
            return;
        }

        System.out.print("Masukkan ID Alat   : ");
        String id = scanner.nextLine();
        System.out.print("Masukkan Nama Alat : ");
        String nama = scanner.nextLine();
        System.out.print("Masukkan Kondisi (Baik / Rusak Ringan / Rusak Berat): ");
        String kondisi = scanner.nextLine();

        if (kategori == KATEGORI_KOMPUTER) {
            System.out.print("Masukkan Processor (misal: Intel Core i5): ");
            String processor = scanner.nextLine();
            System.out.print("Masukkan Kapasitas RAM (GB): ");
            int ram = bacaAngka(scanner);
            if (ram <= 0) {
                System.out.println(">> Kapasitas RAM harus berupa angka positif!");
                return;
            }
            System.out.print("Masukkan Penyimpanan/Storage (misal: 512 GB SSD): ");
            String storage = scanner.nextLine();

            daftarAlat.add(new Komputer(id, nama, kondisi, processor, ram, storage));
            System.out.println(">> Sukses: Data Komputer berhasil ditambahkan ke inventaris lab!");
        } else {
            System.out.print("Masukkan Resolusi (misal: 1920x1080): ");
            String resolusi = scanner.nextLine();
            System.out.print("Masukkan Tingkat Kecerahan (Lumens): ");
            int lumens = bacaAngka(scanner);
            if (lumens <= 0) {
                System.out.println(">> Tingkat kecerahan harus berupa angka positif!");
                return;
            }

            daftarAlat.add(new Proyektor(id, nama, kondisi, resolusi, lumens));
            System.out.println(">> Sukses: Data Proyektor berhasil ditambahkan ke inventaris lab!");
        }
    }

    private static void cariAlatTerminal(Scanner scanner, ArrayList<Alat> daftarAlat) {
        System.out.println("\n=== PENCARIAN ALAT LAB KOMPUTER ===");
        System.out.print("Masukkan ID Alat yang ingin dicari: ");
        String cariId = scanner.nextLine();

        Alat hasil = cariAlatById(daftarAlat, cariId);
        if (hasil != null) {
            System.out.println("\n>> Alat Ditemukan:");
            hasil.tampilkanInfo();
        } else {
            System.out.println(">> Alat dengan ID '" + cariId + "' tidak ditemukan di lab.");
        }
    }

    private static void pinjamAlatTerminal(Scanner scanner, ArrayList<Alat> daftarAlat) {
        System.out.println("\n=== PEMINJAMAN ALAT LAB KOMPUTER ===");
        System.out.print("Masukkan ID Alat yang ingin dipinjam: ");
        String pinjamId = scanner.nextLine();

        Alat alat = cariAlatById(daftarAlat, pinjamId);
        if (alat == null) {
            System.out.println(">> Alat dengan ID '" + pinjamId + "' tidak ditemukan di lab.");
            return;
        }
        if (alat.isTersedia()) {
            alat.setTersedia(false);
            System.out.println(">> Sukses: Alat '" + alat.getNamaAlat() + "' berhasil dipinjam!");
        } else {
            System.out.println(">> Gagal: Alat ini sedang dipinjam oleh pengguna lain!");
        }
    }

    private static void kembalikanAlatTerminal(Scanner scanner, ArrayList<Alat> daftarAlat) {
        System.out.println("\n=== PENGEMBALIAN ALAT LAB KOMPUTER ===");
        System.out.print("Masukkan ID Alat yang ingin dikembalikan: ");
        String kembaliId = scanner.nextLine();

        Alat alat = cariAlatById(daftarAlat, kembaliId);
        if (alat == null) {
            System.out.println(">> Alat dengan ID '" + kembaliId + "' tidak ditemukan di lab.");
            return;
        }
        if (!alat.isTersedia()) {
            alat.setTersedia(true);
            System.out.println(">> Sukses: Alat '" + alat.getNamaAlat() + "' telah berhasil dikembalikan ke lab!");
        } else {
            System.out.println(">> Informasi: Alat ini sudah ada di laboratorium (tidak sedang dipinjam).");
        }
    }

    private static Alat cariAlatById(ArrayList<Alat> daftarAlat, String id) {
        for (Alat alat : daftarAlat) {
            if (alat.getIdAlat().equalsIgnoreCase(id)) {
                return alat;
            }
        }
        return null;
    }

    /**
     * Meluncurkan antarmuka GUI JavaFX untuk Sistem Manajemen Laboratorium Komputer.
     *
     * @param args argumen baris perintah
     */
    public static void launchDataAlat(String[] args) {
        Application.launch(DataAlatGui.class, args);
    }

    /**
     * Titik masuk GUI JavaFX yang merangkai arsitektur MVC:
     * InventarisModel (Model), DataAlatView (View), dan DataAlatController (Controller).
     */
    public static class DataAlatGui extends Application {

        private static final double LEBAR_WINDOW = 1120.0;
        private static final double TINGGI_WINDOW = 700.0;
        private static final double MIN_LEBAR_WINDOW = 900.0;

        /**
         * Membangun dan menampilkan jendela utama aplikasi GUI JavaFX.
         *
         * @param primaryStage jendela utama JavaFX
         */
        @Override
        public void start(Stage primaryStage) {
            LoginModel loginModel = new LoginModel();
            LoginView loginView = new LoginView();
            DashboardView dashboardView = new DashboardView();

            InventarisModel alatModel = new InventarisModel();
            alatModel.isiDataAwal();
            DataAlatView alatView = new DataAlatView();

            LaporanKerusakanModel laporanModel = new LaporanKerusakanModel();
            laporanModel.isiDataAwal();
            LaporanKerusakanView laporanView = new LaporanKerusakanView();
            laporanView.getBtnKembaliDataAlat().setText("← Dashboard");

            RuanganModel ruanganModel = new RuanganModel();
            ruanganModel.isiDataAwal();
            RuanganView ruanganView = new RuanganView();
            ruanganView.getBtnKeDataAlat().setText("← Dashboard");

            JadwalPenggunaanModel jadwalModel = new JadwalPenggunaanModel();
            jadwalModel.isiDataAwal();
            JadwalPenggunaanView jadwalView = new JadwalPenggunaanView(ruanganModel);
            jadwalView.getBtnKembaliRuangan().setText("← Dashboard");

            UserModel userModel = new UserModel();
            userModel.isiDataAwal();
            UserView userView = new UserView();
            userView.getBtnKeDataAlat().setText("← Dashboard");

            Scene scene = new Scene(loginView.getRoot(), LEBAR_WINDOW, TINGGI_WINDOW);

            DashboardController dashboardController = new DashboardController(
                    dashboardView,
                    () -> scene.setRoot(alatView.getRoot()),
                    () -> scene.setRoot(laporanView.getRoot()),
                    () -> scene.setRoot(jadwalView.getRoot()),
                    () -> scene.setRoot(ruanganView.getRoot()),
                    () -> scene.setRoot(userView.getRoot()),
                    () -> scene.setRoot(loginView.getRoot())
            );

            new LoginController(loginModel, loginView, () -> {
                dashboardController.perbaruiTampilanRole();
                terapkanHakAksesShortcut(alatView, laporanView, ruanganView);
                scene.setRoot(dashboardView.getRoot());
            });

            new DataAlatController(
                    alatModel, alatView,
                    () -> scene.setRoot(laporanView.getRoot()),
                    () -> scene.setRoot(ruanganView.getRoot()),
                    () -> scene.setRoot(userView.getRoot()),
                    () -> scene.setRoot(dashboardView.getRoot())
            );
            new LaporanKerusakanController(
                    laporanModel, laporanView,
                    () -> scene.setRoot(dashboardView.getRoot()),
                    () -> scene.setRoot(ruanganView.getRoot()),
                    () -> scene.setRoot(userView.getRoot())
            );
            new RuanganController(
                    ruanganModel, ruanganView,
                    () -> scene.setRoot(dashboardView.getRoot()),
                    () -> scene.setRoot(laporanView.getRoot()),
                    () -> scene.setRoot(jadwalView.getRoot())
            );
            new JadwalPenggunaanController(jadwalModel, jadwalView,
                    () -> scene.setRoot(dashboardView.getRoot()));
            new UserController(
                    userModel, userView,
                    () -> scene.setRoot(dashboardView.getRoot()),
                    () -> scene.setRoot(laporanView.getRoot()),
                    () -> scene.setRoot(ruanganView.getRoot())
            );

            primaryStage.setTitle("Sistem Manajemen Laboratorium Komputer");
            primaryStage.setMinWidth(MIN_LEBAR_WINDOW);
            primaryStage.setScene(scene);
            primaryStage.show();
        }

        private void terapkanHakAksesShortcut(DataAlatView alatView,
                                              LaporanKerusakanView laporanView,
                                              RuanganView ruanganView) {
            String role = Session.getRole() != null ? Session.getRole().trim().toLowerCase() : "";
            boolean isAdmin = "admin".equals(role);
            boolean bolehRuangan = isAdmin || "kepala lab".equals(role) || "kepalalab".equals(role)
                    || "kepala laboratorium".equals(role) || "mahasiswa".equals(role);

            alatView.getBtnKeRuanganLab().setVisible(bolehRuangan);
            alatView.getBtnKeRuanganLab().setManaged(bolehRuangan);
            alatView.getBtnKeManajemenUser().setVisible(isAdmin);
            alatView.getBtnKeManajemenUser().setManaged(isAdmin);

            laporanView.getBtnKeRuanganLab().setVisible(bolehRuangan);
            laporanView.getBtnKeRuanganLab().setManaged(bolehRuangan);
            laporanView.getBtnKeManajemenUser().setVisible(isAdmin);
            laporanView.getBtnKeManajemenUser().setManaged(isAdmin);

            ruanganView.getBtnKeLaporanKerusakan().setVisible(true);
            ruanganView.getBtnKeLaporanKerusakan().setManaged(true);
        }
    }
}
