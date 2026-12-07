package com.pbo.sistemmanajemenlab.controller;

import com.pbo.sistemmanajemenlab.model.JadwalPenggunaan;
import com.pbo.sistemmanajemenlab.model.JadwalPenggunaanModel;
import com.pbo.sistemmanajemenlab.model.Ruangan;
import com.pbo.sistemmanajemenlab.view.JadwalPenggunaanView;
import javafx.collections.transformation.FilteredList;
import javafx.scene.control.Alert;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * Controller MVC untuk pengelolaan jadwal penggunaan laboratorium.
 */
public class JadwalPenggunaanController {

    private static final DateTimeFormatter FORMAT_JAM_INPUT = DateTimeFormatter.ofPattern("H:mm");
    private static final DateTimeFormatter FORMAT_JAM_TAMPIL = DateTimeFormatter.ofPattern("HH:mm");

    private final JadwalPenggunaanModel model;
    private final JadwalPenggunaanView view;
    private final FilteredList<JadwalPenggunaan> data;
    private final Runnable kembali;

    /**
     * Membuat instance {@link JadwalPenggunaanController} dan memasang seluruh event handler.
     *
     * @param model   instance {@link JadwalPenggunaanModel}
     * @param view    instance {@link JadwalPenggunaanView}
     * @param kembali aksi navigasi untuk kembali ke Dashboard
     */
    public JadwalPenggunaanController(JadwalPenggunaanModel model, JadwalPenggunaanView view, Runnable kembali) {
        this.model = model;
        this.view = view;
        this.kembali = kembali;
        this.data = new FilteredList<>(model.getDaftarJadwal(), x -> true);

        view.getTableJadwal().setItems(data);
        view.sesuaikanLebarKolom();
        view.resetForm(model.generateIdJadwal());
        pasangEvent();
    }

    private void pasangEvent() {
        view.getBtnKembaliRuangan().setOnAction(e -> {
            if (kembali != null) {
                kembali.run();
            }
        });
        view.getBtnCari().setOnAction(e -> cari());
        view.getTxtCari().setOnAction(e -> cari());
        view.getBtnResetCari().setOnAction(e -> {
            view.getTxtCari().clear();
            data.setPredicate(x -> true);
        });
        view.getBtnReset().setOnAction(e -> view.resetForm(model.generateIdJadwal()));
        view.getBtnTambah().setOnAction(e -> simpan(null));
        view.getBtnEdit().setOnAction(e -> edit());
        view.getBtnHapus().setOnAction(e -> hapus());
        view.getTableJadwal().getSelectionModel().selectedItemProperty().addListener((o, lama, jadwal) -> {
            if (jadwal != null && view.getBtnEdit().isVisible()) {
                muat(jadwal);
            }
        });
    }

    private void cari() {
        data.setPredicate(j -> model.cocokDenganKataKunci(j, view.getTxtCari().getText()));
    }

    private void muat(JadwalPenggunaan j) {
        view.getTxtId().setText(j.getIdJadwal());
        view.getDpTanggal().setValue(j.getTanggal());
        view.getTxtWaktuMulai().setText(j.getWaktuMulai().format(FORMAT_JAM_TAMPIL));
        view.getTxtDurasi().setText(String.valueOf(j.getDurasiMenit()));
        pilihRuangan(j.getRuangan());
        view.getTxtNamaPeminjam().setText(j.getNamaPeminjam());
        view.getTxtKeterangan().setText(j.getKeterangan());
    }

    private void pilihRuangan(String namaRuangan) {
        for (Ruangan ruangan : view.getCmbRuangan().getItems()) {
            if (ruangan.getNamaRuangan().equalsIgnoreCase(namaRuangan)) {
                view.getCmbRuangan().setValue(ruangan);
                return;
            }
        }
        view.getCmbRuangan().setValue(null);
    }

    private void edit() {
        JadwalPenggunaan selected = view.getTableJadwal().getSelectionModel().getSelectedItem();
        if (selected == null) {
            view.tampilkanAlert(Alert.AlertType.WARNING, "Peringatan", "Pilih jadwal yang ingin diubah.");
            return;
        }
        simpan(selected);
    }

    private void simpan(JadwalPenggunaan target) {
        if (target == null && view.getBtnEdit().isVisible()
                && view.getTableJadwal().getSelectionModel().getSelectedItem() != null) {
            view.tampilkanAlert(Alert.AlertType.WARNING, "Peringatan",
                    "Gunakan tombol Edit untuk mengubah jadwal yang dipilih.");
            return;
        }
        try {
            LocalTime mulai = LocalTime.parse(view.getTxtWaktuMulai().getText().trim(), FORMAT_JAM_INPUT);
            int durasi = Integer.parseInt(view.getTxtDurasi().getText().trim());
            Ruangan ruanganDipilih = view.getCmbRuangan().getValue();
            String namaRuangan = ruanganDipilih == null ? null : ruanganDipilih.getNamaRuangan();

            if (target == null) {
                model.tambahJadwal(view.getDpTanggal().getValue(), mulai, durasi, namaRuangan,
                        view.getTxtNamaPeminjam().getText(), view.getTxtKeterangan().getText());
            } else {
                model.editJadwal(target, view.getDpTanggal().getValue(), mulai, durasi, namaRuangan,
                        view.getTxtNamaPeminjam().getText(), view.getTxtKeterangan().getText());
                view.getTableJadwal().refresh();
            }

            view.sesuaikanLebarKolom();
            view.tampilkanAlert(Alert.AlertType.INFORMATION, "Berhasil",
                    target == null ? "Jadwal berhasil ditambahkan." : "Jadwal berhasil diperbarui.");
            view.resetForm(model.generateIdJadwal());
        } catch (DateTimeParseException e) {
            view.tampilkanAlert(Alert.AlertType.WARNING, "Format waktu",
                    "Masukkan waktu mulai dengan format HH:mm, misalnya 08:00.");
        } catch (NumberFormatException e) {
            view.tampilkanAlert(Alert.AlertType.WARNING, "Format durasi",
                    "Durasi harus berupa angka menit positif.");
        } catch (IllegalArgumentException e) {
            view.tampilkanAlert(Alert.AlertType.WARNING, "Peringatan", e.getMessage());
        }
    }

    private void hapus() {
        JadwalPenggunaan j = view.getTableJadwal().getSelectionModel().getSelectedItem();
        if (j == null) {
            view.tampilkanAlert(Alert.AlertType.WARNING, "Peringatan", "Pilih jadwal yang ingin dihapus.");
            return;
        }
        if (view.tampilkanKonfirmasi("Konfirmasi Hapus", "Hapus jadwal " + j.getIdJadwal() + "?")) {
            model.hapusJadwal(j);
            view.resetForm(model.generateIdJadwal());
        }
    }
}
