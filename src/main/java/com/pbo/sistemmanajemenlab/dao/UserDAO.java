package com.pbo.sistemmanajemenlab.dao;

import com.pbo.sistemmanajemenlab.model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Data Access Object (DAO) untuk mengakses tabel {@code users} pada database MySQL Laragon.
 */
public class UserDAO {

    /**
     * Memeriksa kecocokan username dan password pengguna di dalam database MySQL.
     *
     * @param username nama pengguna yang dimasukkan
     * @param password kata sandi yang dimasukkan
     * @return objek {@link User} jika kredensial cocok, atau {@code null} jika tidak cocok
     * @throws SQLException jika terjadi kesalahan koneksi atau query ke database
     */
    public User login(String username, String password) throws SQLException {
        String sql = "SELECT id_user, username, password, role FROM users WHERE username = ? AND password = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, username);
            stmt.setString(2, password);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new User(
                            rs.getString("id_user"),
                            rs.getString("username"),
                            rs.getString("password"),
                            rs.getString("role")
                    );
                }
            }
        }
        return null;
    }
}
