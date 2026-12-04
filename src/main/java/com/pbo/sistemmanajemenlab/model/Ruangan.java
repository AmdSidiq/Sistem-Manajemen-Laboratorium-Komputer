package com.pbo.sistemmanajemenlab.model;

import java.time.LocalDate;

/**
 * Kelas entitas yang merepresentasikan satu data ruangan laboratorium komputer.
 * Menerapkan prinsip Encapsulation dengan seluruh atribut bersifat private.
 */
public class Ruangan {

    private String idRuangan;
    private String namaRuangan;
    private int kapasitas;
    private String keterangan;
    private String status;
    private LocalDate tanggalMulaiPerbaikan;

    /**
     * Membuat instance {@link Ruangan} baru.
     *
     * @param idRuangan             ID unik ruangan (misalnya "RNG-001")
     * @param namaRuangan           nama ruangan laboratorium
     * @param kapasitas             kapasitas maksimal orang/unit komputer
     * @param keterangan            keterangan kondisi ruangan
     * @param status                status ketersediaan ruangan ("Tersedia", "Dipakai", "Dalam Perbaikan")
     * @param tanggalMulaiPerbaikan tanggal mulai perbaikan jika sedang diperbaiki (boleh null)
     */
    public Ruangan(String idRuangan, String namaRuangan, int kapasitas, String keterangan,
                   String status, LocalDate tanggalMulaiPerbaikan) {
        this.idRuangan = idRuangan;
        this.namaRuangan = namaRuangan;
        this.kapasitas = kapasitas;
        this.keterangan = keterangan;
        this.status = status;
        this.tanggalMulaiPerbaikan = tanggalMulaiPerbaikan;
    }

    /**
     * Mengembalikan ID ruangan.
     *
     * @return ID ruangan
     */
    public String getIdRuangan() {
        return idRuangan;
    }

    /**
     * Mengubah ID ruangan.
     *
     * @param idRuangan ID ruangan baru
     */
    public void setIdRuangan(String idRuangan) {
        this.idRuangan = idRuangan;
    }

    /**
     * Mengembalikan nama ruangan.
     *
     * @return nama ruangan
     */
    public String getNamaRuangan() {
        return namaRuangan;
    }

    /**
     * Mengubah nama ruangan.
     *
     * @param namaRuangan nama ruangan baru
     */
    public void setNamaRuangan(String namaRuangan) {
        this.namaRuangan = namaRuangan;
    }

    /**
     * Mengembalikan kapasitas ruangan.
     *
     * @return kapasitas ruangan
     */
    public int getKapasitas() {
        return kapasitas;
    }

    /**
     * Mengubah kapasitas ruangan.
     *
     * @param kapasitas kapasitas ruangan baru
     */
    public void setKapasitas(int kapasitas) {
        this.kapasitas = kapasitas;
    }

    /**
     * Mengembalikan keterangan ruangan.
     *
     * @return keterangan ruangan
     */
    public String getKeterangan() {
        return keterangan;
    }

    /**
     * Mengubah keterangan ruangan.
     *
     * @param keterangan keterangan ruangan baru
     */
    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }

    /**
     * Mengembalikan status ruangan.
     *
     * @return status ruangan
     */
    public String getStatus() {
        return status;
    }

    /**
     * Mengubah status ruangan.
     *
     * @param status status ruangan baru
     */
    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * Mengembalikan tanggal mulai perbaikan ruangan.
     *
     * @return tanggal mulai perbaikan, atau null jika tidak sedang diperbaiki
     */
    public LocalDate getTanggalMulaiPerbaikan() {
        return tanggalMulaiPerbaikan;
    }

    /**
     * Mengubah tanggal mulai perbaikan ruangan.
     *
     * @param tanggalMulaiPerbaikan tanggal mulai perbaikan baru (boleh null)
     */
    public void setTanggalMulaiPerbaikan(LocalDate tanggalMulaiPerbaikan) {
        this.tanggalMulaiPerbaikan = tanggalMulaiPerbaikan;
    }
}
