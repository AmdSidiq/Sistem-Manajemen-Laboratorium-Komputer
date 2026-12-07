package com.pbo.sistemmanajemenlab;

/**
 * Launcher class untuk menjalankan antarmuka GUI JavaFX Sistem Manajemen Laboratorium Komputer.
 * Digunakan untuk menghindari kendala module-path JavaFX saat dijalankan langsung dari IDE.
 */
public class Launcher {

    /**
     * Titik masuk utama untuk meluncurkan aplikasi GUI JavaFX.
     *
     * @param args argumen baris perintah
     */
    public static void main(String[] args) {
        Main.launchDataAlat(args);
    }
}
