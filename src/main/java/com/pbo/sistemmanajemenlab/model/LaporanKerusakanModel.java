package com.pbo.sistemmanajemenlab.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.time.LocalDate;

/**
 * Lapisan Model pada arsitektur MVC untuk fitur Pengelolaan Laporan Kerusakan.
 * Mengelola daftar data laporan kerusakan dan aturan bisnis validasinya tanpa ketergantungan pada UI.
 */
public class LaporanKerusakanModel {

    private static final String PREFIX_LAPORAN = "KRS-";
    private static final String FORMAT_ID = "%s%03d";

    private final ObservableList<LaporanKerusakan> daftarLaporan;

    /**
     * Membuat instance {@link LaporanKerusakanModel} dengan daftar laporan kosong.
     */
    public LaporanKerusakanModel() {
        this.daftarLaporan = FXCollections.observableArrayList();
    }

    /**
     * Mengisi data awal contoh laporan kerusakan perangkat laboratorium komputer.
     */
    public void isiDataAwal() {
        daftarLaporan.clear();
        daftarLaporan.add(new LaporanKerusakan("KRS-001", "PC Client Lab 2 (PC-003)",
                LocalDate.now().minusDays(3), "Monitor berkedip saat menyala", "Mahasiswa"));
        daftarLaporan.add(new LaporanKerusakan("KRS-002", "Proyektor InFocus IN112x (PRJ-003)",
                LocalDate.now().minusDays(1), "Port HDMI longgar dan warna redup", "Petugas"));
        daftarLaporan.add(new LaporanKerusakan("KRS-003", "Keyboard Workstation 04",
                LocalDate.now(), "Tombol Enter tidak merespons", "Admin"));
    }

    /**
     * Mengembalikan daftar seluruh laporan kerusakan.
     *
     * @return daftar {@link LaporanKerusakan} dalam bentuk {@link ObservableList}
     */
    public ObservableList<LaporanKerusakan> getDaftarLaporan() {
        return daftarLaporan;
    }

    /**
     * Menghasilkan ID laporan kerusakan baru secara berurutan dengan prefix {@code KRS-}.
     *
     * @return ID unik laporan (misalnya "KRS-004")
     */
    public String generateIdLaporan() {
        int maxNum = 0;
        for (LaporanKerusakan laporan : daftarLaporan) {
            String existingId = laporan.getIdLaporan();
            if (existingId != null && existingId.toUpperCase().startsWith(PREFIX_LAPORAN)) {
                try {
                    int num = Integer.parseInt(existingId.substring(PREFIX_LAPORAN.length()));
                    if (num > maxNum) {
                        maxNum = num;
                    }
                } catch (NumberFormatException ignored) {
                    // Abaikan ID yang tidak mengikuti pola angka
                }
            }
        }
        return String.format(FORMAT_ID, PREFIX_LAPORAN, maxNum + 1);
    }

    /**
     * Menambahkan laporan kerusakan baru ke dalam daftar.
     *
     * @param namaAlat   nama alat yang dilaporkan rusak
     * @param tanggal    tanggal pencatatan laporan
     * @param keterangan deskripsi kerusakan
     * @param updatedBy  nama pengguna yang mencatat laporan
     * @return objek {@link LaporanKerusakan} yang baru ditambahkan
     * @throws IllegalArgumentException jika ada kolom wajib yang kosong atau tanggal bernilai null
     */
    public LaporanKerusakan tambahLaporan(String namaAlat, LocalDate tanggal, String keterangan, String updatedBy) {
        validasiInput(namaAlat, tanggal, keterangan, updatedBy);

        String id = generateIdLaporan();
        LaporanKerusakan baru = new LaporanKerusakan(id, namaAlat.trim(), tanggal, keterangan.trim(), updatedBy.trim());
        daftarLaporan.add(baru);
        return baru;
    }

    /**
     * Memperbarui data laporan kerusakan yang sudah ada.
     *
     * @param target     objek {@link LaporanKerusakan} yang akan diubah
     * @param namaAlat   nama alat baru
     * @param tanggal    tanggal laporan baru
     * @param keterangan deskripsi kerusakan baru
     * @param updatedBy  nama pengguna yang memperbarui laporan
     * @throws IllegalArgumentException jika target null atau ada input wajib yang tidak valid
     */
    public void editLaporan(LaporanKerusakan target, String namaAlat, LocalDate tanggal, String keterangan, String updatedBy) {
        if (target == null) {
            throw new IllegalArgumentException("Laporan yang dipilih tidak boleh kosong.");
        }
        validasiInput(namaAlat, tanggal, keterangan, updatedBy);

        target.setNamaAlat(namaAlat.trim());
        target.setTanggal(tanggal);
        target.setKeterangan(keterangan.trim());
        target.setUpdatedBy(updatedBy.trim());
    }

    /**
     * Menghapus laporan kerusakan dari daftar.
     *
     * @param target objek {@link LaporanKerusakan} yang akan dihapus
     * @return true jika berhasil dihapus, false jika null atau tidak ditemukan
     */
    public boolean hapusLaporan(LaporanKerusakan target) {
        if (target == null) {
            return false;
        }
        return daftarLaporan.remove(target);
    }

    /**
     * Memeriksa apakah sebuah laporan kerusakan cocok dengan kata kunci pencarian.
     *
     * @param laporan objek {@link LaporanKerusakan} yang diperiksa
     * @param keyword kata kunci pencarian
     * @return true jika cocok atau kata kunci kosong, false jika tidak cocok
     */
    public boolean cocokDenganKataKunci(LaporanKerusakan laporan, String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return true;
        }
        String k = keyword.trim().toLowerCase();
        String strTanggal = laporan.getTanggal() != null ? laporan.getTanggal().toString() : "";
        return laporan.getIdLaporan().toLowerCase().contains(k)
                || laporan.getNamaAlat().toLowerCase().contains(k)
                || strTanggal.toLowerCase().contains(k)
                || laporan.getKeterangan().toLowerCase().contains(k)
                || laporan.getUpdatedBy().toLowerCase().contains(k);
    }

    private void validasiInput(String namaAlat, LocalDate tanggal, String keterangan, String updatedBy) {
        if (isKosong(namaAlat) || isKosong(keterangan) || isKosong(updatedBy)) {
            throw new IllegalArgumentException("Seluruh kolom (Nama Alat, Keterangan Kerusakan, Diubah Oleh) wajib diisi!");
        }
        if (tanggal == null) {
            throw new IllegalArgumentException("Tanggal laporan wajib dipilih!");
        }
    }

    private boolean isKosong(String nilai) {
        return nilai == null || nilai.trim().isEmpty();
    }
}
