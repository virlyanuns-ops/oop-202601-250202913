
# Sequence Diagram - Pengajuan Peminjaman

## 1. Peminjaman Berhasil

```mermaid
sequenceDiagram
    actor User
    participant JP as JadwalPeminjaman
    participant P as Peminjaman
    participant A as Aset

    User->>JP: ajukan(peminjaman)
    JP->>JP: bentrok(peminjaman)
    JP->>A: bisaDipinjam()
    A-->>JP: true
    JP->>JP: tambah(peminjaman)
    JP-->>User: Peminjaman diterima
```

## 2. Peminjaman Ditolak (Bentrok)

```mermaid
sequenceDiagram
    actor User
    participant JP as JadwalPeminjaman
    participant P as Peminjaman

    User->>JP: ajukan(peminjaman)
    JP->>JP: bentrok(peminjaman)
    JP-->>User: PeminjamanBentrokException
```
