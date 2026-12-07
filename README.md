# Sistem Manajemen Laboratorium Komputer

Aplikasi desktop berbasis **Java** dan **JavaFX** yang dirancang untuk mengelola operasional dan administrasi **Laboratorium Komputer** menggunakan arsitektur **MVC (Model-View-Controller)**, **DAO (Data Access Object)**, serta autentikasi berbasis peran (**Role-Based Access Control**) yang terhubung ke database **MySQL (Laragon)**.

---

## Fitur Utama

1. **Login & Autentikasi Berbasis Database MySQL:**
   - Memverifikasi `username` dan `password` ke tabel `users` melalui `UserDAO`.
   - Menyimpan identitas pengguna yang aktif ke dalam `Session`.
2. **Dashboard & Pembatasan Hak Akses (RBAC):**
   - **Admin:** Akses penuh (CRUD) pada seluruh modul (`Data Alat`, `Laporan Kerusakan`, `Penggunaan & Jadwal Lab`, `Ruangan Lab`, dan `Manajemen User`).
   - **Petugas:** CRUD pada `Data Alat` dan `Laporan Kerusakan`, serta hanya **Tambah** pada `Penggunaan & Jadwal Lab`.
   - **Kepala Lab:** **Read-Only** pada `Data Alat`, `Laporan Kerusakan`, dan `Penggunaan & Jadwal Lab`, serta CRUD penuh pada `Ruangan Lab`.
   - **Mahasiswa:** Hanya **Tambah & Reset** pada `Laporan Kerusakan`, serta **Read-Only** pada `Penggunaan & Jadwal Lab` dan `Ruangan Lab`.
3. **Pengelolaan Data Alat (`InventarisModel`):**
   - Mendukung entitas `Komputer` dan `Proyektor` yang mewarisi superclass `Alat` (Encapsulation & Inheritance).
   - Auto-generate ID (`PC-` / `PRJ-`), otomatisasi kolom `Diubah Oleh` sesuai role login, pencarian, CRUD, serta Pinjam/Kembalikan alat.
4. **Pengelolaan Laporan Kerusakan (`LaporanKerusakanModel`):**
   - Pencatatan dan pemantauan kerusakan alat dengan ID otomatis (`KRS-`), `DatePicker`, pencarian, dan CRUD.
5. **Pengelolaan Data Ruangan Lab (`RuanganModel`):**
   - Mengelola nama ruangan, kapasitas, keterangan, status, tanggal mulai perbaikan, serta cek status ruangan berdasarkan tanggal yang dipilih.
6. **Pengelolaan Penggunaan & Jadwal Lab (`JadwalPenggunaanModel`):**
   - Mengatur jadwal praktikum/penggunaan ruangan dilengkapi **validasi anti-bentrok otomatis**.
7. **Manajemen Pengguna (`UserModel` & `UserDAO`):**
   - Pengelolaan akun (`Admin`, `Petugas`, `Kepala Lab`, `Mahasiswa`) yang tersinkronisasi dengan database MySQL Laragon.
8. **Mode Terminal Interaktif (`Main.java`):**
   - Mendukung eksekusi berbasis konsol menggunakan `Scanner` dan `Control Flow`.

---

## Struktur Proyek & Arsitektur MVC

```text
SistemManajemenLab/
├── pom.xml                                  # Konfigurasi Maven, JavaFX, dan MySQL Connector
├── database_sistem_lab.sql                  # Skrip SQL inisialisasi database phpMyAdmin Laragon
├── README.md                                # Dokumentasi proyek
└── src/
    ├── main/java/
    │   ├── module-info.java                 # Konfigurasi modul Java
    │   └── com/pbo/sistemmanajemenlab/
    │       ├── Launcher.java                # Entry point untuk menjalankan aplikasi GUI JavaFX
    │       ├── Main.java                    # Entry point mode terminal & perangkai komponen MVC
    │       ├── model/                       # Lapisan Model (Entitas, Data & Logika Bisnis)
    │       │   ├── Alat.java
    │       │   ├── Komputer.java
    │       │   ├── Proyektor.java
    │       │   ├── DataAlatRow.java
    │       │   ├── InventarisModel.java
    │       │   ├── LaporanKerusakan.java
    │       │   ├── LaporanKerusakanModel.java
    │       │   ├── Ruangan.java
    │       │   ├── RuanganModel.java
    │       │   ├── JadwalPenggunaan.java
    │       │   ├── JadwalPenggunaanModel.java
    │       │   ├── User.java
    │       │   ├── UserModel.java
    │       │   └── LoginModel.java
    │       ├── view/                        # Lapisan View (Antarmuka GUI JavaFX murni)
    │       │   ├── LoginView.java
    │       │   ├── DashboardView.java
    │       │   ├── DataAlatView.java
    │       │   ├── LaporanKerusakanView.java
    │       │   ├── RuanganView.java
    │       │   ├── JadwalPenggunaanView.java
    │       │   └── UserView.java
    │       ├── controller/                  # Lapisan Controller (Event Handler & Penghubung)
    │       │   ├── LoginController.java
    │       │   ├── DashboardController.java
    │       │   ├── DataAlatController.java
    │       │   ├── LaporanKerusakanController.java
    │       │   ├── RuanganController.java
    │       │   ├── JadwalPenggunaanController.java
    │       │   └── UserController.java
    │       ├── dao/                         # Data Access Object & Koneksi Database MySQL
    │       │   ├── DatabaseConnection.java
    │       │   └── UserDAO.java
    │       └── session/                     # Pengelola sesi login aktif
    │           └── Session.java
    └── test/java/                           # Direktori Unit Testing (JUnit)
```

---

## Setup Database (Laragon / phpMyAdmin)

1. Jalankan **Laragon** dan klik **Start All** (pastikan layanan **MySQL** aktif di port `3306` dengan user `root` dan password kosong).
2. *(Opsional)* Buka **phpMyAdmin** dan import berkas `database_sistem_lab.sql`, atau langsung jalankan aplikasi karena `DatabaseConnection.inisialisasiDatabase()` akan membuat database `sistem_lab_komputer`, tabel `users`, dan akun bawaan secara otomatis saat login pertama kali.

### Akun Pengguna Bawaan

| Role | Username | Password |
| :--- | :--- | :--- |
| Admin | `admin` | `admin123` |
| Petugas | `petugas` | `petugas123` |
| Kepala Lab | `kepala` | `kepala123` |
| Mahasiswa | `mahasiswa` | `mhs123` |

---

## Cara Menjalankan Program

### 1. Melalui Apache NetBeans (Direkomendasikan)
* **Mode GUI JavaFX (Lengkap dengan Login, Dashboard, & MVC):**
  1. Buka folder `SistemManajemenLab` di Apache NetBeans.
  2. Klik kanan file `src/main/java/com/pbo/sistemmanajemenlab/Launcher.java`.
  3. Pilih **Run File** (`Shift + F6`).
* **Mode Terminal (Console Scanner):**
  1. Klik kanan file `src/main/java/com/pbo/sistemmanajemenlab/Main.java`.
  2. Pilih **Run File** (`Shift + F6`).

### 2. Melalui Maven (Terminal / PowerShell)
* **Kompilasi Proyek:**
  ```bash
  mvn clean compile
  ```
* **Menjalankan Aplikasi GUI:**
  ```bash
  mvn javafx:run
  ```

---

## Cara Menjalankan Pengujian

Apabila unit test JUnit telah ditambahkan di direktori `src/test/java`, jalankan seluruh skenario pengujian menggunakan perintah Maven berikut:

```bash
mvn test
```

Atau di Apache NetBeans: klik kanan pada folder proyek `SistemManajemenLab`, lalu pilih **Test**.
