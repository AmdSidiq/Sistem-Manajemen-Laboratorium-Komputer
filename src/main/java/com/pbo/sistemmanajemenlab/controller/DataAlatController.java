package com.pbo.sistemmanajemenlab.controller;

import com.pbo.sistemmanajemenlab.model.Alat;
import com.pbo.sistemmanajemenlab.model.DataAlatRow;
import com.pbo.sistemmanajemenlab.model.InventarisModel;
import com.pbo.sistemmanajemenlab.model.Komputer;
import com.pbo.sistemmanajemenlab.model.Proyektor;
import com.pbo.sistemmanajemenlab.view.DataAlatView;

import javafx.collections.transformation.FilteredList;
import javafx.scene.control.Alert;

/**
 * Lapisan Controller pada arsitektur MVC untuk Sistem Manajemen Laboratorium Komputer.
 * Menghubungkan interaksi pengguna pada {@link DataAlatView} dengan pemrosesan data di {@link InventarisModel}.
 */
public class DataAlatController {

    private final InventarisModel model;
    private final DataAlatView view;
    private final FilteredList<DataAlatRow> filteredData;

    /**
     * Membuat instance {@link DataAlatController}, memuat data ke tabel, dan memasang seluruh event handler.
     *
     * @param model instance {@link InventarisModel} yang mengelola data inventaris
     * @param view  instance {@link DataAlatView} yang menampilkan antarmuka pengguna
     */
    public DataAlatController(InventarisModel model, DataAlatView view) {
        this.model = model;
        this.view = view;
        this.filteredData = new FilteredList<>(model.getDaftarAlat(), p -> true);

        inisialisasiTabel();
        pasangEventHandlers();
    }

    private void inisialisasiTabel() {
        view.getTableAlat().setItems(filteredData);
        view.sesuaikanLebarKolom();
    }

    private void pasangEventHandlers() {
        view.getCmbKategori().setOnAction(e -> tanganiPerubahanKategori());
        view.getTableAlat().getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            if (newSel != null) {
                muatDataKeForm(newSel);
            }
        });

        view.getBtnCari().setOnAction(e -> jalankanPencarian());
        view.getTxtCari().setOnAction(e -> jalankanPencarian());
        view.getBtnResetCari().setOnAction(e -> {
            view.getTxtCari().clear();
            filteredData.setPredicate(p -> true);
        });

        view.getBtnReset().setOnAction(e -> view.resetForm());
        view.getBtnTambah().setOnAction(e -> tanganiTambah());
        view.getBtnEdit().setOnAction(e -> tanganiEdit());
        view.getBtnHapus().setOnAction(e -> tanganiHapus());
        view.getBtnTogglePinjam().setOnAction(e -> tanganiTogglePinjam());

        view.getTxtNama().setOnAction(e -> view.getBtnTambah().fire());
        view.getTxtUpdatedBy().setOnAction(e -> {
            if (view.getTableAlat().getSelectionModel().getSelectedItem() != null) {
                view.getBtnEdit().fire();
            } else {
                view.getBtnTambah().fire();
            }
        });
    }

    private void tanganiPerubahanKategori() {
        String selected = view.getCmbKategori().getValue();
        view.aturVisibilitasSpesifikasi(selected);

        if (selected != null && view.getTableAlat().getSelectionModel().getSelectedItem() == null) {
            view.getTxtId().setText(model.generateIdAlat(selected));
        }
    }

    private void muatDataKeForm(DataAlatRow row) {
        Alat alat = row.getAlat();
        view.getTxtId().setText(alat.getIdAlat());
        view.getTxtId().setDisable(true);
        view.getTxtNama().setText(alat.getNamaAlat());
        view.getCmbKondisi().setValue(alat.getKondisi());
        view.getTxtJumlah().setText(String.valueOf(row.getJumlah()));
        view.getTxtUpdatedBy().setText(row.getUpdatedBy());

        if (alat instanceof Komputer) {
            Komputer k = (Komputer) alat;
            view.getCmbKategori().setValue(InventarisModel.KATEGORI_KOMPUTER);
            view.aturVisibilitasSpesifikasi(InventarisModel.KATEGORI_KOMPUTER);
            view.getTxtProcessor().setText(k.getProcessor());
            view.getTxtRam().setText(String.valueOf(k.getRamGb()));
            view.getTxtStorage().setText(k.getStorage());
        } else if (alat instanceof Proyektor) {
            Proyektor p = (Proyektor) alat;
            view.getCmbKategori().setValue(InventarisModel.KATEGORI_PROYEKTOR);
            view.aturVisibilitasSpesifikasi(InventarisModel.KATEGORI_PROYEKTOR);
            view.getTxtResolusi().setText(p.getResolusi());
            view.getTxtLumens().setText(String.valueOf(p.getKecerahanLumens()));
        }
    }

    private void jalankanPencarian() {
        String keyword = view.getTxtCari().getText();
        filteredData.setPredicate(row -> model.cocokDenganKataKunci(row, keyword));
    }

    private void tanganiTambah() {
        String kategori = view.getCmbKategori().getValue();
        String nama = view.getTxtNama().getText().trim();
        String kondisi = view.getCmbKondisi().getValue();
        String strJumlah = view.getTxtJumlah().getText().trim();
        String updatedBy = view.getTxtUpdatedBy().getText().trim();

        if (kategori == null || nama.isEmpty() || kondisi == null || strJumlah.isEmpty() || updatedBy.isEmpty()) {
            view.tampilkanAlert(Alert.AlertType.WARNING, "Peringatan",
                    "Seluruh kolom umum (Kategori, Nama, Kondisi, Jumlah, Diubah Oleh) wajib diisi!");
            return;
        }

        Integer jumlah = parseAngkaPositif(strJumlah, "Jumlah");
        if (jumlah == null) {
            return;
        }

        try {
            if (InventarisModel.KATEGORI_KOMPUTER.equals(kategori)) {
                simpanKomputerBaru(nama, kondisi, jumlah, updatedBy);
            } else if (InventarisModel.KATEGORI_PROYEKTOR.equals(kategori)) {
                simpanProyektorBaru(nama, kondisi, jumlah, updatedBy);
            }
        } catch (IllegalArgumentException ex) {
            view.tampilkanAlert(Alert.AlertType.WARNING, "Peringatan", ex.getMessage());
        }
    }

    private void simpanKomputerBaru(String nama, String kondisi, int jumlah, String updatedBy) {
        String processor = view.getTxtProcessor().getText().trim();
        String strRam = view.getTxtRam().getText().trim();
        String storage = view.getTxtStorage().getText().trim();

        if (processor.isEmpty() || strRam.isEmpty() || storage.isEmpty()) {
            view.tampilkanAlert(Alert.AlertType.WARNING, "Peringatan", "Seluruh kolom spesifikasi Komputer wajib diisi!");
            return;
        }

        Integer ram = parseAngkaPositif(strRam, "RAM");
        if (ram == null) {
            return;
        }

        DataAlatRow baru = model.tambahKomputer(nama, kondisi, jumlah, updatedBy, processor, ram, storage);
        view.sesuaikanLebarKolom();
        view.tampilkanAlert(Alert.AlertType.INFORMATION, "Berhasil",
                "Data Komputer '" + baru.getAlat().getNamaAlat() + "' (" + baru.getAlat().getIdAlat() + ") berhasil ditambahkan!");
        view.resetForm();
    }

    private void simpanProyektorBaru(String nama, String kondisi, int jumlah, String updatedBy) {
        String resolusi = view.getTxtResolusi().getText().trim();
        String strLumens = view.getTxtLumens().getText().trim();

        if (resolusi.isEmpty() || strLumens.isEmpty()) {
            view.tampilkanAlert(Alert.AlertType.WARNING, "Peringatan", "Seluruh kolom spesifikasi Proyektor wajib diisi!");
            return;
        }

        Integer lumens = parseAngkaPositif(strLumens, "Lumens");
        if (lumens == null) {
            return;
        }

        DataAlatRow baru = model.tambahProyektor(nama, kondisi, jumlah, updatedBy, resolusi, lumens);
        view.sesuaikanLebarKolom();
        view.tampilkanAlert(Alert.AlertType.INFORMATION, "Berhasil",
                "Data Proyektor '" + baru.getAlat().getNamaAlat() + "' (" + baru.getAlat().getIdAlat() + ") berhasil ditambahkan!");
        view.resetForm();
    }

    private void tanganiEdit() {
        DataAlatRow selected = view.getTableAlat().getSelectionModel().getSelectedItem();
        if (selected == null) {
            view.tampilkanAlert(Alert.AlertType.WARNING, "Peringatan",
                    "Pilih terlebih dahulu baris data alat di tabel yang ingin diubah!");
            return;
        }

        String kategori = view.getCmbKategori().getValue();
        String nama = view.getTxtNama().getText().trim();
        String kondisi = view.getCmbKondisi().getValue();
        String strJumlah = view.getTxtJumlah().getText().trim();
        String updatedBy = view.getTxtUpdatedBy().getText().trim();

        if (kategori == null || nama.isEmpty() || kondisi == null || strJumlah.isEmpty() || updatedBy.isEmpty()) {
            view.tampilkanAlert(Alert.AlertType.WARNING, "Peringatan", "Seluruh kolom umum wajib diisi!");
            return;
        }

        Integer jumlah = parseAngkaPositif(strJumlah, "Jumlah");
        if (jumlah == null) {
            return;
        }

        try {
            if (InventarisModel.KATEGORI_KOMPUTER.equals(kategori)) {
                perbaruiKomputer(selected, nama, kondisi, jumlah, updatedBy);
            } else if (InventarisModel.KATEGORI_PROYEKTOR.equals(kategori)) {
                perbaruiProyektor(selected, nama, kondisi, jumlah, updatedBy);
            }
        } catch (IllegalArgumentException ex) {
            view.tampilkanAlert(Alert.AlertType.WARNING, "Peringatan", ex.getMessage());
        }
    }

    private void perbaruiKomputer(DataAlatRow selected, String nama, String kondisi, int jumlah, String updatedBy) {
        String processor = view.getTxtProcessor().getText().trim();
        String strRam = view.getTxtRam().getText().trim();
        String storage = view.getTxtStorage().getText().trim();

        if (processor.isEmpty() || strRam.isEmpty() || storage.isEmpty()) {
            view.tampilkanAlert(Alert.AlertType.WARNING, "Peringatan", "Seluruh kolom spesifikasi Komputer wajib diisi!");
            return;
        }

        Integer ram = parseAngkaPositif(strRam, "RAM");
        if (ram == null) {
            return;
        }

        model.editKomputer(selected, nama, kondisi, jumlah, updatedBy, processor, ram, storage);
        view.getTableAlat().refresh();
        view.sesuaikanLebarKolom();
        view.tampilkanAlert(Alert.AlertType.INFORMATION, "Berhasil",
                "Data alat '" + selected.getAlat().getIdAlat() + "' berhasil diperbarui!");
        view.resetForm();
    }

    private void perbaruiProyektor(DataAlatRow selected, String nama, String kondisi, int jumlah, String updatedBy) {
        String resolusi = view.getTxtResolusi().getText().trim();
        String strLumens = view.getTxtLumens().getText().trim();

        if (resolusi.isEmpty() || strLumens.isEmpty()) {
            view.tampilkanAlert(Alert.AlertType.WARNING, "Peringatan", "Seluruh kolom spesifikasi Proyektor wajib diisi!");
            return;
        }

        Integer lumens = parseAngkaPositif(strLumens, "Lumens");
        if (lumens == null) {
            return;
        }

        model.editProyektor(selected, nama, kondisi, jumlah, updatedBy, resolusi, lumens);
        view.getTableAlat().refresh();
        view.sesuaikanLebarKolom();
        view.tampilkanAlert(Alert.AlertType.INFORMATION, "Berhasil",
                "Data alat '" + selected.getAlat().getIdAlat() + "' berhasil diperbarui!");
        view.resetForm();
    }

    private void tanganiHapus() {
        DataAlatRow selected = view.getTableAlat().getSelectionModel().getSelectedItem();
        if (selected == null) {
            view.tampilkanAlert(Alert.AlertType.WARNING, "Peringatan",
                    "Pilih terlebih dahulu baris data alat di tabel yang ingin dihapus!");
            return;
        }

        boolean dikonfirmasi = view.tampilkanKonfirmasi("Konfirmasi Hapus",
                "Yakin ingin menghapus alat '" + selected.getAlat().getNamaAlat() + "' (" + selected.getAlat().getIdAlat() + ")?");
        if (dikonfirmasi) {
            model.hapusAlat(selected);
            view.resetForm();
            view.tampilkanAlert(Alert.AlertType.INFORMATION, "Berhasil", "Data alat berhasil dihapus!");
        }
    }

    private void tanganiTogglePinjam() {
        DataAlatRow selected = view.getTableAlat().getSelectionModel().getSelectedItem();
        if (selected == null) {
            view.tampilkanAlert(Alert.AlertType.WARNING, "Peringatan", "Pilih baris alat di tabel terlebih dahulu!");
            return;
        }

        boolean dipinjam = model.togglePinjam(selected);
        view.getTableAlat().refresh();
        if (dipinjam) {
            view.tampilkanAlert(Alert.AlertType.INFORMATION, "Peminjaman Berhasil",
                    "Alat '" + selected.getAlat().getNamaAlat() + "' berhasil dipinjam!");
        } else {
            view.tampilkanAlert(Alert.AlertType.INFORMATION, "Pengembalian Berhasil",
                    "Alat '" + selected.getAlat().getNamaAlat() + "' telah dikembalikan ke lab!");
        }
    }

    private Integer parseAngkaPositif(String input, String namaField) {
        try {
            int nilai = Integer.parseInt(input);
            if (nilai <= 0) {
                view.tampilkanAlert(Alert.AlertType.WARNING, "Peringatan", namaField + " harus lebih dari 0!");
                return null;
            }
            return nilai;
        } catch (NumberFormatException ex) {
            view.tampilkanAlert(Alert.AlertType.ERROR, "Kesalahan Format",
                    "Format " + namaField + " harus berupa angka bulat positif!");
            return null;
        }
    }
}
