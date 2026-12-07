package com.pbo.sistemmanajemenlab.model;

import java.time.LocalDate;
import java.time.LocalTime;

/** Merepresentasikan satu jadwal penggunaan ruangan laboratorium. */
public class JadwalPenggunaan {
    private final String idJadwal;
    private LocalDate tanggal;
    private LocalTime waktuMulai;
    private int durasiMenit;
    private String ruangan;
    private String namaPeminjam;
    private String keterangan;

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

    public String getIdJadwal() { return idJadwal; }
    public LocalDate getTanggal() { return tanggal; }
    public void setTanggal(LocalDate tanggal) { this.tanggal = tanggal; }
    public LocalTime getWaktuMulai() { return waktuMulai; }
    public void setWaktuMulai(LocalTime waktuMulai) { this.waktuMulai = waktuMulai; }
    public int getDurasiMenit() { return durasiMenit; }
    public void setDurasiMenit(int durasiMenit) { this.durasiMenit = durasiMenit; }
    public String getRuangan() { return ruangan; }
    public void setRuangan(String ruangan) { this.ruangan = ruangan; }
    public String getNamaPeminjam() { return namaPeminjam; }
    public void setNamaPeminjam(String namaPeminjam) { this.namaPeminjam = namaPeminjam; }
    public String getKeterangan() { return keterangan; }
    public void setKeterangan(String keterangan) { this.keterangan = keterangan; }

    public LocalTime getWaktuSelesai() { return waktuMulai.plusMinutes(durasiMenit); }
}
