package com.pbo.sistemmanajemenlab;

/**
 * Launcher class untuk menjalankan GUI JavaFX (DataAlatGui di dalam Main.java).
 * Menghindari error "JavaFX runtime components are missing" saat dijalankan dari IDE / Maven classpath.
 */
public class Launcher {
    public static void main(String[] args) {
        Main.launchDataAlat(args);
    }
}
