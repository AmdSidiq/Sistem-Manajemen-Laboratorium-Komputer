package com.pbo.sistemmanajemenlab.controller;

import com.pbo.sistemmanajemenlab.model.LoginModel;
import com.pbo.sistemmanajemenlab.model.User;
import com.pbo.sistemmanajemenlab.session.Session;
import com.pbo.sistemmanajemenlab.view.LoginView;

import java.sql.SQLException;

/**
 * Lapisan Controller pada arsitektur MVC untuk halaman Login.
 * Memproses input kredensial dari {@link LoginView} melalui {@link LoginModel},
 * menyimpan sesi ke {@link Session}, dan mengarahkan pengguna ke Dashboard.
 */
public class LoginController {

    private final LoginModel model;
    private final LoginView view;
    private final Runnable onLoginSuccess;

    /**
     * Membuat instance {@link LoginController} dan memasang event handler tombol Login serta tombol Enter.
     *
     * @param model          instance {@link LoginModel}
     * @param view           instance {@link LoginView}
     * @param onLoginSuccess aksi yang dijalankan saat autentikasi berhasil
     */
    public LoginController(LoginModel model, LoginView view, Runnable onLoginSuccess) {
        this.model = model;
        this.view = view;
        this.onLoginSuccess = onLoginSuccess;

        pasangEventHandlers();
    }

    private void pasangEventHandlers() {
        view.getBtnLogin().setOnAction(e -> prosesLogin());
        view.getTxtUsername().setOnAction(e -> view.getTxtPassword().requestFocus());
        view.getTxtPassword().setOnAction(e -> prosesLogin());
    }

    private void prosesLogin() {
        String username = view.getTxtUsername().getText();
        String password = view.getTxtPassword().getText();

        try {
            User user = model.autentikasi(username, password);
            if (user == null) {
                view.tampilkanPesanError("Username atau password salah! Silakan coba kembali.");
                return;
            }

            Session.setUser(user);
            view.resetForm();
            if (onLoginSuccess != null) {
                onLoginSuccess.run();
            }
        } catch (IllegalArgumentException ex) {
            view.tampilkanPesanError(ex.getMessage());
        } catch (SQLException ex) {
            view.tampilkanPesanError("Gagal terhubung ke MySQL Laragon! Pastikan MySQL di Laragon sudah Start. (" + ex.getMessage() + ")");
        }
    }
}
