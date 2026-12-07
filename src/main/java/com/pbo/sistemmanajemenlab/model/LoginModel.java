package com.pbo.sistemmanajemenlab.model;

import com.pbo.sistemmanajemenlab.dao.DatabaseConnection;
import com.pbo.sistemmanajemenlab.dao.UserDAO;

import java.sql.SQLException;

/**
 * Lapisan Model pada arsitektur MVC untuk proses autentikasi Login melalui database MySQL Laragon.
 */
public class LoginModel {

    private final UserDAO userDAO;

    /**
     * Membuat instance {@link LoginModel} dengan {@link UserDAO} bawaan.
     */
    public LoginModel() {
        this.userDAO = new UserDAO();
    }

    /**
     * Memverifikasi kredensial pengguna ke database MySQL Laragon.
     *
     * @param username nama pengguna yang dimasukkan
     * @param password kata sandi yang dimasukkan
     * @return objek {@link User} jika valid, atau {@code null} jika username/password salah
     * @throws IllegalArgumentException jika username atau password kosong
     * @throws SQLException             jika koneksi ke MySQL Laragon gagal atau query bermasalah
     */
    public User autentikasi(String username, String password) throws SQLException {
        if (username == null || username.trim().isEmpty() || password == null || password.trim().isEmpty()) {
            throw new IllegalArgumentException("Username dan password wajib diisi!");
        }

        DatabaseConnection.inisialisasiDatabase();
        return userDAO.login(username.trim(), password.trim());
    }
}
