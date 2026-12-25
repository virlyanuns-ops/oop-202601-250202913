# LAPORAN MINGGU 10 – DESIGN PATTERN DAN TESTING

## 1. Tujuan dan Ruang Lingkup

Pada minggu ke-10, saya mempelajari penerapan Design Pattern dan pengujian pada proyek AsetPinjam. Tujuan dari kegiatan ini adalah menerapkan pola desain Factory dan Strategy serta membuat unit test untuk memastikan fitur yang dibuat dapat berjalan sesuai ketentuan.

Pekerjaan yang dilakukan meliputi pembuatan aset menggunakan `AsetFactory`, penerapan strategi perhitungan denda melalui `LayananDenda`, dan pembuatan delapan unit test mandiri.

## 2. Desain

Pada minggu ini terdapat dua bagian utama yang dikerjakan:

- **Factory Pattern (`AsetFactory`)**: digunakan untuk membuat objek aset berdasarkan jenisnya, yaitu Ruang, Laptop, dan AlatLab. Dengan pola ini, proses pembuatan objek menjadi lebih terpusat.
- **Strategy Pattern (`LayananDenda`)**: digunakan agar aturan perhitungan denda dapat diberikan melalui constructor. Dengan demikian, `LayananDenda` tidak bergantung pada satu aturan denda tertentu.

Selain itu, dibuat kelas pengujian `Minggu10MahasiswaTest` untuk menguji proses pembuatan aset, validasi input, dan penggunaan strategi denda.

## 3. Hasil

Pengujian dilakukan menggunakan perintah:

`mvn -pl core -Dtest=Minggu10MahasiswaTest test`

Hasil pengujian menunjukkan **8 test dijalankan, 0 failure, dan 0 error**, sehingga pengujian berhasil.

**Bukti pengujian:**

![Hasil Pengujian Minggu 10](../catatan/assets/minggu-10-hasil-test.png..png)

**Tautan commit GitHub:**

https://github.com/virlyanuns-ops/oop-202601-250202913/commit/ac84c7db4e8ea19e0d4a74c2ca2e0b81802ca3db#diff-de03046249ec9cedeb04958b6b7cbb6c3c5bc3d20dde6dbdcebba9c83234a9da

## 4. Keputusan dan Asumsi

Keputusan desain mengikuti dokumentasi pada `docs/asumsi.md`. Salah satu keputusan yang berkaitan dengan pengujian adalah aturan batas waktu peminjaman. Dua jadwal pada aset yang sama dianggap bentrok apabila waktu selesai peminjaman pertama sama dengan waktu mulai peminjaman berikutnya.

Keputusan tersebut dibuktikan melalui pengujian `BatasBentrokTest`.

## 5. Kendala dan Solusi

Beberapa hal yang perlu diperhatikan selama pengerjaan:

- **Pembuatan aset berdasarkan jenis:** setiap jenis aset memiliki atribut yang berbeda. Solusinya adalah menggunakan percabangan pada `AsetFactory` sesuai jenis aset.
- **Validasi input:** input yang tidak sesuai, seperti kapasitas bukan angka dan tingkat risiko yang tidak valid, harus ditolak. Solusinya adalah menambahkan validasi dan menangani kesalahan menggunakan `IllegalArgumentException`.
- **Pengujian program:** perlu memastikan setiap fitur berjalan sesuai harapan. Solusinya adalah membuat unit test untuk menguji pembuatan aset, validasi, dan strategi perhitungan denda.

## 6. Refleksi

Jika mengulang pengerjaan ini, saya akan membuat pengujian sejak awal ketika membuat setiap fitur. Dengan begitu, kesalahan dapat ditemukan lebih cepat dan proses perbaikan menjadi lebih mudah. Saya juga menjadi lebih memahami manfaat penggunaan Factory Pattern dan Strategy Pattern dalam menyusun kode program.