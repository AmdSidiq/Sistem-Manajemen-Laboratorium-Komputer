package com.pbo.sistemmanajemenlab.model;

/**
 * Subclass dari {@link Alat} yang merepresentasikan unit Proyektor Lab.
 * Menerapkan konsep Inheritance dengan menambahkan spesifikasi resolusi dan kecerahan (Lumens).
 */
public class Proyektor extends Alat {

    // Atribut spesifik proyektor lab (PRIVATE)
    private String resolusi;
    private int kecerahanLumens;

    // ==================== CONSTRUCTOR ====================

    /**
     * Membuat instance {@link Proyektor} baru.
     *
     * @param idAlat          ID unik proyektor
     * @param namaAlat        nama atau tipe proyektor
     * @param kondisi         kondisi fisik proyektor
     * @param resolusi        resolusi proyektor (misal "1920x1080 (Full HD)")
     * @param kecerahanLumens tingkat kecerahan dalam satuan Lumens
     */
    public Proyektor(String idAlat, String namaAlat, String kondisi,
                     String resolusi, int kecerahanLumens) {
        // Memanggil constructor Superclass (Alat) menggunakan keyword super()
        super(idAlat, namaAlat, kondisi);
        this.resolusi = resolusi;
        this.kecerahanLumens = kecerahanLumens;
    }

    // ==================== GETTER & SETTER ====================

    /**
     * Mengembalikan resolusi proyektor.
     *
     * @return resolusi proyektor
     */
    public String getResolusi() {
        return resolusi;
    }

    /**
     * Mengubah resolusi proyektor.
     *
     * @param resolusi resolusi proyektor baru
     */
    public void setResolusi(String resolusi) {
        this.resolusi = resolusi;
    }

    /**
     * Mengembalikan tingkat kecerahan proyektor dalam Lumens.
     *
     * @return kecerahan proyektor (Lumens)
     */
    public int getKecerahanLumens() {
        return kecerahanLumens;
    }

    /**
     * Mengubah tingkat kecerahan proyektor dalam Lumens.
     *
     * @param kecerahanLumens kecerahan baru (Lumens)
     */
    public void setKecerahanLumens(int kecerahanLumens) {
        this.kecerahanLumens = kecerahanLumens;
    }

    /**
     * Mengembalikan ringkasan informasi lengkap proyektor termasuk resolusi dan kecerahannya.
     *
     * @return ringkasan informasi proyektor
     */
    @Override
    public String getInfo() {
        return super.getInfo() + " | Resolusi: " + resolusi + " | Kecerahan: " + kecerahanLumens + " Lumens";
    }

    /**
     * Menampilkan informasi lengkap proyektor beserta spesifikasi teknis ke output terminal.
     */
    @Override
    public void tampilkanInfo() {
        System.out.println("  [Kategori: Proyektor Lab]");
        super.tampilkanInfo(); // Memanggil method milik Superclass
        System.out.println("  Resolusi   : " + resolusi);
        System.out.println("  Kecerahan  : " + kecerahanLumens + " Lumens");
    }
}
