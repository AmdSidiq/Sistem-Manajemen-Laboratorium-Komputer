package com.pbo.sistemmanajemenlab.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Kelas utilitas untuk mengelola koneksi database MySQL (Laragon / phpMyAdmin).
 */
public class DatabaseConnection {

    private static final String HOST = "localhost";
    private static final String PORT = "3306";
    private static final String DB_NAME = "sistem_lab_komputer";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    private static final String URL_SERVER = "jdbc:mysql://" + HOST + ":" + PORT + "/?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Jakarta";
    private static final String URL_DATABASE = "jdbc:mysql://" + HOST + ":" + PORT + "/" + DB_NAME + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Jakarta";

    private DatabaseConnection() {
        // Mencegah instansiasi kelas utilitas
    }

    /**
     * Membuka koneksi ke database MySQL {@code sistem_lab_komputer} pada Laragon.
     *
     * @return objek {@link Connection} yang aktif
     * @throws SQLException jika gagal terhubung ke server MySQL
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL_DATABASE, USER, PASSWORD);
    }

    /**
     * Memastikan database {@code sistem_lab_komputer}, tabel {@code users}, serta akun awal
     * sudah tersedia saat aplikasi dijalankan.
     *
     * @throws SQLException jika server MySQL Laragon tidak aktif atau query gagal dijalankan
     */
    public static void inisialisasiDatabase() throws SQLException {
        try (Connection serverConn = DriverManager.getConnection(URL_SERVER, USER, PASSWORD);
             Statement stmt = serverConn.createStatement()) {
            stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS " + DB_NAME);
        }

        String sqlCreateUsers = "CREATE TABLE IF NOT EXISTS users ("
                + "id_user VARCHAR(20) PRIMARY KEY, "
                + "username VARCHAR(50) NOT NULL UNIQUE, "
                + "password VARCHAR(100) NOT NULL, "
                + "role VARCHAR(30) NOT NULL"
                + ")";

        String sqlSeedUsers = "INSERT IGNORE INTO users (id_user, username, password, role) VALUES "
                + "('USR-001', 'admin', 'admin123', 'Admin'), "
                + "('USR-002', 'petugas', 'petugas123', 'Petugas'), "
                + "('USR-003', 'kepala', 'kepala123', 'Kepala Lab'), "
                + "('USR-004', 'mahasiswa', 'mhs123', 'Mahasiswa')";

        try (Connection dbConn = getConnection();
             Statement stmt = dbConn.createStatement()) {
            stmt.executeUpdate(sqlCreateUsers);
            stmt.executeUpdate(sqlSeedUsers);
        }
    }
}
