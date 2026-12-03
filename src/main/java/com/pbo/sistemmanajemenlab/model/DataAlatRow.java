package com.pbo.sistemmanajemenlab.model;

/**
 * Kelas pembungkus (wrapper) untuk merepresentasikan satu baris data alat pada tabel inventaris.
 * Menggabungkan objek {@link Alat} dengan jumlah unit dan informasi petugas yang memperbarui data.
 */
public class DataAlatRow {

    private Alat alat;
    private int jumlah;
    private String updatedBy;

    /**
     * Membuat instance baris data alat baru.
     *
     * @param alat      objek {@link Alat} (Komputer atau Proyektor)
     * @param jumlah    jumlah unit alat yang tersedia
     * @param updatedBy nama petugas yang terakhir memperbarui data
     */
    public DataAlatRow(Alat alat, int jumlah, String updatedBy) {
        this.alat = alat;
        this.jumlah = jumlah;
        this.updatedBy = updatedBy;
    }

    public Alat getAlat() {
        return alat;
    }

    public void setAlat(Alat alat) {
        this.alat = alat;
    }

    public int getJumlah() {
        return jumlah;
    }

    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }

    public String getUpdatedBy() {
        return updatedBy;
    }

    public void setUpdatedBy(String updatedBy) {
        this.updatedBy = updatedBy;
    }

    /**
     * Mengembalikan nama kategori perangkat berdasarkan tipe objeknya.
     *
     * @return nama kategori ("Komputer / PC Lab", "Proyektor Lab", atau "Alat Umum")
     */
    public String getKategori() {
        if (alat instanceof Komputer) {
            return "Komputer / PC Lab";
        } else if (alat instanceof Proyektor) {
            return "Proyektor Lab";
        }
        return "Alat Umum";
    }

    /**
     * Mengembalikan ringkasan spesifikasi teknis alat.
     *
     * @return string spesifikasi teknis sesuai jenis alat
     */
    public String getSpesifikasi() {
        if (alat instanceof Komputer) {
            Komputer k = (Komputer) alat;
            return k.getProcessor() + " | " + k.getRamGb() + " GB RAM | " + k.getStorage();
        } else if (alat instanceof Proyektor) {
            Proyektor p = (Proyektor) alat;
            return p.getResolusi() + " | " + p.getKecerahanLumens() + " Lumens";
        }
        return "-";
    }
}
