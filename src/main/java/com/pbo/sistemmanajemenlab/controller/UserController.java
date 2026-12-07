package com.pbo.sistemmanajemenlab.controller;

import com.pbo.sistemmanajemenlab.model.User;
import com.pbo.sistemmanajemenlab.model.UserModel;
import com.pbo.sistemmanajemenlab.view.UserView;

import javafx.collections.transformation.FilteredList;
import javafx.scene.control.Alert;

/**
 * Lapisan Controller pada arsitektur MVC untuk halaman Manajemen Pengguna (User Management).
 * Menghubungkan interaksi pengguna pada {@link UserView} dengan logika bisnis di {@link UserModel}.
 */
public class UserController {

    private static final String JUDUL_PERINGATAN = "Peringatan";
    private static final String JUDUL_BERHASIL = "Berhasil";

    private final UserModel model;
    private final UserView view;
    private final FilteredList<User> filteredData;
    private final Runnable onKeDataAlat;
    private final Runnable onKeLaporanKerusakan;
    private final Runnable onKeRuanganLab;

    /**
     * Membuat instance {@link UserController} dan memasang seluruh event handler.
     *
     * @param model                instance {@link UserModel}
     * @param view                 instance {@link UserView}
     * @param onKeDataAlat         aksi navigasi ke halaman Data Alat (boleh null)
     * @param onKeLaporanKerusakan aksi navigasi ke halaman Laporan Kerusakan (boleh null)
     * @param onKeRuanganLab       aksi navigasi ke halaman Ruangan Lab (boleh null)
     */
    public UserController(UserModel model, UserView view,
                          Runnable onKeDataAlat, Runnable onKeLaporanKerusakan, Runnable onKeRuanganLab) {
        this.model = model;
        this.view = view;
        this.onKeDataAlat = onKeDataAlat;
        this.onKeLaporanKerusakan = onKeLaporanKerusakan;
        this.onKeRuanganLab = onKeRuanganLab;
        this.filteredData = new FilteredList<>(model.getDaftarUser(), p -> true);

        inisialisasiTampilan();
        pasangEventHandlers();
    }

    private void inisialisasiTampilan() {
        view.getTableUser().setItems(filteredData);
        view.getTxtIdUser().setText(model.generateIdUser());
        view.sesuaikanLebarKolom();
    }

    private void pasangEventHandlers() {
        view.getBtnKeDataAlat().setOnAction(e -> jalankanNavigasi(onKeDataAlat));
        view.getBtnKeLaporanKerusakan().setOnAction(e -> jalankanNavigasi(onKeLaporanKerusakan));
        view.getBtnKeRuanganLab().setOnAction(e -> jalankanNavigasi(onKeRuanganLab));

        view.getTableUser().getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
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

        view.getBtnReset().setOnAction(e -> view.resetForm(model.generateIdUser()));
        view.getBtnTambah().setOnAction(e -> tanganiSimpanAtauEdit(null));
        view.getBtnEdit().setOnAction(e -> tanganiEdit());
        view.getBtnHapus().setOnAction(e -> tanganiHapus());

        Runnable aksiEnterForm = () -> {
            if (view.getTableUser().getSelectionModel().getSelectedItem() != null) {
                view.getBtnEdit().fire();
            } else {
                view.getBtnTambah().fire();
            }
        };
        view.getTxtUsername().setOnAction(e -> aksiEnterForm.run());
        view.getTxtPassword().setOnAction(e -> aksiEnterForm.run());
    }

    private void jalankanNavigasi(Runnable aksi) {
        if (aksi != null) {
            aksi.run();
        }
    }

    private void muatDataKeForm(User user) {
        view.getTxtIdUser().setText(user.getIdUser());
        view.getTxtUsername().setText(user.getUsername());
        view.getTxtPassword().setText(user.getPassword());
        view.getCmbRole().setValue(user.getRole());
    }

    private void jalankanPencarian() {
        String keyword = view.getTxtCari().getText();
        filteredData.setPredicate(user -> model.cocokDenganKataKunci(user, keyword));
    }

    private void tanganiEdit() {
        User selected = view.getTableUser().getSelectionModel().getSelectedItem();
        if (selected == null) {
            view.tampilkanAlert(Alert.AlertType.WARNING, JUDUL_PERINGATAN,
                    "Pilih terlebih dahulu baris akun pengguna di tabel yang ingin diubah!");
            return;
        }
        tanganiSimpanAtauEdit(selected);
    }

    private void tanganiSimpanAtauEdit(User targetEdit) {
        String username = view.getTxtUsername().getText();
        String password = view.getTxtPassword().getText();
        String role = view.getCmbRole().getValue();

        try {
            String pesanSukses;
            if (targetEdit == null) {
                User baru = model.tambahUser(username, password, role);
                pesanSukses = "Akun pengguna '" + baru.getUsername() + "' (" + baru.getIdUser() + ") berhasil ditambahkan!";
            } else {
                model.editUser(targetEdit, username, password, role);
                view.getTableUser().refresh();
                pesanSukses = "Data pengguna '" + targetEdit.getIdUser() + "' berhasil diperbarui!";
            }

            view.sesuaikanLebarKolom();
            view.tampilkanAlert(Alert.AlertType.INFORMATION, JUDUL_BERHASIL, pesanSukses);
            view.resetForm(model.generateIdUser());
        } catch (IllegalArgumentException ex) {
            view.tampilkanAlert(Alert.AlertType.WARNING, JUDUL_PERINGATAN, ex.getMessage());
        }
    }

    private void tanganiHapus() {
        User selected = view.getTableUser().getSelectionModel().getSelectedItem();
        if (selected == null) {
            view.tampilkanAlert(Alert.AlertType.WARNING, JUDUL_PERINGATAN,
                    "Pilih terlebih dahulu baris akun pengguna di tabel yang ingin dihapus!");
            return;
        }

        boolean dikonfirmasi = view.tampilkanKonfirmasi("Konfirmasi Hapus",
                "Yakin ingin menghapus akun '" + selected.getUsername() + "' (" + selected.getIdUser() + ")?");
        if (dikonfirmasi) {
            model.hapusUser(selected);
            view.resetForm(model.generateIdUser());
            view.tampilkanAlert(Alert.AlertType.INFORMATION, JUDUL_BERHASIL, "Akun pengguna berhasil dihapus!");
        }
    }
}
