# Catatan Minggu 09: Exception Handling

## Yang saya kerjakan

Pada minggu ke-9, saya mengerjakan penanganan exception pada sistem AsetPinjam. Saya membuat dan melengkapi tiga exception, yaitu `PeminjamanBentrokException`, `KuotaHabisException`, dan `StatusTidakSahException`. Saya juga melengkapi method `ubahStatus()` pada class `Peminjaman` dan method `ajukan()` pada class `JadwalPeminjaman` agar dapat memeriksa perpindahan status, bentrok jadwal, dan kuota peminjaman laptop. Setelah selesai, saya menjalankan pengujian menggunakan script `uji.ps1` dan berhasil mendapatkan hasil pengujian yang sukses.

## Keputusan desain

1. Peminjaman dengan status `DIAJUKAN` tidak dihitung dalam kuota laptop karena kuota hanya menghitung peminjaman berstatus `DISETUJUI` dan `DIPINJAM`.
2. Peminjaman berstatus `DITOLAK` dan `DIBATALKAN` tidak lagi dianggap menempati jadwal.
3. Peminjaman dengan aset yang sama dan waktu yang saling bertumpang tindih dianggap bentrok.
4. Jika terjadi kesalahan, status peminjaman dan isi jadwal tidak diubah.

## Kendala

Kendala yang saya alami adalah kesalahan pemanggilan method `getId()` pada objek `Peminjam`. Setelah diperiksa, class `Peminjam` menggunakan record sehingga untuk mengambil ID harus menggunakan method `id()`. Saya memperbaiki pemanggilan method tersebut pada class `JadwalPeminjaman`, kemudian menjalankan pengujian kembali sampai berhasil.

## Penggunaan AI

- **Alat yang dipakai:** ChatGPT.
- **Bagian yang dibantu AI:** Pembuatan exception, method `ubahStatus()` pada `Peminjaman`, dan method `ajukan()` pada `JadwalPeminjaman`.
- **Prompt utama:*
  - "Bantu perbaiki kode JadwalPeminjaman.java."
- **Yang saya ubah atau tolak dari saran AI, dan alasannya:** Saya menyesuaikan pemanggilan ID peminjam menjadi `id()` karena class `Peminjam` menggunakan record. Saya juga memeriksa kembali kode dan menjalankan pengujian untuk memastikan hasilnya sesuai.
- **Satu hal yang saya pahami lebih baik sekarang:** Saya lebih memahami penggunaan exception untuk menangani kesalahan pada program. Saya juga memahami bahwa validasi harus dilakukan sebelum mengubah status atau menambahkan peminjaman agar kondisi data tetap konsisten.