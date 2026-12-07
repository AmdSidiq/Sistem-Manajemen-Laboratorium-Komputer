package com.pbo.sistemmanajemenlab.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 * Lapisan Model pada arsitektur MVC untuk fitur Manajemen Pengguna (User Management).
 * Mengelola daftar akun pengguna, validasi duplikasi username, dan operasi CRUD tanpa ketergantungan pada UI.
 */
public class UserModel {

    public static final String ROLE_ADMIN = "Admin";
    public static final String ROLE_PETUGAS = "Petugas";
    public static final String ROLE_KEPALA_LAB = "Kepala Lab";
    public static final String ROLE_MAHASISWA = "Mahasiswa";

    private static final String PREFIX_USER = "USR-";
    private static final String FORMAT_ID = "%s%03d";

    private final ObservableList<User> daftarUser;

    /**
     * Membuat instance {@link UserModel} dengan daftar pengguna kosong.
     */
    public UserModel() {
        this.daftarUser = FXCollections.observableArrayList();
    }

    /**
     * Mengisi data awal contoh akun pengguna untuk masing-masing role.
     */
    public void isiDataAwal() {
        daftarUser.clear();
        daftarUser.add(new User("USR-001", "admin", "admin123", ROLE_ADMIN));
        daftarUser.add(new User("USR-002", "petugas", "petugas123", ROLE_PETUGAS));
        daftarUser.add(new User("USR-003", "kepala", "kepala123", ROLE_KEPALA_LAB));
        daftarUser.add(new User("USR-004", "mahasiswa", "mhs123", ROLE_MAHASISWA));
    }

    /**
     * Mengembalikan daftar seluruh pengguna.
     *
     * @return daftar {@link User} dalam bentuk {@link ObservableList}
     */
    public ObservableList<User> getDaftarUser() {
        return daftarUser;
    }

    /**
     * Menghasilkan ID pengguna baru secara otomatis dengan prefix {@code USR-}.
     *
     * @return ID unik pengguna (misalnya "USR-005")
     */
    public String generateIdUser() {
        int maxNum = 0;
        for (User user : daftarUser) {
            String existingId = user.getIdUser();
            if (existingId != null && existingId.toUpperCase().startsWith(PREFIX_USER)) {
                try {
                    int num = Integer.parseInt(existingId.substring(PREFIX_USER.length()));
                    if (num > maxNum) {
                        maxNum = num;
                    }
                } catch (NumberFormatException ignored) {
                    // Abaikan ID yang tidak mengikuti pola angka
                }
            }
        }
        return String.format(FORMAT_ID, PREFIX_USER, maxNum + 1);
    }

    /**
     * Menambahkan akun pengguna baru ke dalam daftar.
     *
     * @param username nama pengguna baru (tidak boleh kosong atau duplikat)
     * @param password kata sandi pengguna baru (tidak boleh kosong)
     * @param role     peran pengguna (tidak boleh kosong)
     * @return objek {@link User} yang baru ditambahkan
     * @throws IllegalArgumentException jika ada kolom kosong atau username sudah terdaftar
     */
    public User tambahUser(String username, String password, String role) {
        validasiInput(username, password, role, null);

        String id = generateIdUser();
        User baru = new User(id, username.trim(), password.trim(), role.trim());
        daftarUser.add(baru);
        return baru;
    }

    /**
     * Memperbarui data akun pengguna yang sudah ada.
     *
     * @param target   objek {@link User} yang akan diubah
     * @param username username baru
     * @param password password baru
     * @param role     role baru
     * @throws IllegalArgumentException jika target null, ada kolom kosong, atau username bentrok dengan akun lain
     */
    public void editUser(User target, String username, String password, String role) {
        if (target == null) {
            throw new IllegalArgumentException("Data pengguna yang dipilih tidak boleh kosong.");
        }
        validasiInput(username, password, role, target);

        target.setUsername(username.trim());
        target.setPassword(password.trim());
        target.setRole(role.trim());
    }

    /**
     * Menghapus akun pengguna dari daftar.
     *
     * @param target objek {@link User} yang akan dihapus
     * @return true jika berhasil dihapus, false jika null atau tidak ditemukan
     */
    public boolean hapusUser(User target) {
        if (target == null) {
            return false;
        }
        return daftarUser.remove(target);
    }

    /**
     * Memeriksa apakah sebuah data pengguna cocok dengan kata kunci pencarian.
     *
     * @param user    objek {@link User} yang diperiksa
     * @param keyword kata kunci pencarian
     * @return true jika cocok atau kata kunci kosong, false jika tidak cocok
     */
    public boolean cocokDenganKataKunci(User user, String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return true;
        }
        String k = keyword.trim().toLowerCase();
        return user.getIdUser().toLowerCase().contains(k)
                || user.getUsername().toLowerCase().contains(k)
                || user.getRole().toLowerCase().contains(k);
    }

    private void validasiInput(String username, String password, String role, User dikecualikan) {
        if (isKosong(username) || isKosong(password) || isKosong(role)) {
            throw new IllegalArgumentException("Seluruh kolom (Username, Password, Role) wajib diisi!");
        }
        String targetUsername = username.trim();
        for (User existing : daftarUser) {
            if (existing != dikecualikan && existing.getUsername().equalsIgnoreCase(targetUsername)) {
                throw new IllegalArgumentException("Username '" + targetUsername + "' sudah digunakan oleh pengguna lain!");
            }
        }
    }

    private boolean isKosong(String nilai) {
        return nilai == null || nilai.trim().isEmpty();
    }
}
