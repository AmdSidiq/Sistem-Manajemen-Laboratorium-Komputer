package com.pbo.sistemmanajemenlab.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;

/**
 * Lapisan View pada arsitektur MVC untuk halaman Login Sistem Manajemen Laboratorium Komputer.
 * Menampilkan card mengambang di atas latar putih yang terbagi menjadi dua panel:
 * panel kiri untuk penjelasan sistem dan panel kanan untuk form login.
 */
public class LoginView {

    private static final double LEBAR_CARD = 820.0;
    private static final double LEBAR_PANEL_KIRI = 370.0;
    private static final double LEBAR_PANEL_KANAN = 450.0;
    private static final double PADDING_PANEL = 36.0;

    private final StackPane root;
    private final TextField txtUsername = new TextField();
    private final PasswordField txtPassword = new PasswordField();
    private final Button btnLogin = new Button("Login");
    private final Label lblError = new Label();

    /**
     * Membangun tampilan halaman Login dengan card dua kolom di atas background putih.
     */
    public LoginView() {
        VBox panelKiri = buatPanelKiri();
        VBox panelKanan = buatPanelKanan();

        HBox card = new HBox(panelKiri, panelKanan);
        card.setPrefWidth(LEBAR_CARD);
        card.setMaxWidth(LEBAR_CARD);
        card.setMaxHeight(Region.USE_PREF_SIZE);
        card.setStyle("-fx-background-color: #FFFFFF; -fx-border-color: #E0E0E0; -fx-border-radius: 12; -fx-background-radius: 12;");
        card.setEffect(new DropShadow(18, 0, 6, Color.rgb(0, 0, 0, 0.12)));

        root = new StackPane(card);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background-color: #FFFFFF;");
    }

    private VBox buatPanelKiri() {
        Label lblBadge = new Label("LABORATORIUM KOMPUTER");
        lblBadge.setStyle("-fx-background-color: rgba(255,255,255,0.18); -fx-text-fill: #E3F2FD; "
                + "-fx-font-size: 11px; -fx-font-weight: bold; -fx-padding: 5 10 5 10; -fx-background-radius: 20;");

        Label lblJudulSistem = new Label("Sistem Manajemen\nLaboratorium Komputer");
        lblJudulSistem.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #FFFFFF;");
        lblJudulSistem.setWrapText(true);

        Label lblDeskripsi = new Label(
                "Aplikasi terpadu untuk mengelola operasional dan administrasi laboratorium komputer secara terstruktur dan efisien.");
        lblDeskripsi.setStyle("-fx-font-size: 13px; -fx-text-fill: #E8EAF6;");
        lblDeskripsi.setWrapText(true);

        VBox daftarFitur = new VBox(8,
                buatItemFitur("• Pengelolaan inventaris alat & spesifikasi perangkat"),
                buatItemFitur("• Pencatatan dan pemantauan laporan kerusakan"),
                buatItemFitur("• Penjadwalan penggunaan lab anti-bentrok"),
                buatItemFitur("• Manajemen ruangan dan hak akses berbasis role")
        );

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        Label lblFooter = new Label("Jurusan Ilmu Komputer • Universitas Lampung");
        lblFooter.setStyle("-fx-font-size: 11px; -fx-text-fill: #C5CAE9;");

        VBox panelKiri = new VBox(14, lblBadge, lblJudulSistem, lblDeskripsi, new Separator(), daftarFitur, spacer, lblFooter);
        panelKiri.setPrefWidth(LEBAR_PANEL_KIRI);
        panelKiri.setMinWidth(LEBAR_PANEL_KIRI);
        panelKiri.setPadding(new Insets(PADDING_PANEL));
        panelKiri.setStyle("-fx-background-color: linear-gradient(to bottom right, #1A237E, #283593); "
                + "-fx-background-radius: 12 0 0 12;");
        return panelKiri;
    }

    private Label buatItemFitur(String teks) {
        Label lbl = new Label(teks);
        lbl.setStyle("-fx-font-size: 12px; -fx-text-fill: #E8EAF6;");
        lbl.setWrapText(true);
        return lbl;
    }

    private VBox buatPanelKanan() {
        Label lblMasuk = new Label("Selamat Datang");
        lblMasuk.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #1A237E;");

        Label lblSub = new Label("Silakan masukkan username dan password Anda untuk melanjutkan.");
        lblSub.setStyle("-fx-font-size: 12px; -fx-text-fill: #666666;");
        lblSub.setWrapText(true);

        Label lblUsername = new Label("Username");
        lblUsername.setStyle("-fx-font-weight: bold; -fx-text-fill: #333333;");
        txtUsername.setPromptText("Masukkan username");
        txtUsername.setPrefHeight(38);

        Label lblPassword = new Label("Password");
        lblPassword.setStyle("-fx-font-weight: bold; -fx-text-fill: #333333;");
        txtPassword.setPromptText("Masukkan password");
        txtPassword.setPrefHeight(38);

        btnLogin.setMaxWidth(Double.MAX_VALUE);
        btnLogin.setPrefHeight(40);
        btnLogin.setStyle("-fx-background-color: #1E88E5; -fx-text-fill: white; -fx-font-size: 14px; "
                + "-fx-font-weight: bold; -fx-background-radius: 6;");

        lblError.setStyle("-fx-text-fill: #D32F2F; -fx-font-size: 12px;");
        lblError.setWrapText(true);
        lblError.setVisible(false);
        lblError.setManaged(false);

        Label lblInfoDb = new Label("Database: MySQL Laragon (sistem_lab_komputer)");
        lblInfoDb.setStyle("-fx-font-size: 11px; -fx-text-fill: #888888;");

        VBox panelKanan = new VBox(12,
                lblMasuk,
                lblSub,
                new Separator(),
                lblUsername,
                txtUsername,
                lblPassword,
                txtPassword,
                lblError,
                btnLogin,
                lblInfoDb
        );
        panelKanan.setAlignment(Pos.CENTER_LEFT);
        panelKanan.setPrefWidth(LEBAR_PANEL_KANAN);
        panelKanan.setPadding(new Insets(PADDING_PANEL));
        panelKanan.setStyle("-fx-background-color: #FFFFFF; -fx-background-radius: 0 12 12 0;");
        HBox.setHgrow(panelKanan, Priority.ALWAYS);
        return panelKanan;
    }

    /**
     * Menampilkan pesan kesalahan pada halaman Login.
     *
     * @param pesan isi pesan kesalahan
     */
    public void tampilkanPesanError(String pesan) {
        lblError.setText(pesan);
        lblError.setVisible(true);
        lblError.setManaged(true);
    }

    /**
     * Menyembunyikan label pesan kesalahan pada halaman Login.
     */
    public void sembunyikanPesanError() {
        lblError.setText("");
        lblError.setVisible(false);
        lblError.setManaged(false);
    }

    /**
     * Mengosongkan kolom input dan menyembunyikan pesan kesalahan.
     */
    public void resetForm() {
        txtUsername.clear();
        txtPassword.clear();
        sembunyikanPesanError();
        txtUsername.requestFocus();
    }

    public StackPane getRoot() {
        return root;
    }

    public TextField getTxtUsername() {
        return txtUsername;
    }

    public PasswordField getTxtPassword() {
        return txtPassword;
    }

    public Button getBtnLogin() {
        return btnLogin;
    }
}
