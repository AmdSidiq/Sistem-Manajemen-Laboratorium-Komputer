package com.pbo.sistemmanajemenlab.model;

/**
 * Kelas entitas yang merepresentasikan satu akun pengguna pada Sistem Manajemen Laboratorium Komputer.
 * Menerapkan prinsip Encapsulation dengan seluruh atribut bersifat private.
 */
public class User {

    private String idUser;
    private String username;
    private String password;
    private String role;

    /**
     * Membuat instance {@link User} baru.
     *
     * @param idUser   ID unik pengguna (misalnya "USR-001")
     * @param username nama pengguna untuk login
     * @param password kata sandi pengguna
     * @param role     peran pengguna yang menentukan hak akses ("Admin", "Petugas", "Kepala Lab", atau "Mahasiswa")
     */
    public User(String idUser, String username, String password, String role) {
        this.idUser = idUser;
        this.username = username;
        this.password = password;
        this.role = role;
    }

    /**
     * Mengembalikan ID pengguna.
     *
     * @return ID pengguna
     */
    public String getIdUser() {
        return idUser;
    }

    /**
     * Mengubah ID pengguna.
     *
     * @param idUser ID pengguna baru
     */
    public void setIdUser(String idUser) {
        this.idUser = idUser;
    }

    /**
     * Mengembalikan username pengguna.
     *
     * @return username pengguna
     */
    public String getUsername() {
        return username;
    }

    /**
     * Mengubah username pengguna.
     *
     * @param username username baru
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * Mengembalikan password pengguna.
     *
     * @return password pengguna
     */
    public String getPassword() {
        return password;
    }

    /**
     * Mengubah password pengguna.
     *
     * @param password password baru
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * Mengembalikan role (peran) pengguna.
     *
     * @return role pengguna
     */
    public String getRole() {
        return role;
    }

    /**
     * Mengubah role (peran) pengguna.
     *
     * @param role role baru
     */
    public void setRole(String role) {
        this.role = role;
    }
}
