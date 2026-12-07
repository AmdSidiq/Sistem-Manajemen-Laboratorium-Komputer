package com.pbo.sistemmanajemenlab.session;

import com.pbo.sistemmanajemenlab.model.User;

/**
 * Kelas pengelola sesi pengguna (Session) yang sedang aktif setelah berhasil login.
 */
public class Session {

    private static String idUser;
    private static String username;
    private static String role;

    private Session() {
        // Mencegah instansiasi kelas utilitas sesi
    }

    /**
     * Menyimpan data pengguna yang berhasil login ke dalam sesi aktif.
     *
     * @param user objek {@link User} yang terautentikasi
     */
    public static void setUser(User user) {
        if (user != null) {
            idUser = user.getIdUser();
            username = user.getUsername();
            role = user.getRole();
        }
    }

    /**
     * Menghapus seluruh informasi sesi pengguna saat logout.
     */
    public static void clear() {
        idUser = null;
        username = null;
        role = null;
    }

    /**
     * Memeriksa apakah terdapat pengguna yang sedang login.
     *
     * @return true jika sesi aktif tersedia, false jika belum login
     */
    public static boolean isLoggedIn() {
        return username != null && role != null;
    }

    public static String getIdUser() {
        return idUser;
    }

    public static String getUsername() {
        return username;
    }

    public static String getRole() {
        return role;
    }
}
