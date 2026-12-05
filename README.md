# periklanan_2410010500

Perangkat lunak desktop berbasis **Java Swing** dan **MySQL** untuk menunjang kegiatan operasional pada usaha jasa percetakan dan periklanan. Sistem ini mencakup alur pencatatan data pengguna, inventaris barang promosi (spanduk, banner, brosur, dsb.), pemesanan, pembayaran, hingga penanganan keluhan pelanggan.

Proyek ini disusun untuk memenuhi tugas mata kuliah **Pemrograman Berorientasi Objek 2 (PBO 2)**.

---

## Data Diri

* **Nama Lengkap:** Sitti Nurhadisma Alfianti Saputra
* **NPM:** `2410010500`
* **Mata Kuliah:** Pemrograman Berorientasi Objek 2

---

## Lingkup Fungsionalitas

Aplikasi bertumpu pada satu jendela utama (`FrameUtama`) yang menyediakan akses ke **5 modul pengelolaan data**. Seluruh modul dilengkapi operasi basis data standar (Simpan, Ubah, Hapus, serta pemuatan data ke dalam komponen `JTable`):

| No | Modul / Form | Cakupan Pengelolaan Data |
| :-: | :--- | :--- |
| 1 | **Data Pengguna (`FrameDataPengguna`)** | Pengelolaan akun pengguna beserta password, email, nomor telepon, dan alamat lengkap |
| 2 | **Data Barang (`FrameDataBarang`)** | Pengelolaan katalog barang/media iklan (ID barang, nama, deskripsi) beserta jumlah stok tersedia |
| 3 | **Data Pesanan (`FrameDataPesanan`)** | Pencatatan pesanan pelanggan: nomor pesanan, tanggal pesanan, barang yang dipesan, total pembayaran, dan pajak |
| 4 | **Data Pembayaran (`FrameDataPembayaran`)** | Pencatatan pembayaran atas pesanan: tanggal bayar, total, dan metode pembayaran (Tunai, Transfer Bank, QRIS) |
| 5 | **Data Keluhan (`FrameDataKeluhan`)** | Pencatatan keluhan pelanggan: customer, operator penanganan, pokok pembahasan, isi keluhan, serta pencarian berdasarkan nomor pesanan |

### Mekanisme Penanganan & Validasi Data
* **Pencegahan Duplikasi Kunci Utama:** Pengecekan otomatis sebelum penyimpanan data baru agar tidak terjadi bentrok *Primary Key* (`id_barang`, `id_1`, `nomor_pesanan`, dsb.).
* **Validasi Input Kosong:** Kolom wajib yang belum diisi akan memunculkan dialog peringatan sebelum query dijalankan.
* **Konfirmasi Penghapusan:** Setiap aksi hapus data meminta persetujuan pengguna terlebih dahulu melalui dialog `YES/NO`.
* **Query Terparameter:** Seluruh query menggunakan `PreparedStatement` untuk mencegah *SQL Injection*.
* **Notifikasi Eksepsi Database:** Penanganan error koneksi maupun kegagalan eksekusi query melalui dialog peringatan `JOptionPane` yang informatif.

---

## Struktur Basis Data

Basis data bernama **`periklanan_2410010500`** dengan 5 tabel dan relasi sebagai berikut:

| Tabel | Kolom Utama | Keterangan |
| :--- | :--- | :--- |
| `data_pengguna` | `id_1` (PK), `password`, `email`, `nomor_telepon`, `alamat_lengkap` | Data akun/pelanggan |
| `data_barang` | `id_barang` (PK), `nama_barang`, `deskripsi_barang`, `stok`, `id_1` (FK) | Katalog barang, terhubung ke `data_pengguna` |
| `data_pesanan` | `nomor_pesanan` (PK), `tanggal_pesanan`, `total_pembayaran`, `pajak`, `id_barang` (FK) | Data pesanan, terhubung ke `data_barang` |
| `data_pembayaran` | `tanggal_bayar`, `total`, `metode_pembayaran`, `nomor_pesanan` (FK) | Pembayaran, terhubung ke `data_pesanan` |
| `data_keluhan` | `customer`, `operator`, `pokok_pembahasan`, `keluhan`, `nomor_pesanan` (FK) | Keluhan, terhubung ke `data_pembayaran` |

**Alur relasi:**

```text
data_pengguna ──< data_barang ──< data_pesanan ──< data_pembayaran ──< data_keluhan
   (id_1)         (id_barang)     (nomor_pesanan)    (nomor_pesanan)
```

## Susunan Berkas Proyek

```text
Periklanan/
├── build/                                  # Hasil kompilasi kelas Java (.class)
├── nbproject/                              # Konfigurasi proyek Apache NetBeans
├── src/
│   ├── CRUD/
│   │   └── CRUD.java                       # Kelas pusat koneksi JDBC & metode manipulasi SQL
│   ├── Frame/                              # Kumpulan antarmuka grafis pengguna (JFrame)
│   │   ├── FrameUtama.java
│   │   ├── FrameDataPengguna.java
│   │   ├── FrameDataBarang.java
│   │   ├── FrameDataPesanan.java
│   │   ├── FrameDataPembayaran.java
│   │   └── FrameDataKeluhan.java
│   └── periklanan_2410010500/
│       └── Periklanan_2410010500.java      # Titik masuk eksekusi program (Main Class)
├── build.xml                               # Skrip otomatisasi build Apache Ant
├── manifest.mf                             # Berkas manifest aplikasi Java
└── periklanan_2410010500.sql               # Skema & data awal basis data MySQL
```
