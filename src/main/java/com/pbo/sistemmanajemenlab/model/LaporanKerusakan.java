package com.pbo.sistemmanajemenlab.model;

import java.time.LocalDate;

/**
 * Kelas entitas yang merepresentasikan satu data laporan kerusakan alat laboratorium komputer.
 * Menerapkan prinsip Encapsulation dengan seluruh atribut bersifat private.
 */
public class LaporanKerusakan {

    private String idLaporan;
    private String namaAlat;
    private LocalDate tanggal;
    private String keterangan;
    private String updatedBy;

    /**
     * Membuat instance {@link LaporanKerusakan} baru.
     *
     * @param idLaporan  ID unik laporan kerusakan (misalnya "KRS-001")
     * @param namaAlat   nama alat laboratorium yang dilaporkan rusak
     * @param tanggal    tanggal terjadinya atau pencatatan kerusakan
     * @param keterangan deskripsi kerusakan alat
     * @param updatedBy  nama pengguna yang mencatat atau memperbarui laporan
     */
    public LaporanKerusakan(String idLaporan, String namaAlat, LocalDate tanggal, String keterangan, String updatedBy) {
        this.idLaporan = idLaporan;
        this.namaAlat = namaAlat;
        this.tanggal = tanggal;
        this.keterangan = keterangan;
        this.updatedBy = updatedBy;
    }

    /**
     * Mengembalikan ID laporan kerusakan.
     *
     * @return ID laporan
     */
    public String getIdLaporan() {
        return idLaporan;
    }

    /**
     * Mengubah ID laporan kerusakan.
     *
     * @param idLaporan ID laporan baru
     */
    public void setIdLaporan(String idLaporan) {
        this.idLaporan = idLaporan;
    }

    /**
     * Mengembalikan nama alat yang rusak.
     *
     * @return nama alat
     */
    public String getNamaAlat() {
        return namaAlat;
    }

    /**
     * Mengubah nama alat yang dilaporkan rusak.
     *
     * @param namaAlat nama alat baru
     */
    public void setNamaAlat(String namaAlat) {
        this.namaAlat = namaAlat;
    }

    /**
     * Mengembalikan tanggal laporan kerusakan.
     *
     * @return tanggal laporan
     */
    public LocalDate getTanggal() {
        return tanggal;
    }

    /**
     * Mengubah tanggal laporan kerusakan.
     *
     * @param tanggal tanggal laporan baru
     */
    public void setTanggal(LocalDate tanggal) {
        this.tanggal = tanggal;
    }

    /**
     * Mengembalikan keterangan kerusakan alat.
     *
     * @return deskripsi kerusakan
     */
    public String getKeterangan() {
        return keterangan;
    }

    /**
     * Mengubah keterangan kerusakan alat.
     *
     * @param keterangan deskripsi kerusakan baru
     */
    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }

    /**
     * Mengembalikan informasi pengguna yang terakhir memperbarui laporan.
     *
     * @return nama pengguna
     */
    public String getUpdatedBy() {
        return updatedBy;
    }

    /**
     * Mengubah informasi pengguna yang memperbarui laporan.
     *
     * @param updatedBy nama pengguna baru
     */
    public void setUpdatedBy(String updatedBy) {
        this.updatedBy = updatedBy;
    }
}
