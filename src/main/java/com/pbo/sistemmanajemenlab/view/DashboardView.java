package com.pbo.sistemmanajemenlab.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;

/**
 * Lapisan View pada arsitektur MVC untuk halaman Dashboard Sistem Manajemen Laboratorium Komputer.
 * Menampilkan sidebar navigasi modern dan panel sambutan sesuai hak akses role.
 */
public class DashboardView {

    private static final double LEBAR_SIDEBAR = 270.0;
    private static final double TINGGI_TOMBOL_MENU = 40.0;

    private static final String STYLE_MENU_IDLE = "-fx-background-color: transparent; -fx-text-fill: #E8EAF6; "
            + "-fx-font-size: 13px; -fx-font-weight: bold; -fx-alignment: CENTER_LEFT; "
            + "-fx-padding: 0 14 0 14; -fx-background-radius: 10;";
    private static final String STYLE_MENU_HOVER = "-fx-background-color: rgba(255,255,255,0.12); -fx-text-fill: #FFFFFF; "
            + "-fx-font-size: 13px; -fx-font-weight: bold; -fx-alignment: CENTER_LEFT; "
            + "-fx-padding: 0 14 0 14; -fx-background-radius: 10;";
    private static final String STYLE_MENU_AKTIF = "-fx-background-color: #C5CAE9; -fx-text-fill: #1A237E; "
            + "-fx-font-size: 13px; -fx-font-weight: bold; -fx-alignment: CENTER_LEFT; "
            + "-fx-padding: 0 14 0 14; -fx-background-radius: 10;";

    private final BorderPane root;
    private final Label lblWelcome = new Label("Selamat datang!");
    private final Label lblRoleInfo = new Label();

    private final Label lblAvatar = new Label("US");
    private final Label lblProfilNama = new Label("Pengguna");
    private final Label lblProfilRole = new Label("Role");

    private final Button btnBeranda = new Button("⌂  Beranda");
    private final Button btnDataAlat = new Button("▣  Data Alat");
    private final Button btnLaporanKerusakan = new Button("⚠  Laporan Kerusakan");
    private final Button btnPenggunaanLab = new Button("◷  Penggunaan & Jadwal Lab");
    private final Button btnRuanganLab = new Button("◫  Ruangan Lab");
    private final Button btnManajemenUser = new Button("♟  Manajemen User");
    private final Button btnLogout = new Button("Logout");

    /**
     * Membangun tata letak Dashboard modern dengan sidebar terstruktur dan panel sambutan di tengah.
     */
    public DashboardView() {
        VBox sidebarContainer = buatSidebar();
        VBox kontenUtama = buatKontenUtama();

        root = new BorderPane();
        root.setStyle("-fx-background-color: #F4F6F9;");
        root.setLeft(sidebarContainer);
        root.setCenter(kontenUtama);

        pasangSinkronisasiProfil();
    }

    private VBox buatSidebar() {
        // Brand Header
        Label lblLogoBox = new Label("SL");
        lblLogoBox.setMinSize(34, 34);
        lblLogoBox.setPrefSize(34, 34);
        lblLogoBox.setAlignment(Pos.CENTER);
        lblLogoBox.setStyle("-fx-background-color: #C5CAE9; -fx-text-fill: #1A237E; "
                + "-fx-font-weight: bold; -fx-font-size: 13px; -fx-background-radius: 8;");

        Label lblBrand = new Label("SISTEM LAB");
        lblBrand.setStyle("-fx-text-fill: #FFFFFF; -fx-font-size: 16px; -fx-font-weight: bold;");

        HBox brandBox = new HBox(10, lblLogoBox, lblBrand);
        brandBox.setAlignment(Pos.CENTER_LEFT);
        brandBox.setPadding(new Insets(0, 0, 12, 0));

        // Bagian Utama
        Label lblUtama = buatLabelGrup("Utama");
        btnBeranda.setMaxWidth(Double.MAX_VALUE);
        btnBeranda.setPrefHeight(TINGGI_TOMBOL_MENU);
        btnBeranda.setStyle(STYLE_MENU_AKTIF);

        // Bagian Kelola
        Label lblKelola = buatLabelGrup("Kelola");
        lblKelola.setPadding(new Insets(10, 0, 2, 4));

        Button[] menuButtons = {
                btnDataAlat, btnLaporanKerusakan, btnPenggunaanLab, btnRuanganLab, btnManajemenUser
        };
        for (Button btn : menuButtons) {
            btn.setMaxWidth(Double.MAX_VALUE);
            btn.setPrefHeight(TINGGI_TOMBOL_MENU);
            btn.setStyle(STYLE_MENU_IDLE);
            btn.setOnMouseEntered(e -> btn.setStyle(STYLE_MENU_HOVER));
            btn.setOnMouseExited(e -> btn.setStyle(STYLE_MENU_IDLE));
        }

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        // Profil User Card di bawah sidebar + Tombol Logout
        VBox profilBox = buatPanelProfil();

        VBox sidebarCard = new VBox(8,
                brandBox,
                lblUtama,
                btnBeranda,
                lblKelola,
                btnDataAlat,
                btnLaporanKerusakan,
                btnPenggunaanLab,
                btnRuanganLab,
                btnManajemenUser,
                spacer,
                profilBox
        );
        sidebarCard.setPrefWidth(LEBAR_SIDEBAR);
        sidebarCard.setPadding(new Insets(20));
        sidebarCard.setStyle("-fx-background-color: linear-gradient(to bottom, #1A237E, #283593); "
                + "-fx-background-radius: 16;");
        sidebarCard.setEffect(new DropShadow(14, 0, 4, Color.rgb(0, 0, 0, 0.16)));

        VBox wrapper = new VBox(sidebarCard);
        wrapper.setPadding(new Insets(14, 0, 14, 14));
        VBox.setVgrow(sidebarCard, Priority.ALWAYS);
        return wrapper;
    }

    private Label buatLabelGrup(String teks) {
        Label lbl = new Label(teks);
        lbl.setStyle("-fx-text-fill: #9FA8DA; -fx-font-size: 11px; -fx-font-weight: bold;");
        lbl.setPadding(new Insets(4, 0, 2, 4));
        return lbl;
    }

    private VBox buatPanelProfil() {
        lblAvatar.setMinSize(38, 38);
        lblAvatar.setPrefSize(38, 38);
        lblAvatar.setAlignment(Pos.CENTER);
        lblAvatar.setStyle("-fx-background-color: #E8EAF6; -fx-text-fill: #1A237E; "
                + "-fx-font-weight: bold; -fx-font-size: 13px; -fx-background-radius: 50;");

        lblProfilNama.setStyle("-fx-text-fill: #FFFFFF; -fx-font-size: 13px; -fx-font-weight: bold;");
        lblProfilRole.setStyle("-fx-text-fill: #C5CAE9; -fx-font-size: 11px;");

        VBox infoUser = new VBox(2, lblProfilNama, lblProfilRole);
        infoUser.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(infoUser, Priority.ALWAYS);

        HBox userRow = new HBox(10, lblAvatar, infoUser);
        userRow.setAlignment(Pos.CENTER_LEFT);

        btnLogout.setMaxWidth(Double.MAX_VALUE);
        btnLogout.setPrefHeight(34);
        btnLogout.setStyle("-fx-background-color: #E53935; -fx-text-fill: white; "
                + "-fx-font-size: 12px; -fx-font-weight: bold; -fx-background-radius: 8;");

        VBox profilCard = new VBox(10, userRow, btnLogout);
        profilCard.setPadding(new Insets(12));
        profilCard.setStyle("-fx-background-color: rgba(255, 255, 255, 0.08); -fx-background-radius: 12;");
        return profilCard;
    }

    private VBox buatKontenUtama() {
        Label lblBadge = new Label("DASHBOARD UTAMA");
        lblBadge.setStyle("-fx-background-color: #E8EAF6; -fx-text-fill: #1A237E; "
                + "-fx-font-size: 11px; -fx-font-weight: bold; -fx-padding: 5 12 5 12; -fx-background-radius: 20;");

        Label lblJudul = new Label("Sistem Manajemen Laboratorium Komputer");
        lblJudul.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #1A237E;");
        lblJudul.setWrapText(true);

        lblWelcome.setStyle("-fx-font-size: 15px; -fx-font-weight: bold; -fx-text-fill: #283593;");
        lblWelcome.setWrapText(true);

        lblRoleInfo.setStyle("-fx-font-size: 13px; -fx-text-fill: #555555;");
        lblRoleInfo.setWrapText(true);

        Label lblPetunjuk = new Label("Pilih salah satu menu di panel sebelah kiri untuk mulai mengelola data laboratorium sesuai hak akses Anda.");
        lblPetunjuk.setStyle("-fx-font-size: 12px; -fx-text-fill: #777777;");
        lblPetunjuk.setWrapText(true);

        VBox card = new VBox(14, lblBadge, lblJudul, lblWelcome, lblRoleInfo, lblPetunjuk);
        card.setAlignment(Pos.CENTER_LEFT);
        card.setPadding(new Insets(36));
        card.setMaxWidth(640);
        card.setStyle("-fx-background-color: #FFFFFF; -fx-border-color: #E0E0E0; "
                + "-fx-border-radius: 14; -fx-background-radius: 14;");
        card.setEffect(new DropShadow(14, 0, 4, Color.rgb(0, 0, 0, 0.06)));

        VBox konten = new VBox(card);
        konten.setAlignment(Pos.CENTER);
        konten.setPadding(new Insets(30));
        return konten;
    }

    private void pasangSinkronisasiProfil() {
        lblWelcome.textProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal == null) {
                return;
            }
            String bersih = newVal.replace("Selamat datang,", "").trim();
            int idxKurung = bersih.lastIndexOf('(');
            if (idxKurung > 0 && bersih.endsWith(")")) {
                String nama = bersih.substring(0, idxKurung).trim();
                String role = bersih.substring(idxKurung + 1, bersih.length() - 1).trim();
                lblProfilNama.setText(nama);
                lblProfilRole.setText(role);
                lblAvatar.setText(ambilInisial(nama));
            } else if (!bersih.isEmpty()) {
                lblProfilNama.setText(bersih);
                lblAvatar.setText(ambilInisial(bersih));
            }
        });
    }

    private String ambilInisial(String nama) {
        if (nama == null || nama.trim().isEmpty()) {
            return "US";
        }
        String bersih = nama.trim().toUpperCase();
        if (bersih.length() >= 2) {
            return bersih.substring(0, 2);
        }
        return bersih;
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
