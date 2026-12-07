package com.pbo.sistemmanajemenlab.model;

/**
 * Subclass dari {@link Alat} yang merepresentasikan unit Komputer / PC Lab.
 * Menerapkan konsep Inheritance dengan menambahkan spesifikasi processor, RAM, dan storage.
 */
public class Komputer extends Alat {

    // Atribut spesifik komputer lab (PRIVATE)
    private String processor;
    private int ramGb;
    private String storage;

    // ==================== CONSTRUCTOR ====================

    /**
     * Membuat instance {@link Komputer} baru.
     *
     * @param idAlat    ID unik komputer
     * @param namaAlat  nama atau label komputer
     * @param kondisi   kondisi fisik komputer
     * @param processor jenis/seri processor
     * @param ramGb     kapasitas RAM dalam satuan GB
     * @param storage   kapasitas dan jenis penyimpanan
     */
    public Komputer(String idAlat, String namaAlat, String kondisi,
                    String processor, int ramGb, String storage) {
        // Memanggil constructor Superclass (Alat) menggunakan keyword super()
        super(idAlat, namaAlat, kondisi);
        this.processor = processor;
        this.ramGb = ramGb;
        this.storage = storage;
    }

    // ==================== GETTER & SETTER ====================

    /**
     * Mengembalikan jenis processor komputer.
     *
     * @return jenis processor
     */
    public String getProcessor() {
        return processor;
    }

    /**
     * Mengubah jenis processor komputer.
     *
     * @param processor jenis processor baru
     */
    public void setProcessor(String processor) {
        this.processor = processor;
    }

    /**
     * Mengembalikan kapasitas RAM dalam satuan GB.
     *
     * @return kapasitas RAM (GB)
     */
    public int getRamGb() {
        return ramGb;
    }

    /**
     * Mengubah kapasitas RAM dalam satuan GB.
     *
     * @param ramGb kapasitas RAM baru (GB)
     */
    public void setRamGb(int ramGb) {
        this.ramGb = ramGb;
    }

    /**
     * Mengembalikan informasi penyimpanan komputer.
     *
     * @return kapasitas/tipe storage
     */
    public String getStorage() {
        return storage;
    }

    /**
     * Mengubah informasi penyimpanan komputer.
     *
     * @param storage kapasitas/tipe storage baru
     */
    public void setStorage(String storage) {
        this.storage = storage;
    }

    // ==================== OVERRIDE METHOD ====================

    /**
     * Mengembalikan ringkasan informasi lengkap komputer termasuk spesifikasi teknisnya.
     *
     * @return ringkasan informasi komputer
     */
    @Override
    public String getInfo() {
        return super.getInfo() + " | Processor: " + processor + " | RAM: " + ramGb + " GB | Storage: " + storage;
    }

    /**
     * Menampilkan informasi lengkap komputer beserta spesifikasi teknis ke output terminal.
     */
    @Override
    public void tampilkanInfo() {
        System.out.println("  [Kategori: Komputer / PC Lab]");
        super.tampilkanInfo(); // Memanggil method milik Superclass
        System.out.println("  Processor  : " + processor);
        System.out.println("  RAM        : " + ramGb + " GB");
        System.out.println("  Penyimpanan: " + storage);
    }
}
