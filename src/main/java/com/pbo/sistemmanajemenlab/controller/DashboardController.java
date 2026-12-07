package com.pbo.sistemmanajemenlab.controller;

import com.pbo.sistemmanajemenlab.session.Session;
import com.pbo.sistemmanajemenlab.view.DashboardView;

/**
 * Lapisan Controller pada arsitektur MVC untuk halaman Dashboard.
 * Mengatur tampilan sapaan, pembatasan menu berdasarkan role di {@link Session},
 * navigasi ke setiap modul, dan aksi Logout.
 */
public class DashboardController {

    private final DashboardView view;
    private final Runnable onKeDataAlat;
    private final Runnable onKeLaporanKerusakan;
    private final Runnable onKePenggunaanLab;
    private final Runnable onKeRuanganLab;
    private final Runnable onKeManajemenUser;
    private final Runnable onLogout;

    /**
     * Membuat instance {@link DashboardController} dengan aksi navigasi untuk seluruh modul dan logout.
     *
     * @param view                 instance {@link DashboardView}
     * @param onKeDataAlat         aksi navigasi ke halaman Data Alat
     * @param onKeLaporanKerusakan aksi navigasi ke halaman Laporan Kerusakan
     * @param onKePenggunaanLab    aksi navigasi ke halaman Penggunaan & Jadwal Lab
     * @param onKeRuanganLab       aksi navigasi ke halaman Ruangan Lab
     * @param onKeManajemenUser    aksi navigasi ke halaman Manajemen User
     * @param onLogout             aksi saat tombol Logout ditekan
     */
    public DashboardController(DashboardView view,
                               Runnable onKeDataAlat,
                               Runnable onKeLaporanKerusakan,
                               Runnable onKePenggunaanLab,
                               Runnable onKeRuanganLab,
                               Runnable onKeManajemenUser,
                               Runnable onLogout) {
        this.view = view;
        this.onKeDataAlat = onKeDataAlat;
        this.onKeLaporanKerusakan = onKeLaporanKerusakan;
        this.onKePenggunaanLab = onKePenggunaanLab;
        this.onKeRuanganLab = onKeRuanganLab;
        this.onKeManajemenUser = onKeManajemenUser;
        this.onLogout = onLogout;

        pasangEventHandlers();
    }

    private void pasangEventHandlers() {
        view.getBtnDataAlat().setOnAction(e -> jalankanAksi(onKeDataAlat));
        view.getBtnLaporanKerusakan().setOnAction(e -> jalankanAksi(onKeLaporanKerusakan));
        view.getBtnPenggunaanLab().setOnAction(e -> jalankanAksi(onKePenggunaanLab));
        view.getBtnRuanganLab().setOnAction(e -> jalankanAksi(onKeRuanganLab));
        view.getBtnManajemenUser().setOnAction(e -> jalankanAksi(onKeManajemenUser));
        view.getBtnLogout().setOnAction(e -> {
            Session.clear();
            jalankanAksi(onLogout);
        });
    }

    /**
     * Memperbarui sapaan pengguna dan menyesuaikan visibilitas menu sidebar
     * sesuai dengan role pengguna yang tersimpan pada {@link Session}.
     */
    public void perbaruiTampilanRole() {
        String username = Session.getUsername() != null ? Session.getUsername() : "Pengguna";
        String role = Session.getRole() != null ? Session.getRole() : "";
        String roleLower = role.trim().toLowerCase();

        view.getLblWelcome().setText("Selamat datang,\n" + username + " (" + role + ")");

        boolean aksesDataAlat = false;
        boolean aksesKerusakan = false;
        boolean aksesPenggunaan = false;
        boolean aksesRuangan = false;
        boolean aksesUser = false;
        String namaProfil = username;

        if ("admin".equals(roleLower)) {
            aksesDataAlat = true;
            aksesKerusakan = true;
            aksesPenggunaan = true;
            aksesRuangan = true;
            aksesUser = true;
            namaProfil = "Ahmad";
            view.getLblRoleInfo().setText("Pilih salah satu menu di panel sebelah kiri untuk mulai mengelola data laboratorium.");
        } else if ("petugas".equals(roleLower)) {
            aksesDataAlat = true;
            aksesKerusakan = true;
            aksesPenggunaan = true;
            namaProfil = "Sidiq";
            view.getLblRoleInfo().setText("Pilih salah satu menu di panel sebelah kiri untuk mulai mengelola data laboratorium.");
        } else if ("kepala lab".equals(roleLower) || "kepalalab".equals(roleLower) || "kepala laboratorium".equals(roleLower)) {
            aksesDataAlat = true;
            aksesKerusakan = true;
            aksesPenggunaan = true;
            aksesRuangan = true;
            namaProfil = "Febri";
            view.getLblRoleInfo().setText("Pilih salah satu menu di panel sebelah kiri untuk mulai mengelola data laboratorium.");
        } else if ("mahasiswa".equals(roleLower)) {
            aksesKerusakan = true;
            aksesPenggunaan = true;
            aksesRuangan = true;
            namaProfil = "Ansyah";
            view.getLblRoleInfo().setText("Pilih salah satu menu di panel sebelah kiri untuk mulai mengelola data laboratorium.");
        } else {
            view.getLblRoleInfo().setText("Peran pengguna tidak dikenali. Hubungi Admin.");
        }

        view.aturVisibilitasMenu(view.getBtnDataAlat(), aksesDataAlat);
        view.aturVisibilitasMenu(view.getBtnLaporanKerusakan(), aksesKerusakan);
        view.aturVisibilitasMenu(view.getBtnPenggunaanLab(), aksesPenggunaan);
        view.aturVisibilitasMenu(view.getBtnRuanganLab(), aksesRuangan);
        view.aturVisibilitasMenu(view.getBtnManajemenUser(), aksesUser);
        view.tampilkanProfil(namaProfil, role);
    }

    private void jalankanAksi(Runnable aksi) {
        if (aksi != null) {
            aksi.run();
        }
    }
}
