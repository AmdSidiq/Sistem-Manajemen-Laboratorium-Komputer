package com.pbo.sistemmanajemenlab.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.time.LocalDate;

/**
 * Lapisan Model pada arsitektur MVC untuk fitur Pengelolaan Data Ruangan Laboratorium.
 * Mengelola daftar ruangan, CRUD, pencarian, dan pengecekan status ruangan berdasarkan tanggal.
 */
public class RuanganModel {

    public static final String STATUS_TERSEDIA = "Tersedia";
    public static final String STATUS_DIPAKAI = "Dipakai";
    public static final String STATUS_DALAM_PERBAIKAN = "Dalam Perbaikan";

    public static final String KETERANGAN_BAIK = "Baik";
    public static final String KETERANGAN_PERAWATAN = "Perlu Perawatan";
    public static final String KETERANGAN_PERBAIKAN = "Dalam Perbaikan";

    private static final String PREFIX_RUANGAN = "RNG-";
    private static final String FORMAT_ID = "%s%03d";

    private final ObservableList<Ruangan> daftarRuangan;

    /**
     * Membuat instance {@link RuanganModel} dengan daftar ruangan kosong.
     */
    public RuanganModel() {
        this.daftarRuangan = FXCollections.observableArrayList();
    }

    /**
     * Mengisi data awal ruangan laboratorium komputer.
     */
    public void isiDataAwal() {
        daftarRuangan.clear();
        daftarRuangan.add(new Ruangan("RNG-001", "Lab R1", 30, KETERANGAN_BAIK, STATUS_TERSEDIA, null));
        daftarRuangan.add(new Ruangan("RNG-002", "Lab R2", 30, KETERANGAN_BAIK, STATUS_DIPAKAI, null));
        daftarRuangan.add(new Ruangan("RNG-003", "Lab R3", 30, KETERANGAN_PERBAIKAN, STATUS_DALAM_PERBAIKAN, LocalDate.now()));
        daftarRuangan.add(new Ruangan("RNG-004", "Lab R4", 25, KETERANGAN_PERAWATAN, STATUS_TERSEDIA, null));
        daftarRuangan.add(new Ruangan("RNG-005", "Lab RPL", 30, KETERANGAN_PERAWATAN, STATUS_TERSEDIA, null));
    }

    /**
     * Mengembalikan daftar seluruh ruangan laboratorium.
     *
     * @return daftar {@link Ruangan} dalam bentuk {@link ObservableList}
     */
    public ObservableList<Ruangan> getDaftarRuangan() {
        return daftarRuangan;
    }

    /**
     * Menghasilkan ID ruangan baru secara otomatis dengan prefix {@code RNG-}.
     *
     * @return ID unik ruangan (misalnya "RNG-005")
     */
    public String generateIdRuangan() {
        int maxNum = 0;
        for (Ruangan ruangan : daftarRuangan) {
            String existingId = ruangan.getIdRuangan();
            if (existingId != null && existingId.toUpperCase().startsWith(PREFIX_RUANGAN)) {
                try {
                    int num = Integer.parseInt(existingId.substring(PREFIX_RUANGAN.length()));
                    if (num > maxNum) {
                        maxNum = num;
                    }
                } catch (NumberFormatException ignored) {
                    // Abaikan ID yang tidak mengikuti pola angka
                }
            }
        }
        return String.format(FORMAT_ID, PREFIX_RUANGAN, maxNum + 1);
    }

    /**
     * Menambahkan data ruangan laboratorium baru ke dalam daftar.
     *
     * @param namaRuangan           nama ruangan
     * @param kapasitas             kapasitas ruangan (harus lebih dari 0)
     * @param keterangan            keterangan kondisi ruangan
     * @param status                status ruangan
     * @param tanggalMulaiPerbaikan tanggal mulai perbaikan (opsional, boleh null jika tidak dalam perbaikan)
     * @return objek {@link Ruangan} yang baru ditambahkan
     * @throws IllegalArgumentException jika ada kolom wajib yang kosong, kapasitas <= 0, atau tanggal perbaikan belum diisi saat status Dalam Perbaikan
     */
    public Ruangan tambahRuangan(String namaRuangan, int kapasitas, String keterangan,
                                 String status, LocalDate tanggalMulaiPerbaikan) {
        validasiInput(namaRuangan, kapasitas, keterangan, status, tanggalMulaiPerbaikan);

        String id = generateIdRuangan();
        LocalDate tglPerbaikan = STATUS_DALAM_PERBAIKAN.equals(status.trim()) ? tanggalMulaiPerbaikan : null;
        Ruangan baru = new Ruangan(id, namaRuangan.trim(), kapasitas, keterangan.trim(), status.trim(), tglPerbaikan);
        daftarRuangan.add(baru);
        return baru;
    }

    /**
     * Memperbarui informasi ruangan laboratorium yang sudah ada.
     *
     * @param target                objek {@link Ruangan} yang akan diperbarui
     * @param namaRuangan           nama ruangan baru
     * @param kapasitas             kapasitas baru
     * @param keterangan            keterangan baru
     * @param status                status baru
     * @param tanggalMulaiPerbaikan tanggal mulai perbaikan baru (boleh null jika tidak dalam perbaikan)
     * @throws IllegalArgumentException jika target null atau data input tidak valid
     */
    public void editRuangan(Ruangan target, String namaRuangan, int kapasitas, String keterangan,
                            String status, LocalDate tanggalMulaiPerbaikan) {
        if (target == null) {
            throw new IllegalArgumentException("Data ruangan yang dipilih tidak boleh kosong.");
        }
        validasiInput(namaRuangan, kapasitas, keterangan, status, tanggalMulaiPerbaikan);

        target.setNamaRuangan(namaRuangan.trim());
        target.setKapasitas(kapasitas);
        target.setKeterangan(keterangan.trim());
        target.setStatus(status.trim());
        target.setTanggalMulaiPerbaikan(STATUS_DALAM_PERBAIKAN.equals(status.trim()) ? tanggalMulaiPerbaikan : null);
    }

    /**
     * Menghapus ruangan dari daftar inventaris ruangan.
     *
     * @param target objek {@link Ruangan} yang akan dihapus
     * @return true jika berhasil dihapus, false jika null atau tidak ditemukan
     */
    public boolean hapusRuangan(Ruangan target) {
        if (target == null) {
            return false;
        }
        return daftarRuangan.remove(target);
    }

    /**
     * Memeriksa apakah data ruangan cocok dengan kata kunci pencarian.
     *
     * @param ruangan objek {@link Ruangan} yang diperiksa
     * @param keyword kata kunci pencarian
     * @return true jika cocok atau kata kunci kosong, false jika tidak cocok
     */
    public boolean cocokDenganKataKunci(Ruangan ruangan, String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return true;
        }
        String k = keyword.trim().toLowerCase();
        String strTgl = ruangan.getTanggalMulaiPerbaikan() != null ? ruangan.getTanggalMulaiPerbaikan().toString() : "";
        return ruangan.getIdRuangan().toLowerCase().contains(k)
                || ruangan.getNamaRuangan().toLowerCase().contains(k)
                || String.valueOf(ruangan.getKapasitas()).contains(k)
                || ruangan.getKeterangan().toLowerCase().contains(k)
                || ruangan.getStatus().toLowerCase().contains(k)
                || strTgl.toLowerCase().contains(k);
    }

    /**
     * Menentukan status suatu ruangan pada tanggal tertentu.
     * Jika ruangan memiliki tanggal mulai perbaikan dan tanggal yang dipilih tidak sebelum tanggal tersebut,
     * maka statusnya adalah {@code Dalam Perbaikan}.
     *
     * @param ruangan        objek {@link Ruangan} yang diperiksa
     * @param tanggalDipilih tanggal yang ingin dicek
     * @return status ruangan pada tanggal tersebut
     * @throws IllegalArgumentException jika ruangan atau tanggalDipilih bernilai null
     */
    public String cekStatusPadaTanggal(Ruangan ruangan, LocalDate tanggalDipilih) {
        if (ruangan == null || tanggalDipilih == null) {
            throw new IllegalArgumentException("Ruangan dan tanggal pemeriksaan tidak boleh kosong!");
        }

        LocalDate mulaiPerbaikan = ruangan.getTanggalMulaiPerbaikan();
        if (mulaiPerbaikan != null && !tanggalDipilih.isBefore(mulaiPerbaikan)) {
            return STATUS_DALAM_PERBAIKAN;
        }
        if (STATUS_DIPAKAI.equals(ruangan.getStatus())) {
            return STATUS_DIPAKAI;
        }
        return STATUS_TERSEDIA;
    }

    /**
     * Memperbarui status seluruh ruangan pada daftar berdasarkan tanggal yang dipilih pengguna.
     *
     * @param tanggalDipilih tanggal yang diperiksa
     * @throws IllegalArgumentException jika tanggalDipilih bernilai null
     */
    public void perbaruiStatusBerdasarkanTanggal(LocalDate tanggalDipilih) {
        if (tanggalDipilih == null) {
            throw new IllegalArgumentException("Pilih tanggal terlebih dahulu untuk memeriksa status ruangan!");
        }
        for (Ruangan ruangan : daftarRuangan) {
            ruangan.setStatus(cekStatusPadaTanggal(ruangan, tanggalDipilih));
        }
    }

    private void validasiInput(String namaRuangan, int kapasitas, String keterangan,
                               String status, LocalDate tanggalMulaiPerbaikan) {
        if (isKosong(namaRuangan) || isKosong(keterangan) || isKosong(status)) {
            throw new IllegalArgumentException("Seluruh kolom wajib (Nama Ruangan, Keterangan, Status) harus diisi!");
        }
        if (kapasitas <= 0) {
            throw new IllegalArgumentException("Kapasitas ruangan harus lebih dari 0!");
        }
        if (STATUS_DALAM_PERBAIKAN.equals(status) && tanggalMulaiPerbaikan == null) {
            throw new IllegalArgumentException("Tanggal mulai perbaikan wajib dipilih jika status ruangan 'Dalam Perbaikan'!");
        }
    }

    private boolean isKosong(String nilai) {
        return nilai == null || nilai.trim().isEmpty();
    }
}
