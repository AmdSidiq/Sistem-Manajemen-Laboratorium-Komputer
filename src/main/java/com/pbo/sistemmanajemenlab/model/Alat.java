package com.pbo.sistemmanajemenlab.model;

/**
 * Superclass yang merepresentasikan perangkat atau alat inventaris Laboratorium Komputer.
 * Menerapkan konsep Encapsulation dengan seluruh atribut bersifat private.
 */
public class Alat {

    // Atribut dideklarasikan dengan access modifier PRIVATE
    private String idAlat;
    private String namaAlat;
    private String kondisi; // "Baik", "Rusak Ringan", "Rusak Berat"
    private boolean tersedia;

    // ==================== CONSTRUCTOR ====================

    /**
     * Membuat instance {@link Alat} baru dengan status awal tersedia.
     *
     * @param idAlat   ID unik alat laboratorium
     * @param namaAlat nama alat laboratorium
     * @param kondisi  kondisi fisik alat ("Baik", "Rusak Ringan", atau "Rusak Berat")
     */
    public Alat(String idAlat, String namaAlat, String kondisi) {
        this.idAlat = idAlat;
        this.namaAlat = namaAlat;
        this.kondisi = kondisi;
        this.tersedia = true; // Default: alat tersedia di lab
    }

    // ==================== GETTER & SETTER ====================

    /**
     * Mengembalikan ID unik alat.
     *
     * @return ID alat
     */
    public String getIdAlat() {
        return idAlat;
    }

    /**
     * Mengubah ID unik alat.
     *
     * @param idAlat ID alat baru
     */
    public void setIdAlat(String idAlat) {
        this.idAlat = idAlat;
    }

    /**
     * Mengembalikan nama alat.
     *
     * @return nama alat
     */
    public String getNamaAlat() {
        return namaAlat;
    }

    /**
     * Mengubah nama alat.
     *
     * @param namaAlat nama alat baru
     */
    public void setNamaAlat(String namaAlat) {
        this.namaAlat = namaAlat;
    }

    /**
     * Mengembalikan kondisi fisik alat.
     *
     * @return kondisi alat
     */
    public String getKondisi() {
        return kondisi;
    }

    /**
     * Mengubah kondisi fisik alat.
     *
     * @param kondisi kondisi alat baru
     */
    public void setKondisi(String kondisi) {
        this.kondisi = kondisi;
    }

    /**
     * Memeriksa status ketersediaan alat di laboratorium.
     *
     * @return true jika alat tersedia, false jika sedang dipinjam
     */
    public boolean isTersedia() {
        return tersedia;
    }

    /**
     * Mengubah status ketersediaan alat di laboratorium.
     *
     * @param tersedia true untuk tersedia, false untuk sedang dipinjam
     */
    public void setTersedia(boolean tersedia) {
        this.tersedia = tersedia;
    }

    // ==================== METHOD ====================

    /**
     * Mengembalikan ringkasan informasi alat dalam bentuk string.
     *
     * @return ringkasan informasi alat
     */
    public String getInfo() {
        return "Alat: " + namaAlat + " [ID: " + idAlat + "] | Kondisi: " + kondisi + " | Status: " + (tersedia ? "Tersedia" : "Dipinjam");
    }

    /**
     * Menampilkan informasi lengkap alat laboratorium ke output terminal.
     */
    public void tampilkanInfo() {
        System.out.println("  ID Alat    : " + idAlat);
        System.out.println("  Nama Alat  : " + namaAlat);
        System.out.println("  Kondisi    : " + kondisi);
        System.out.println("  Status     : " + (tersedia ? "Tersedia di Lab" : "Sedang Dipinjam"));
    }
}
