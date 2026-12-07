package com.pbo.sistemmanajemenlab.controller;

import com.pbo.sistemmanajemenlab.model.Ruangan;
import com.pbo.sistemmanajemenlab.model.RuanganModel;
import com.pbo.sistemmanajemenlab.view.RuanganView;

import javafx.collections.transformation.FilteredList;
import javafx.scene.control.Alert;

import java.time.LocalDate;

/**
 * Lapisan Controller pada arsitektur MVC untuk halaman Pengelolaan Data Ruangan Laboratorium.
 * Menghubungkan interaksi pengguna pada {@link RuanganView} dengan logika bisnis di {@link RuanganModel}.
 */
public class RuanganController {

    private static final String JUDUL_PERINGATAN = "Peringatan";
    private static final String JUDUL_BERHASIL = "Berhasil";
    private static final String JUDUL_ERROR_FORMAT = "Kesalahan Format";

    private final RuanganModel model;
    private final RuanganView view;
    private final FilteredList<Ruangan> filteredData;
    private final Runnable onKeDataAlat;
    private final Runnable onKeLaporanKerusakan;
    private final Runnable onKeJadwalPenggunaan;

    /**
     * Membuat instance {@link RuanganController} dan memasang seluruh event handler.
     *
     * @param model                instance {@link RuanganModel}
     * @param view                 instance {@link RuanganView}
     * @param onKeDataAlat         aksi navigasi ke halaman Data Alat (boleh null)
     * @param onKeLaporanKerusakan aksi navigasi ke halaman Laporan Kerusakan (boleh null)
     */
    public RuanganController(RuanganModel model, RuanganView view,
                             Runnable onKeDataAlat, Runnable onKeLaporanKerusakan) {
        this(model, view, onKeDataAlat, onKeLaporanKerusakan, null);
    }

    /** Membuat controller ruangan dengan dukungan navigasi ke halaman jadwal penggunaan. */
    public RuanganController(RuanganModel model, RuanganView view,
                             Runnable onKeDataAlat, Runnable onKeLaporanKerusakan,
                             Runnable onKeJadwalPenggunaan) {
        this.model = model;
        this.view = view;
        this.onKeDataAlat = onKeDataAlat;
        this.onKeLaporanKerusakan = onKeLaporanKerusakan;
        this.onKeJadwalPenggunaan = onKeJadwalPenggunaan;
        this.filteredData = new FilteredList<>(model.getDaftarRuangan(), p -> true);

        inisialisasiTampilan();
        pasangEventHandlers();
    }

    private void inisialisasiTampilan() {
        view.getTableRuangan().setItems(filteredData);
        view.getTxtIdRuangan().setText(model.generateIdRuangan());
        view.sesuaikanLebarKolom();
    }

    private void pasangEventHandlers() {
        view.getBtnKeDataAlat().setOnAction(e -> {
            if (onKeDataAlat != null) {
                onKeDataAlat.run();
            }
        });
        view.getBtnKeLaporanKerusakan().setOnAction(e -> {
            if (onKeLaporanKerusakan != null) {
                onKeLaporanKerusakan.run();
            }
        });
        view.getBtnKeJadwalPenggunaan().setOnAction(e -> {
            if (onKeJadwalPenggunaan != null) {
                onKeJadwalPenggunaan.run();
            }
        });

        view.getTableRuangan().getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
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

        view.getBtnCekStatus().setOnAction(e -> tanganiCekStatusTanggal());
        view.getBtnReset().setOnAction(e -> view.resetForm(model.generateIdRuangan()));
        view.getBtnTambah().setOnAction(e -> tanganiSimpanAtauEdit(null));
        view.getBtnEdit().setOnAction(e -> tanganiEdit());
        view.getBtnHapus().setOnAction(e -> tanganiHapus());

        Runnable aksiEnterForm = () -> {
            if (view.getTableRuangan().getSelectionModel().getSelectedItem() != null) {
                view.getBtnEdit().fire();
            } else {
                view.getBtnTambah().fire();
            }
        };
        view.getTxtNamaRuangan().setOnAction(e -> aksiEnterForm.run());
        view.getTxtKapasitas().setOnAction(e -> aksiEnterForm.run());
    }

    private void muatDataKeForm(Ruangan ruangan) {
        view.getTxtIdRuangan().setText(ruangan.getIdRuangan());
        view.getTxtNamaRuangan().setText(ruangan.getNamaRuangan());
        view.getTxtKapasitas().setText(String.valueOf(ruangan.getKapasitas()));
        view.getCmbKeterangan().setValue(ruangan.getKeterangan());
        view.getCmbStatus().setValue(ruangan.getStatus());
        view.getDpMulaiPerbaikan().setValue(ruangan.getTanggalMulaiPerbaikan());
    }

    private void jalankanPencarian() {
        String keyword = view.getTxtCari().getText();
        filteredData.setPredicate(ruangan -> model.cocokDenganKataKunci(ruangan, keyword));
    }

    private void tanganiCekStatusTanggal() {
        LocalDate tanggalDipilih = view.getDpCekTanggal().getValue();
        try {
            model.perbaruiStatusBerdasarkanTanggal(tanggalDipilih);
            view.getTableRuangan().refresh();
            view.sesuaikanLebarKolom();
            view.tampilkanAlert(Alert.AlertType.INFORMATION, "Status Diperbarui",
                    "Status seluruh ruangan berhasil diperiksa untuk tanggal " + tanggalDipilih + ".");
        } catch (IllegalArgumentException ex) {
            view.tampilkanAlert(Alert.AlertType.WARNING, JUDUL_PERINGATAN, ex.getMessage());
        }
    }

    private void tanganiEdit() {
        Ruangan selected = view.getTableRuangan().getSelectionModel().getSelectedItem();
        if (selected == null) {
            view.tampilkanAlert(Alert.AlertType.WARNING, JUDUL_PERINGATAN,
                    "Pilih terlebih dahulu baris ruangan di tabel yang ingin diubah!");
            return;
        }
        tanganiSimpanAtauEdit(selected);
    }

    private void tanganiSimpanAtauEdit(Ruangan targetEdit) {
        String namaRuangan = view.getTxtNamaRuangan().getText().trim();
        String strKapasitas = view.getTxtKapasitas().getText().trim();
        String keterangan = view.getCmbKeterangan().getValue();
        String status = view.getCmbStatus().getValue();
        LocalDate tglPerbaikan = view.getDpMulaiPerbaikan().getValue();

        if (namaRuangan.isEmpty() || strKapasitas.isEmpty() || keterangan == null || status == null) {
            view.tampilkanAlert(Alert.AlertType.WARNING, JUDUL_PERINGATAN,
                    "Seluruh kolom wajib (Nama Ruangan, Kapasitas, Keterangan, Status) harus diisi!");
            return;
        }

        Integer kapasitas = parseAngkaPositif(strKapasitas);
        if (kapasitas == null) {
            return;
        }

        try {
            String pesanSukses;
            if (targetEdit == null) {
                Ruangan baru = model.tambahRuangan(namaRuangan, kapasitas, keterangan, status, tglPerbaikan);
                pesanSukses = "Data ruangan '" + baru.getNamaRuangan() + "' (" + baru.getIdRuangan() + ") berhasil ditambahkan!";
            } else {
                model.editRuangan(targetEdit, namaRuangan, kapasitas, keterangan, status, tglPerbaikan);
                view.getTableRuangan().refresh();
                pesanSukses = "Data ruangan '" + targetEdit.getIdRuangan() + "' berhasil diperbarui!";
            }

            view.sesuaikanLebarKolom();
            view.tampilkanAlert(Alert.AlertType.INFORMATION, JUDUL_BERHASIL, pesanSukses);
            view.resetForm(model.generateIdRuangan());
        } catch (IllegalArgumentException ex) {
            view.tampilkanAlert(Alert.AlertType.WARNING, JUDUL_PERINGATAN, ex.getMessage());
        }
    }

    private void tanganiHapus() {
        Ruangan selected = view.getTableRuangan().getSelectionModel().getSelectedItem();
        if (selected == null) {
            view.tampilkanAlert(Alert.AlertType.WARNING, JUDUL_PERINGATAN,
                    "Pilih terlebih dahulu baris ruangan di tabel yang ingin dihapus!");
            return;
        }

        boolean dikonfirmasi = view.tampilkanKonfirmasi("Konfirmasi Hapus",
                "Yakin ingin menghapus ruangan '" + selected.getNamaRuangan() + "' (" + selected.getIdRuangan() + ")?");
        if (dikonfirmasi) {
            model.hapusRuangan(selected);
            view.resetForm(model.generateIdRuangan());
            view.tampilkanAlert(Alert.AlertType.INFORMATION, JUDUL_BERHASIL, "Data ruangan berhasil dihapus!");
        }
    }

    private Integer parseAngkaPositif(String input) {
        try {
            int nilai = Integer.parseInt(input);
            if (nilai <= 0) {
                view.tampilkanAlert(Alert.AlertType.WARNING, JUDUL_PERINGATAN, "Kapasitas harus lebih dari 0!");
                return null;
            }
            return nilai;
        } catch (NumberFormatException ex) {
            view.tampilkanAlert(Alert.AlertType.ERROR, JUDUL_ERROR_FORMAT,
                    "Format Kapasitas harus berupa angka bulat positif!");
            return null;
        }
    }
}
