
# Class Diagram AsetPinjam

```mermaid
classDiagram
direction TB

class DapatDipinjam {
    <<interface>>
    +bisaDipinjam() boolean
}

class Aset {
    -kode String
    -nama String
    -status StatusAset
    -kondisi Kondisi
    +Aset(kode, nama)
    +getKode() String
    +getNama() String
    +getStatus() StatusAset
    +getKondisi() Kondisi
    +setNama(nama) void
    +setStatus(status) void
    +setKondisi(kondisi) void
    +bisaDipinjam() boolean
    +getJenis() JenisAset
    +hitungDenda(hariTerlambat) long
}

class Ruang {
    -kapasitas int
    +Ruang(kode, nama, kapasitas)
    +getKapasitas() int
    +getJenis() JenisAset
    +hitungDenda(hariTerlambat) long
}

class Laptop {
    -spesifikasi String
    -nomorInventaris String
    +Laptop(kode, nama, spesifikasi, nomorInventaris)
    +getSpesifikasi() String
    +getNomorInventaris() String
    +getJenis() JenisAset
    +hitungDenda(hariTerlambat) long
}

class AlatLab {
    -laboratorium String
    -tingkatRisiko TingkatRisiko
    +AlatLab(kode, nama, laboratorium, tingkatRisiko)
    +getLaboratorium() String
    +getTingkatRisiko() TingkatRisiko
    +getJenis() JenisAset
    +hitungDenda(hariTerlambat) long
}

class Peminjam {
    <<record>>
    +id String
    +nama String
}

class Peminjaman {
    -id String
    -peminjam Peminjam
    -aset Aset
    -mulai LocalDateTime
    -selesai LocalDateTime
    -status StatusPeminjaman
    +Peminjaman(id, peminjam, aset, mulai, selesai)
    +getId() String
    +getPeminjam() Peminjam
    +getAset() Aset
    +getMulai() LocalDateTime
    +getSelesai() LocalDateTime
    +getStatus() StatusPeminjaman
    +setStatusDariPenyimpanan(status) void
    +ubahStatus(baru) void
}

class KatalogAset {
    -daftar List~Aset~
    +tambah(aset) void
    +semua() List~Aset~
    +cari(kata) List~Aset~
    +cari(kata, jenis) List~Aset~
}

class JadwalPeminjaman {
    -daftar List~Peminjaman~
    -kuotaLaptop int
    +JadwalPeminjaman(kuotaLaptop)
    +tambah(p) void
    +bentrok(baru) boolean
    +semuaUrutMulai() List~Peminjaman~
    +perAset() Map
    +hapus(id) boolean
    +ajukan(baru) void
}

class AturanDenda {
    <<interface>>
    +hitung(aset, hariTerlambat) long
}

class DendaFlat {
    +hitung(aset, hariTerlambat) long
}

class DendaProgresif {
    +hitung(aset, hariTerlambat) long
}

class LayananDenda {
    -aturan AturanDenda
    +LayananDenda(aturan)
    +hitung(aset, hariTerlambat) long
}

class AsetFactory {
    <<utility>>
    +buat(jenis, kode, nama, atribut) Aset
}

class AsetDAO {
    <<interface>>
    +simpan(aset) void
    +cariByKode(kode) Optional~Aset~
    +semua() List~Aset~
    +perbarui(aset) void
    +hapus(kode) boolean
}

class PeminjamanDAO {
    <<interface>>
    +simpan(peminjaman) void
    +cariById(id) Optional~Peminjaman~
    +perbaruiStatus(id, status) boolean
}

class JdbcAsetDAO
class JdbcPeminjamanDAO
class Koneksi

Aset ..|> DapatDipinjam
Ruang --|> Aset
Laptop --|> Aset
AlatLab --|> Aset

Peminjaman --> Peminjam
Peminjaman --> Aset

KatalogAset o-- Aset
JadwalPeminjaman o-- Peminjaman

DendaFlat ..|> AturanDenda
DendaProgresif ..|> AturanDenda
LayananDenda --> AturanDenda

JdbcAsetDAO ..|> AsetDAO
JdbcPeminjamanDAO ..|> PeminjamanDAO
JdbcPeminjamanDAO --> AsetDAO
JdbcAsetDAO --> Koneksi
JdbcPeminjamanDAO --> Koneksi

AsetFactory ..> Aset
AsetFactory ..> JenisAset
```
