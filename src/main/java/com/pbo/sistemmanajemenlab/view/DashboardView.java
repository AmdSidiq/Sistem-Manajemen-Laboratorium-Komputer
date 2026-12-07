package com.pbo.sistemmanajemenlab.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;

/**
 * Lapisan View pada arsitektur MVC untuk halaman Dashboard Sistem Manajemen Laboratorium Komputer.
 * Menampilkan sapaan pengguna dan tombol menu modul yang disesuaikan dengan hak akses role.
 */
public class DashboardView {

    private static final double LEBAR_SIDEBAR = 250.0;
    private static final double TINGGI_TOMBOL_MENU = 40.0;

    private final BorderPane root;
    private final Label lblWelcome = new Label("Selamat datang!");
    private final Label lblRoleInfo = new Label();

    private final Button btnDataAlat = new Button("Data Alat");
    private final Button btnLaporanKerusakan = new Button("Laporan Kerusakan");
    private final Button btnPenggunaanLab = new Button("Penggunaan & Jadwal Lab");
    private final Button btnRuanganLab = new Button("Ruangan Lab");
    private final Button btnManajemenUser = new Button("Manajemen User");
    private final Button btnLogout = new Button("Logout");

    /**
     * Membangun tata letak Dashboard dengan sidebar menu di sebelah kiri dan panel sambutan di tengah.
     */
    public DashboardView() {
        VBox sidebar = buatSidebar();
        VBox kontenUtama = buatKontenUtama();

        root = new BorderPane();
        root.setLeft(sidebar);
        root.setCenter(kontenUtama);
    }

    private VBox buatSidebar() {
        lblWelcome.setStyle("-fx-text-fill: white; -fx-font-size: 15px; -fx-font-weight: bold;");
        lblWelcome.setWrapText(true);

        Button[] menuButtons = {
                btnDataAlat, btnLaporanKerusakan, btnPenggunaanLab, btnRuanganLab, btnManajemenUser
        };
        for (Button btn : menuButtons) {
            btn.setMaxWidth(Double.MAX_VALUE);
            btn.setPrefHeight(TINGGI_TOMBOL_MENU);
            btn.setStyle("-fx-background-color: #3949AB; -fx-text-fill: white; -fx-font-size: 13px; -fx-font-weight: bold;");
        }

        btnLogout.setMaxWidth(Double.MAX_VALUE);
        btnLogout.setPrefHeight(TINGGI_TOMBOL_MENU);
        btnLogout.setStyle("-fx-background-color: #E53935; -fx-text-fill: white; -fx-font-size: 13px; -fx-font-weight: bold;");

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        VBox sidebar = new VBox(10,
                lblWelcome,
                btnDataAlat,
                btnLaporanKerusakan,
                btnPenggunaanLab,
                btnRuanganLab,
                btnManajemenUser,
                spacer,
                btnLogout
        );
        sidebar.setPrefWidth(LEBAR_SIDEBAR);
        sidebar.setPadding(new Insets(20));
        sidebar.setStyle("-fx-background-color: #1A237E;");
        return sidebar;
    }

    private VBox buatKontenUtama() {
        Label lblJudul = new Label("SISTEM MANAJEMEN LABORATORIUM KOMPUTER");
        lblJudul.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #1A237E;");

        lblRoleInfo.setStyle("-fx-font-size: 14px; -fx-text-fill: #444444;");
        lblRoleInfo.setWrapText(true);

        VBox card = new VBox(12, lblJudul, lblRoleInfo);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(35));
        card.setMaxWidth(620);
        card.setStyle("-fx-background-color: white; -fx-border-color: #D0D7DE; -fx-border-radius: 10; -fx-background-radius: 10;");

        VBox konten = new VBox(card);
        konten.setAlignment(Pos.CENTER);
        konten.setPadding(new Insets(30));
        konten.setStyle("-fx-background-color: #F4F6F9;");
        return konten;
    }

    /**
     * Mengatur visibilitas tombol menu pada sidebar tanpa meninggalkan ruang kosong.
     *
     * @param tombol tombol menu yang diatur
     * @param tampil true untuk menampilkan, false untuk menyembunyikan
     */
    public void aturVisibilitasMenu(Button tombol, boolean tampil) {
        tombol.setVisible(tampil);
        tombol.setManaged(tampil);
    }

    public BorderPane getRoot() {
        return root;
    }

    public Label getLblWelcome() {
        return lblWelcome;
    }

    public Label getLblRoleInfo() {
        return lblRoleInfo;
    }

    public Button getBtnDataAlat() {
        return btnDataAlat;
    }

    public Button getBtnLaporanKerusakan() {
        return btnLaporanKerusakan;
    }

    public Button getBtnPenggunaanLab() {
        return btnPenggunaanLab;
    }

    public Button getBtnRuanganLab() {
        return btnRuanganLab;
    }

    public Button getBtnManajemenUser() {
        return btnManajemenUser;
    }

    public Button getBtnLogout() {
        return btnLogout;
    }
}
