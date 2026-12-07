package com.pbo.sistemmanajemenlab.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.time.LocalDate;
import java.time.LocalTime;

/** Mengelola CRUD jadwal penggunaan dan mencegah jadwal ruangan yang saling bertumpuk. */
public class JadwalPenggunaanModel {
    private static final String PREFIX_ID = "JDL-";
    private final ObservableList<JadwalPenggunaan> daftarJadwal = FXCollections.observableArrayList();

    public ObservableList<JadwalPenggunaan> getDaftarJadwal() { return daftarJadwal; }

    /** Mengisi contoh jadwal awal untuk tampilan pertama aplikasi. */
    public void isiDataAwal() {
        daftarJadwal.clear();
        LocalDate hariIni = LocalDate.now();
        daftarJadwal.add(new JadwalPenggunaan("JDL-001", hariIni, LocalTime.of(8, 0), 100,
                "Lab Komputer 1", "Ahmad Briansyah", "Praktikum Pemrograman Berorientasi Objek"));
        daftarJadwal.add(new JadwalPenggunaan("JDL-002", hariIni, LocalTime.of(10, 30), 50,
                "Lab Komputer 2", "Maulana Farida", "Praktikum Basis Data"));
        daftarJadwal.add(new JadwalPenggunaan("JDL-003", hariIni.plusDays(1), LocalTime.of(13, 0), 100,
                "Lab Komputer 1", "Iqbal Ramadian", "Kegiatan Asistensi Laboratorium"));
    }

    public String generateIdJadwal() {
        int max = 0;
        for (JadwalPenggunaan jadwal : daftarJadwal) {
            try {
                if (jadwal.getIdJadwal().startsWith(PREFIX_ID)) {
                    max = Math.max(max, Integer.parseInt(jadwal.getIdJadwal().substring(PREFIX_ID.length())));
                }
            } catch (NumberFormatException ignored) { }
        }
        return String.format("%s%03d", PREFIX_ID, max + 1);
    }

    public JadwalPenggunaan tambahJadwal(LocalDate tanggal, LocalTime waktuMulai, int durasiMenit,
                                         String ruangan, String namaPeminjam, String keterangan) {
        validasi(null, tanggal, waktuMulai, durasiMenit, ruangan, namaPeminjam, keterangan);
        JadwalPenggunaan jadwal = new JadwalPenggunaan(generateIdJadwal(), tanggal, waktuMulai, durasiMenit,
                ruangan.trim(), namaPeminjam.trim(), keterangan.trim());
        daftarJadwal.add(jadwal);
        return jadwal;
    }

    public void editJadwal(JadwalPenggunaan target, LocalDate tanggal, LocalTime waktuMulai, int durasiMenit,
                           String ruangan, String namaPeminjam, String keterangan) {
        if (target == null) throw new IllegalArgumentException("Pilih jadwal yang ingin diubah.");
        validasi(target, tanggal, waktuMulai, durasiMenit, ruangan, namaPeminjam, keterangan);
        target.setTanggal(tanggal);
        target.setWaktuMulai(waktuMulai);
        target.setDurasiMenit(durasiMenit);
        target.setRuangan(ruangan.trim());
        target.setNamaPeminjam(namaPeminjam.trim());
        target.setKeterangan(keterangan.trim());
    }

    public boolean hapusJadwal(JadwalPenggunaan target) { return target != null && daftarJadwal.remove(target); }

    public boolean cocokDenganKataKunci(JadwalPenggunaan jadwal, String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) return true;
        String k = keyword.trim().toLowerCase();
        return jadwal.getIdJadwal().toLowerCase().contains(k)
                || jadwal.getTanggal().toString().contains(k)
                || jadwal.getRuangan().toLowerCase().contains(k)
                || jadwal.getNamaPeminjam().toLowerCase().contains(k)
                || jadwal.getKeterangan().toLowerCase().contains(k);
    }

    private void validasi(JadwalPenggunaan dikecualikan, LocalDate tanggal, LocalTime waktuMulai, int durasiMenit,
                          String ruangan, String namaPeminjam, String keterangan) {
        if (tanggal == null || waktuMulai == null || kosong(ruangan) || kosong(namaPeminjam) || kosong(keterangan))
            throw new IllegalArgumentException("Tanggal, waktu mulai, ruangan, nama peminjam, dan keterangan wajib diisi.");
        if (durasiMenit <= 0) throw new IllegalArgumentException("Durasi harus lebih dari 0 menit.");
        LocalTime selesai = waktuMulai.plusMinutes(durasiMenit);
        if (!selesai.isAfter(waktuMulai)) {
            throw new IllegalArgumentException("Jadwal harus selesai pada hari yang sama.");
        }
        for (JadwalPenggunaan jadwal : daftarJadwal) {
            if (jadwal != dikecualikan && jadwal.getTanggal().equals(tanggal)
                    && jadwal.getRuangan().equalsIgnoreCase(ruangan.trim())
                    && waktuMulai.isBefore(jadwal.getWaktuSelesai()) && selesai.isAfter(jadwal.getWaktuMulai())) {
                throw new IllegalArgumentException("Jadwal bentrok dengan " + jadwal.getIdJadwal() + " ("
                        + jadwal.getWaktuMulai() + " - " + jadwal.getWaktuSelesai() + ") di ruangan yang sama.");
            }
        }
    }

    private boolean kosong(String nilai) { return nilai == null || nilai.trim().isEmpty(); }
}
