package com.pbo.sistemmanajemenlab.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 * Lapisan Model pada arsitektur MVC untuk Sistem Manajemen Laboratorium Komputer.
 * Bertanggung jawab penuh atas penyimpanan data dan logika bisnis inventaris alat
 * tanpa ketergantungan pada komponen tampilan (View).
 */
public class InventarisModel {

    public static final String KATEGORI_KOMPUTER = "Komputer / PC Lab";
    public static final String KATEGORI_PROYEKTOR = "Proyektor Lab";
    private static final String PREFIX_KOMPUTER = "PC-";
    private static final String PREFIX_PROYEKTOR = "PRJ-";

    private final ObservableList<DataAlatRow> daftarAlat;

    /**
     * Membuat instance {@link InventarisModel} dengan daftar alat kosong.
     */
    public InventarisModel() {
        this.daftarAlat = FXCollections.observableArrayList();
    }

    /**
     * Mengisi data inventaris awal laboratorium komputer.
     */
    public void isiDataAwal() {
        daftarAlat.clear();
        daftarAlat.add(new DataAlatRow(new Komputer("PC-001", "PC Workstation Lab 1", "Baik", "Intel Core i7-12700", 32, "1 TB NVMe SSD"), 10, "Admin"));
        daftarAlat.add(new DataAlatRow(new Komputer("PC-002", "PC Client Lab 1", "Baik", "Intel Core i5-11400", 16, "512 GB SSD"), 25, "Admin"));
        daftarAlat.add(new DataAlatRow(new Komputer("PC-003", "PC Client Lab 2", "Rusak Ringan", "Intel Core i3-10100", 8, "256 GB SSD"), 2, "Petugas"));
        daftarAlat.add(new DataAlatRow(new Komputer("PC-004", "Laptop HP Victus", "Baik", "Intel Core i7-11300", 16, "512 GB SSD"), 5, "Admin"));
        daftarAlat.add(new DataAlatRow(new Proyektor("PRJ-001", "Proyektor Epson EB-E01", "Baik", "1024x768 (XGA)", 3300), 2, "Admin"));
        daftarAlat.add(new DataAlatRow(new Proyektor("PRJ-002", "Proyektor BenQ MX560", "Baik", "1920x1080 (Full HD)", 4000), 1, "Petugas"));
        daftarAlat.add(new DataAlatRow(new Proyektor("PRJ-003", "Proyektor InFocus IN112x", "Rusak Ringan", "800x600 (SVGA)", 3800), 1, "Petugas"));
    }

    /**
     * Mengembalikan daftar seluruh data alat dalam bentuk {@link ObservableList}.
     *
     * @return daftar baris data alat
     */
    public ObservableList<DataAlatRow> getDaftarAlat() {
        return daftarAlat;
    }

    /**
     * Menghasilkan ID alat berikutnya secara otomatis berdasarkan kategori.
     *
     * @param kategori kategori alat ("Komputer / PC Lab" atau "Proyektor Lab")
     * @return ID unik terformat (misalnya "PC-005" atau "PRJ-004")
     * @throws IllegalArgumentException jika kategori null atau tidak dikenal
     */
    public String generateIdAlat(String kategori) {
        if (kategori == null || (!KATEGORI_KOMPUTER.equals(kategori) && !KATEGORI_PROYEKTOR.equals(kategori))) {
            throw new IllegalArgumentException("Kategori alat tidak valid.");
        }

        String prefix = KATEGORI_KOMPUTER.equals(kategori) ? PREFIX_KOMPUTER : PREFIX_PROYEKTOR;
        int maxNum = 0;

        for (DataAlatRow row : daftarAlat) {
            String existingId = row.getAlat().getIdAlat();
            if (existingId != null && existingId.toUpperCase().startsWith(prefix)) {
                try {
                    int num = Integer.parseInt(existingId.substring(prefix.length()));
                    if (num > maxNum) {
                        maxNum = num;
                    }
                } catch (NumberFormatException ignored) {
                    // Abaikan ID lama yang tidak mengikuti pola angka
                }
            }
        }
        return String.format("%s%03d", prefix, maxNum + 1);
    }

    /**
     * Mencari baris data alat berdasarkan ID secara case-insensitive.
     *
     * @param idAlat ID alat yang dicari
     * @return objek {@link DataAlatRow} jika ditemukan, atau null jika tidak ditemukan
     */
    public DataAlatRow cariBerdasarkanId(String idAlat) {
        if (idAlat == null || idAlat.trim().isEmpty()) {
            return null;
        }
        String target = idAlat.trim();
        for (DataAlatRow row : daftarAlat) {
            if (row.getAlat().getIdAlat().equalsIgnoreCase(target)) {
                return row;
            }
        }
        return null;
    }

    /**
     * Menambahkan perangkat Komputer baru ke dalam daftar inventaris.
     *
     * @param nama      nama alat
     * @param kondisi   kondisi alat
     * @param jumlah    jumlah unit (harus lebih dari 0)
     * @param updatedBy nama petugas pencatat
     * @param processor jenis processor
     * @param ramGb     kapasitas RAM dalam GB (harus lebih dari 0)
     * @param storage   kapasitas/tipe penyimpanan
     * @return baris data alat yang baru ditambahkan
     * @throws IllegalArgumentException jika ada data wajib kosong atau nilai angka tidak valid
     */
    public DataAlatRow tambahKomputer(String nama, String kondisi, int jumlah, String updatedBy,
                                      String processor, int ramGb, String storage) {
        validasiDataUmum(nama, kondisi, jumlah, updatedBy);
        validasiSpesifikasiKomputer(processor, ramGb, storage);

        String id = generateIdAlat(KATEGORI_KOMPUTER);
        Alat komputerBaru = new Komputer(id, nama.trim(), kondisi.trim(), processor.trim(), ramGb, storage.trim());
        DataAlatRow row = new DataAlatRow(komputerBaru, jumlah, updatedBy.trim());
        daftarAlat.add(row);
        return row;
    }

    /**
     * Menambahkan perangkat Proyektor baru ke dalam daftar inventaris.
     *
     * @param nama            nama alat
     * @param kondisi         kondisi alat
     * @param jumlah          jumlah unit (harus lebih dari 0)
     * @param updatedBy       nama petugas pencatat
     * @param resolusi        resolusi proyektor
     * @param kecerahanLumens tingkat kecerahan dalam Lumens (harus lebih dari 0)
     * @return baris data alat yang baru ditambahkan
     * @throws IllegalArgumentException jika ada data wajib kosong atau nilai angka tidak valid
     */
    public DataAlatRow tambahProyektor(String nama, String kondisi, int jumlah, String updatedBy,
                                       String resolusi, int kecerahanLumens) {
        validasiDataUmum(nama, kondisi, jumlah, updatedBy);
        validasiSpesifikasiProyektor(resolusi, kecerahanLumens);

        String id = generateIdAlat(KATEGORI_PROYEKTOR);
        Alat proyektorBaru = new Proyektor(id, nama.trim(), kondisi.trim(), resolusi.trim(), kecerahanLumens);
        DataAlatRow row = new DataAlatRow(proyektorBaru, jumlah, updatedBy.trim());
        daftarAlat.add(row);
        return row;
    }

    /**
     * Memperbarui data perangkat Komputer yang sudah ada.
     *
     * @param target    baris data yang akan diperbarui
     * @param nama      nama alat baru
     * @param kondisi   kondisi alat baru
     * @param jumlah    jumlah unit baru
     * @param updatedBy nama petugas pengubah
     * @param processor processor baru
     * @param ramGb     RAM baru dalam GB
     * @param storage   storage baru
     * @throws IllegalArgumentException jika target null atau data input tidak valid
     */
    public void editKomputer(DataAlatRow target, String nama, String kondisi, int jumlah, String updatedBy,
                             String processor, int ramGb, String storage) {
        if (target == null) {
            throw new IllegalArgumentException("Data alat yang dipilih tidak boleh kosong.");
        }
        validasiDataUmum(nama, kondisi, jumlah, updatedBy);
        validasiSpesifikasiKomputer(processor, ramGb, storage);

        boolean statusSebelumnya = target.getAlat().isTersedia();
        String id = target.getAlat().getIdAlat();
        Alat updated = new Komputer(id, nama.trim(), kondisi.trim(), processor.trim(), ramGb, storage.trim());
        updated.setTersedia(statusSebelumnya);

        target.setAlat(updated);
        target.setJumlah(jumlah);
        target.setUpdatedBy(updatedBy.trim());
    }

    /**
     * Memperbarui data perangkat Proyektor yang sudah ada.
     *
     * @param target          baris data yang akan diperbarui
     * @param nama            nama alat baru
     * @param kondisi         kondisi alat baru
     * @param jumlah          jumlah unit baru
     * @param updatedBy       nama petugas pengubah
     * @param resolusi        resolusi baru
     * @param kecerahanLumens kecerahan baru dalam Lumens
     * @throws IllegalArgumentException jika target null atau data input tidak valid
     */
    public void editProyektor(DataAlatRow target, String nama, String kondisi, int jumlah, String updatedBy,
                              String resolusi, int kecerahanLumens) {
        if (target == null) {
            throw new IllegalArgumentException("Data alat yang dipilih tidak boleh kosong.");
        }
        validasiDataUmum(nama, kondisi, jumlah, updatedBy);
        validasiSpesifikasiProyektor(resolusi, kecerahanLumens);

        boolean statusSebelumnya = target.getAlat().isTersedia();
        String id = target.getAlat().getIdAlat();
        Alat updated = new Proyektor(id, nama.trim(), kondisi.trim(), resolusi.trim(), kecerahanLumens);
        updated.setTersedia(statusSebelumnya);

        target.setAlat(updated);
        target.setJumlah(jumlah);
        target.setUpdatedBy(updatedBy.trim());
    }

    /**
     * Menghapus baris data alat dari daftar inventaris.
     *
     * @param target baris data alat yang akan dihapus
     * @return true jika berhasil dihapus, false jika tidak ditemukan atau null
     */
    public boolean hapusAlat(DataAlatRow target) {
        if (target == null) {
            return false;
        }
        return daftarAlat.remove(target);
    }

    /**
     * Mengubah status ketersediaan alat antara Dipinjam dan Tersedia.
     *
     * @param target baris data alat yang diubah statusnya
     * @return true jika status berubah menjadi Dipinjam, false jika kembali Tersedia
     * @throws IllegalArgumentException jika target null
     */
    public boolean togglePinjam(DataAlatRow target) {
        if (target == null) {
            throw new IllegalArgumentException("Data alat yang dipilih tidak boleh kosong.");
        }
        Alat alat = target.getAlat();
        boolean akanDipinjam = alat.isTersedia();
        alat.setTersedia(!akanDipinjam);
        return akanDipinjam;
    }

    /**
     * Memeriksa apakah sebuah baris data cocok dengan kata kunci pencarian.
     *
     * @param row     baris data alat
     * @param keyword kata kunci pencarian
     * @return true jika cocok atau kata kunci kosong, false jika tidak cocok
     */
    public boolean cocokDenganKataKunci(DataAlatRow row, String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return true;
        }
        String k = keyword.trim().toLowerCase();
        return row.getAlat().getIdAlat().toLowerCase().contains(k)
                || row.getAlat().getNamaAlat().toLowerCase().contains(k)
                || row.getKategori().toLowerCase().contains(k)
                || row.getAlat().getKondisi().toLowerCase().contains(k)
                || row.getSpesifikasi().toLowerCase().contains(k)
                || row.getUpdatedBy().toLowerCase().contains(k);
    }

    private void validasiDataUmum(String nama, String kondisi, int jumlah, String updatedBy) {
        if (isKosong(nama) || isKosong(kondisi) || isKosong(updatedBy)) {
            throw new IllegalArgumentException("Seluruh kolom umum (Nama, Kondisi, Diubah Oleh) wajib diisi!");
        }
        if (jumlah <= 0) {
            throw new IllegalArgumentException("Jumlah unit harus lebih dari 0!");
        }
    }

    private void validasiSpesifikasiKomputer(String processor, int ramGb, String storage) {
        if (isKosong(processor) || isKosong(storage)) {
            throw new IllegalArgumentException("Seluruh kolom spesifikasi Komputer wajib diisi!");
        }
        if (ramGb <= 0) {
            throw new IllegalArgumentException("Kapasitas RAM harus lebih dari 0!");
        }
    }

    private void validasiSpesifikasiProyektor(String resolusi, int kecerahanLumens) {
        if (isKosong(resolusi)) {
            throw new IllegalArgumentException("Seluruh kolom spesifikasi Proyektor wajib diisi!");
        }
        if (kecerahanLumens <= 0) {
            throw new IllegalArgumentException("Kecerahan (Lumens) harus lebih dari 0!");
        }
    }

    private boolean isKosong(String nilai) {
        return nilai == null || nilai.trim().isEmpty();
    }
}
