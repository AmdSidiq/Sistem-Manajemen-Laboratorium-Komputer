package com.pbo.sistemmanajemenlab.model;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Kelas entitas yang merepresentasikan satu jadwal penggunaan ruangan laboratorium.
 * Menerapkan prinsip Encapsulation dengan seluruh atribut bersifat private.
 */
public class JadwalPenggunaan {

    private final String idJadwal;
    private LocalDate tanggal;
    private LocalTime waktuMulai;
    private int durasiMenit;
    private String ruangan;
    private String namaPeminjam;
    private String keterangan;

    /**
     * Membuat instance {@link JadwalPenggunaan} baru.
     *
     * @param idJadwal     ID unik jadwal (misalnya "JDL-001")
     * @param tanggal      tanggal pelaksanaan penggunaan laboratorium
     * @param waktuMulai   waktu mulai penggunaan
     * @param durasiMenit  durasi penggunaan dalam menit
     * @param ruangan      nama ruangan laboratorium yang digunakan
     * @param namaPeminjam nama peminjam atau penanggung jawab
     * @param keterangan   keperluan penggunaan laboratorium
     */
    public JadwalPenggunaan(String idJadwal, LocalDate tanggal, LocalTime waktuMulai,
                            int durasiMenit, String ruangan, String namaPeminjam, String keterangan) {
        this.idJadwal = idJadwal;
        this.tanggal = tanggal;
        this.waktuMulai = waktuMulai;
        this.durasiMenit = durasiMenit;
        this.ruangan = ruangan;
        this.namaPeminjam = namaPeminjam;
        this.keterangan = keterangan;
    }

    /**
     * Mengembalikan ID jadwal penggunaan.
     *
     * @return ID jadwal
     */
    public String getIdJadwal() {
        return idJadwal;
    }

    /**
     * Mengembalikan tanggal penggunaan laboratorium.
     *
     * @return tanggal penggunaan
     */
    public LocalDate getTanggal() {
        return tanggal;
    }

    /**
     * Mengubah tanggal penggunaan laboratorium.
     *
     * @param tanggal tanggal baru
     */
    public void setTanggal(LocalDate tanggal) {
        this.tanggal = tanggal;
    }

    /**
     * Mengembalikan waktu mulai penggunaan.
     *
     * @return waktu mulai
     */
    public LocalTime getWaktuMulai() {
        return waktuMulai;
    }

    /**
     * Mengubah waktu mulai penggunaan.
     *
     * @param waktuMulai waktu mulai baru
     */
    public void setWaktuMulai(LocalTime waktuMulai) {
        this.waktuMulai = waktuMulai;
    }

    /**
     * Mengembalikan durasi penggunaan dalam menit.
     *
     * @return durasi (menit)
     */
    public int getDurasiMenit() {
        return durasiMenit;
    }

    /**
     * Mengubah durasi penggunaan dalam menit.
     *
     * @param durasiMenit durasi baru (menit)
     */
    public void setDurasiMenit(int durasiMenit) {
        this.durasiMenit = durasiMenit;
    }

    /**
     * Mengembalikan nama ruangan yang digunakan.
     *
     * @return nama ruangan
     */
    public String getRuangan() {
        return ruangan;
    }

    /**
     * Mengubah nama ruangan yang digunakan.
     *
     * @param ruangan nama ruangan baru
     */
    public void setRuangan(String ruangan) {
        this.ruangan = ruangan;
    }

    /**
     * Mengembalikan nama peminjam laboratorium.
     *
     * @return nama peminjam
     */
    public String getNamaPeminjam() {
        return namaPeminjam;
    }

    /**
     * Mengubah nama peminjam laboratorium.
     *
     * @param namaPeminjam nama peminjam baru
     */
    public void setNamaPeminjam(String namaPeminjam) {
        this.namaPeminjam = namaPeminjam;
    }

    /**
     * Mengembalikan keterangan keperluan penggunaan.
     *
     * @return keterangan penggunaan
     */
    public String getKeterangan() {
        return keterangan;
    }

    /**
     * Mengubah keterangan keperluan penggunaan.
     *
     * @param keterangan keterangan baru
     */
    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }

    /**
     * Menghitung waktu selesai penggunaan berdasarkan waktu mulai dan durasi.
     *
     * @return waktu selesai penggunaan
     */
    public LocalTime getWaktuSelesai() {
        return waktuMulai.plusMinutes(durasiMenit);
    }
}
