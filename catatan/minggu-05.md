# Catatan Minggu 05: Abstraction

## Yang saya kerjakan
Saya mengubah class `Aset` menjadi abstract class dan melengkapi method `bisaDipinjam()`. Method tersebut digunakan untuk menentukan apakah aset dapat dipinjam berdasarkan status dan kondisinya.

## Keputusan desain
Class `Aset` dijadikan abstract agar menjadi dasar bagi class `Ruang`, `Laptop`, dan `AlatLab`. Aturan peminjaman dibuat berdasarkan status aset dan kondisi aset.

## Kendala
Saya sempat bingung memahami penggunaan abstract class dan menentukan kondisi aset yang boleh dipinjam. Saya mengatasinya dengan mempelajari kembali kode dan mencoba menjalankan pengujian.

## Penggunaan AI
- Alat yang dipakai: ChatGPT.
- Bagian yang dibantu AI:  `DendaProgresif.java`: implementasikan `AturanDenda`.
- Prompt utama: Meminta penjelasan dan bantuan memperbaiki kode Java pada `DendaProgresif.java`serta implementasian `AturanDenda`.
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Saya menyesuaikan kode dengan tugas dan struktur program yang sudah ada.
- Satu hal yang saya pahami lebih baik sekarang: Abstract class dapat digunakan sebagai dasar bagi class lain dan method-nya dapat digunakan untuk menerapkan aturan tertentu.
