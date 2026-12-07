package com.pbo.sistemmanajemenlab.dao;

import com.pbo.sistemmanajemenlab.model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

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
                    return mapRow(rs);
                }
            }
        }
        return null;
    }

    /**
     * Mengambil seluruh data pengguna dari tabel {@code users}.
     *
     * @return daftar seluruh {@link User} yang tersimpan di database
     * @throws SQLException jika terjadi kesalahan koneksi atau query
     */
    public List<User> getAll() throws SQLException {
        List<User> list = new ArrayList<>();
        String sql = "SELECT id_user, username, password, role FROM users ORDER BY id_user ASC";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }
        return list;
    }

    /**
     * Menyimpan akun pengguna baru ke tabel {@code users}.
     *
     * @param user objek {@link User} yang akan disimpan
     * @throws SQLException jika gagal menyisipkan data ke database
     */
    public void insert(User user) throws SQLException {
        String sql = "INSERT INTO users (id_user, username, password, role) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, user.getIdUser());
            stmt.setString(2, user.getUsername());
            stmt.setString(3, user.getPassword());
            stmt.setString(4, user.getRole());
            stmt.executeUpdate();
        }
    }

    /**
     * Memperbarui data akun pengguna pada tabel {@code users}.
     *
     * @param user objek {@link User} dengan data terbaru
     * @throws SQLException jika gagal memperbarui data di database
     */
    public void update(User user) throws SQLException {
        String sql = "UPDATE users SET username = ?, password = ?, role = ? WHERE id_user = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, user.getUsername());
            stmt.setString(2, user.getPassword());
            stmt.setString(3, user.getRole());
            stmt.setString(4, user.getIdUser());
            stmt.executeUpdate();
        }
    }

    /**
     * Menghapus akun pengguna dari tabel {@code users} berdasarkan ID.
     *
     * @param idUser ID pengguna yang akan dihapus
     * @throws SQLException jika gagal menghapus data di database
     */
    public void delete(String idUser) throws SQLException {
        String sql = "DELETE FROM users WHERE id_user = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, idUser);
            stmt.executeUpdate();
        }
    }

    private User mapRow(ResultSet rs) throws SQLException {
        return new User(
                rs.getString("id_user"),
                rs.getString("username"),
                rs.getString("password"),
                rs.getString("role")
        );
    }
}
