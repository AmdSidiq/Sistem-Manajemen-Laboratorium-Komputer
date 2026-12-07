package com.pbo.sistemmanajemenlab.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Lapisan Model pada arsitektur MVC untuk fitur Pengelolaan Penggunaan &amp; Jadwal Laboratorium.
 * Mengelola daftar jadwal penggunaan beserta validasi bentrok jadwal secara otomatis.
 */
public class JadwalPenggunaanModel {

    private static final String PREFIX_ID = "JDL-";
    private final ObservableList<JadwalPenggunaan> daftarJadwal = FXCollections.observableArrayList();

    /**
     * Mengembalikan seluruh daftar jadwal penggunaan laboratorium.
     *
     * @return daftar {@link JadwalPenggunaan} dalam bentuk {@link ObservableList}
     */
    public ObservableList<JadwalPenggunaan> getDaftarJadwal() {
        return daftarJadwal;
    }

    /**
     * Mengisi contoh jadwal awal untuk tampilan pertama aplikasi.
     */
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

    /**
     * Menghasilkan ID jadwal baru secara berurutan dengan prefix {@code JDL-}.
     *
     * @return ID jadwal baru (misalnya "JDL-004")
     */
    public String generateIdJadwal() {
        int max = 0;
        for (JadwalPenggunaan jadwal : daftarJadwal) {
            try {
                if (jadwal.getIdJadwal().startsWith(PREFIX_ID)) {
                    max = Math.max(max, Integer.parseInt(jadwal.getIdJadwal().substring(PREFIX_ID.length())));
                }
            } catch (NumberFormatException ignored) {
                // Abaikan ID lama yang tidak mengikuti pola angka
            }
        }
        return String.format("%s%03d", PREFIX_ID, max + 1);
    }

    /**
     * Menambahkan jadwal penggunaan baru setelah memastikan tidak terjadi bentrok jadwal.
     *
     * @param tanggal      tanggal penggunaan
     * @param waktuMulai   waktu mulai penggunaan
     * @param durasiMenit  durasi dalam menit (harus lebih dari 0)
     * @param ruangan      nama ruangan yang digunakan
     * @param namaPeminjam nama peminjam
     * @param keterangan   keperluan penggunaan
     * @return objek {@link JadwalPenggunaan} yang baru ditambahkan
     * @throws IllegalArgumentException jika ada kolom kosong, durasi &lt;= 0, melewati hari berikutnya, atau jadwal bentrok
     */
    public JadwalPenggunaan tambahJadwal(LocalDate tanggal, LocalTime waktuMulai, int durasiMenit,
                                         String ruangan, String namaPeminjam, String keterangan) {
        validasi(null, tanggal, waktuMulai, durasiMenit, ruangan, namaPeminjam, keterangan);
        JadwalPenggunaan jadwal = new JadwalPenggunaan(generateIdJadwal(), tanggal, waktuMulai, durasiMenit,
                ruangan.trim(), namaPeminjam.trim(), keterangan.trim());
        daftarJadwal.add(jadwal);
        return jadwal;
    }

    /**
     * Memperbarui data jadwal penggunaan yang sudah ada beserta validasi anti-bentrok.
     *
     * @param target       jadwal yang akan diubah
     * @param tanggal      tanggal baru
     * @param waktuMulai   waktu mulai baru
     * @param durasiMenit  durasi baru dalam menit
     * @param ruangan      nama ruangan baru
     * @param namaPeminjam nama peminjam baru
     * @param keterangan   keterangan baru
     * @throws IllegalArgumentException jika target null, input tidak valid, atau jadwal bentrok dengan jadwal lain
     */
    public void editJadwal(JadwalPenggunaan target, LocalDate tanggal, LocalTime waktuMulai, int durasiMenit,
                           String ruangan, String namaPeminjam, String keterangan) {
        if (target == null) {
            throw new IllegalArgumentException("Pilih jadwal yang ingin diubah.");
        }
        validasi(target, tanggal, waktuMulai, durasiMenit, ruangan, namaPeminjam, keterangan);
        target.setTanggal(tanggal);
        target.setWaktuMulai(waktuMulai);
        target.setDurasiMenit(durasiMenit);
        target.setRuangan(ruangan.trim());
        target.setNamaPeminjam(namaPeminjam.trim());
        target.setKeterangan(keterangan.trim());
    }

    /**
     * Menghapus jadwal penggunaan dari daftar.
     *
     * @param target jadwal yang akan dihapus
     * @return true jika berhasil dihapus, false jika null atau tidak ditemukan
     */
    public boolean hapusJadwal(JadwalPenggunaan target) {
        return target != null && daftarJadwal.remove(target);
    }

    /**
     * Memeriksa apakah sebuah jadwal cocok dengan kata kunci pencarian.
     *
     * @param jadwal  objek {@link JadwalPenggunaan} yang diperiksa
     * @param keyword kata kunci pencarian
     * @return true jika cocok atau kata kunci kosong, false jika tidak cocok
     */
    public boolean cocokDenganKataKunci(JadwalPenggunaan jadwal, String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return true;
        }
        String k = keyword.trim().toLowerCase();
        return jadwal.getIdJadwal().toLowerCase().contains(k)
                || jadwal.getTanggal().toString().contains(k)
                || jadwal.getRuangan().toLowerCase().contains(k)
                || jadwal.getNamaPeminjam().toLowerCase().contains(k)
                || jadwal.getKeterangan().toLowerCase().contains(k);
    }

    private void validasi(JadwalPenggunaan dikecualikan, LocalDate tanggal, LocalTime waktuMulai, int durasiMenit,
                          String ruangan, String namaPeminjam, String keterangan) {
        if (tanggal == null || waktuMulai == null || kosong(ruangan) || kosong(namaPeminjam) || kosong(keterangan)) {
            throw new IllegalArgumentException("Tanggal, waktu mulai, ruangan, nama peminjam, dan keterangan wajib diisi.");
        }
        if (durasiMenit <= 0) {
            throw new IllegalArgumentException("Durasi harus lebih dari 0 menit.");
        }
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

    private boolean kosong(String nilai) {
        return nilai == null || nilai.trim().isEmpty();
    }
}
