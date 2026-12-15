# Catatan Minggu 07: Koleksi

## Yang saya kerjakan

Pada minggu 07, saya mengerjakan pengelolaan jadwal peminjaman pada class `JadwalPeminjaman.java`. Saya melengkapi empat method, yaitu `bentrok()`, `semuaUrutMulai()`, `perAset()`, dan `hapus()`. Saya juga menggunakan `Comparator` untuk mengurutkan jadwal berdasarkan waktu mulai dan struktur data untuk mengelompokkan peminjaman berdasarkan kode aset.

## Keputusan desain

Saya memilih menggunakan aturan bahwa jadwal dianggap bentrok apabila waktu selesai peminjaman sebelumnya sama dengan waktu mulai peminjaman berikutnya, dengan syarat aset yang digunakan sama.

Untuk struktur data, saya menggunakan `List` dengan `ArrayList` untuk menyimpan daftar peminjaman dan `Map` dengan `LinkedHashMap` untuk mengelompokkan peminjaman berdasarkan kode aset. Saya memilih struktur tersebut karena memudahkan penyimpanan, pengurutan, dan pengelompokan data.

## Kendala

Kendala yang saya temui adalah saat menjalankan pengujian menggunakan PowerShell karena sistem menolak menjalankan file `uji.ps1`. Untuk mengatasinya, saya menggunakan perintah `Set-ExecutionPolicy -Scope Process -ExecutionPolicy Bypass` agar script dapat dijalankan pada sesi terminal tersebut.

## Penggunaan AI

- **Alat yang dipakai:** ChatGPT.
- **Bagian yang dibantu AI:** Pengerjaan method `bentrok()`, `semuaUrutMulai()`, `perAset()`, dan `hapus()` pada class `JadwalPeminjaman.java`.
- **Prompt utama:**
  1. Bagaimana cara membuat method untuk mengecek jadwal peminjaman yang bentrok?
  2. Bagaimana cara mengurutkan jadwal berdasarkan waktu mulai menggunakan Comparator?
  3. Bagaimana cara mengelompokkan dan menghapus data peminjaman menggunakan List dan Map?
- **Yang saya ubah atau tolak dari saran AI, dan alasannya:** Saya memilih aturan bahwa waktu selesai yang sama dengan waktu mulai berikutnya dianggap bentrok. Keputusan ini saya ambil sendiri sesuai ketentuan tugas yang memberikan kebebasan dalam menentukan perilaku batas waktu.
- **Satu hal yang saya pahami lebih baik sekarang:** Saya lebih memahami penggunaan List, Map, dan Comparator untuk mengelola data peminjaman, serta cara mengecek bentrok berdasarkan kode aset dan rentang waktu.