package com.pbo.sistemmanajemenlab.controller;

import com.pbo.sistemmanajemenlab.model.LaporanKerusakan;
import com.pbo.sistemmanajemenlab.model.LaporanKerusakanModel;
import com.pbo.sistemmanajemenlab.session.Session;
import com.pbo.sistemmanajemenlab.view.LaporanKerusakanView;

import javafx.collections.transformation.FilteredList;
import javafx.scene.control.Alert;

import java.time.LocalDate;

/**
 * Lapisan Controller pada arsitektur MVC untuk halaman Pengelolaan Laporan Kerusakan.
 * Menghubungkan aksi pengguna pada {@link LaporanKerusakanView} dengan logika bisnis di {@link LaporanKerusakanModel}.
 */
public class LaporanKerusakanController {

    private static final String JUDUL_PERINGATAN = "Peringatan";
    private static final String JUDUL_BERHASIL = "Berhasil";

    private final LaporanKerusakanModel model;
    private final LaporanKerusakanView view;
    private final FilteredList<LaporanKerusakan> filteredData;
    private final Runnable onKembaliKeDataAlat;
    private final Runnable onKeRuanganLab;
    private final Runnable onKeManajemenUser;

    /**
     * Membuat instance {@link LaporanKerusakanController} dan memasang seluruh event handler.
     *
     * @param model               instance {@link LaporanKerusakanModel}
     * @param view                instance {@link LaporanKerusakanView}
     * @param onKembaliKeDataAlat aksi navigasi untuk kembali ke halaman Data Alat (boleh null)
     */
    public LaporanKerusakanController(LaporanKerusakanModel model, LaporanKerusakanView view, Runnable onKembaliKeDataAlat) {
        this(model, view, onKembaliKeDataAlat, null, null);
    }

    /**
     * Membuat instance {@link LaporanKerusakanController} dengan dukungan navigasi ke halaman Data Alat dan Ruangan Lab.
     *
     * @param model               instance {@link LaporanKerusakanModel}
     * @param view                instance {@link LaporanKerusakanView}
     * @param onKembaliKeDataAlat aksi navigasi ke halaman Data Alat (boleh null)
     * @param onKeRuanganLab      aksi navigasi ke halaman Ruangan Lab (boleh null)
     */
    public LaporanKerusakanController(LaporanKerusakanModel model, LaporanKerusakanView view,
                                      Runnable onKembaliKeDataAlat, Runnable onKeRuanganLab) {
        this(model, view, onKembaliKeDataAlat, onKeRuanganLab, null);
    }

    /**
     * Membuat instance {@link LaporanKerusakanController} dengan dukungan navigasi ke seluruh modul utama.
     *
     * @param model               instance {@link LaporanKerusakanModel}
     * @param view                instance {@link LaporanKerusakanView}
     * @param onKembaliKeDataAlat aksi navigasi ke halaman Data Alat (boleh null)
     * @param onKeRuanganLab      aksi navigasi ke halaman Ruangan Lab (boleh null)
     * @param onKeManajemenUser   aksi navigasi ke halaman Manajemen Pengguna (boleh null)
     */
    public LaporanKerusakanController(LaporanKerusakanModel model, LaporanKerusakanView view,
                                      Runnable onKembaliKeDataAlat, Runnable onKeRuanganLab, Runnable onKeManajemenUser) {
        this.model = model;
        this.view = view;
        this.onKembaliKeDataAlat = onKembaliKeDataAlat;
        this.onKeRuanganLab = onKeRuanganLab;
        this.onKeManajemenUser = onKeManajemenUser;
        this.filteredData = new FilteredList<>(model.getDaftarLaporan(), p -> true);

        inisialisasiTampilan();
        pasangEventHandlers();
    }

    private void inisialisasiTampilan() {
        view.getTableLaporan().setItems(filteredData);
        view.getTxtIdLaporan().setText(model.generateIdLaporan());
        view.getTxtUpdatedBy().setText(ambilRoleAktif());
        view.sesuaikanLebarKolom();
    }

    private void pasangEventHandlers() {
        view.getBtnKembaliDataAlat().setOnAction(e -> {
            if (onKembaliKeDataAlat != null) {
                onKembaliKeDataAlat.run();
            }
        });

        view.getTableLaporan().getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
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

        view.getBtnReset().setOnAction(e -> resetFormOtomatis());
        view.getBtnTambah().setOnAction(e -> tanganiTambah());
        view.getBtnEdit().setOnAction(e -> tanganiEdit());
        view.getBtnHapus().setOnAction(e -> tanganiHapus());

        Runnable aksiEnterForm = () -> {
            if (view.getBtnEdit().isVisible() && view.getTableLaporan().getSelectionModel().getSelectedItem() != null) {
                view.getBtnEdit().fire();
            } else {
                view.getBtnTambah().fire();
            }
        };
        view.getTxtNamaAlat().setOnAction(e -> aksiEnterForm.run());
        view.getTxtKeterangan().setOnAction(e -> aksiEnterForm.run());
        view.getTxtUpdatedBy().setOnAction(e -> aksiEnterForm.run());
    }

    private void muatDataKeForm(LaporanKerusakan laporan) {
        view.getTxtIdLaporan().setText(laporan.getIdLaporan());
        view.getTxtNamaAlat().setText(laporan.getNamaAlat());
        view.getDpTanggal().setValue(laporan.getTanggal());
        view.getTxtKeterangan().setText(laporan.getKeterangan());
        view.getTxtUpdatedBy().setText(laporan.getUpdatedBy());
    }

    private void jalankanPencarian() {
        String keyword = view.getTxtCari().getText();
        filteredData.setPredicate(laporan -> model.cocokDenganKataKunci(laporan, keyword));
    }

    private void tanganiTambah() {
        String namaAlat = view.getTxtNamaAlat().getText();
        LocalDate tanggal = view.getDpTanggal().getValue();
        String keterangan = view.getTxtKeterangan().getText();
        String updatedBy = ambilRoleAktif();
        view.getTxtUpdatedBy().setText(updatedBy);

        try {
            LaporanKerusakan baru = model.tambahLaporan(namaAlat, tanggal, keterangan, updatedBy);
            view.sesuaikanLebarKolom();
            view.tampilkanAlert(Alert.AlertType.INFORMATION, JUDUL_BERHASIL,
                    "Laporan kerusakan '" + baru.getIdLaporan() + "' berhasil ditambahkan!");
            resetFormOtomatis();
        } catch (IllegalArgumentException ex) {
            view.tampilkanAlert(Alert.AlertType.WARNING, JUDUL_PERINGATAN, ex.getMessage());
        }
    }

    private void tanganiEdit() {
        LaporanKerusakan selected = view.getTableLaporan().getSelectionModel().getSelectedItem();
        if (selected == null) {
            view.tampilkanAlert(Alert.AlertType.WARNING, JUDUL_PERINGATAN,
                    "Pilih terlebih dahulu baris laporan kerusakan di tabel yang ingin diubah!");
            return;
        }

        String namaAlat = view.getTxtNamaAlat().getText();
        LocalDate tanggal = view.getDpTanggal().getValue();
        String keterangan = view.getTxtKeterangan().getText();
        String updatedBy = ambilRoleAktif();
        view.getTxtUpdatedBy().setText(updatedBy);

        try {
            model.editLaporan(selected, namaAlat, tanggal, keterangan, updatedBy);
            view.getTableLaporan().refresh();
            view.sesuaikanLebarKolom();
            view.tampilkanAlert(Alert.AlertType.INFORMATION, JUDUL_BERHASIL,
                    "Laporan kerusakan '" + selected.getIdLaporan() + "' berhasil diperbarui!");
            resetFormOtomatis();
        } catch (IllegalArgumentException ex) {
            view.tampilkanAlert(Alert.AlertType.WARNING, JUDUL_PERINGATAN, ex.getMessage());
        }
    }

    private void tanganiHapus() {
        LaporanKerusakan selected = view.getTableLaporan().getSelectionModel().getSelectedItem();
        if (selected == null) {
            view.tampilkanAlert(Alert.AlertType.WARNING, JUDUL_PERINGATAN,
                    "Pilih terlebih dahulu baris laporan kerusakan di tabel yang ingin dihapus!");
            return;
        }

        boolean dikonfirmasi = view.tampilkanKonfirmasi("Konfirmasi Hapus",
                "Yakin ingin menghapus laporan kerusakan '" + selected.getIdLaporan() + "' (" + selected.getNamaAlat() + ")?");
        if (dikonfirmasi) {
            model.hapusLaporan(selected);
            resetFormOtomatis();
            view.tampilkanAlert(Alert.AlertType.INFORMATION, JUDUL_BERHASIL, "Laporan kerusakan berhasil dihapus!");
        }
    }

    private void resetFormOtomatis() {
        view.resetForm(model.generateIdLaporan());
        view.getTxtUpdatedBy().setText(ambilRoleAktif());
    }

    private String ambilRoleAktif() {
        String role = Session.getRole();
        return (role != null && !role.trim().isEmpty()) ? role : "Admin";
    }
}
