
package id.ac.upb.asetpinjam.jadwal;

import id.ac.upb.asetpinjam.exception.KuotaHabisException;
import id.ac.upb.asetpinjam.exception.PeminjamanBentrokException;
import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.Peminjaman;
import id.ac.upb.asetpinjam.model.StatusPeminjaman;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Comparator;

/**
 * Jadwal peminjaman di memori.
 *
 * Minggu 7: bentrok, semuaUrutMulai, perAset, hapus.
 * Minggu 9: ajukan dengan pemeriksaan exception.
 */
public class JadwalPeminjaman {

    private final List<Peminjaman> daftar = new ArrayList<>();
    private final int kuotaLaptop;

    public JadwalPeminjaman(int kuotaLaptop) {
        this.kuotaLaptop = kuotaLaptop;
    }

    protected int kuotaLaptop() {
        return kuotaLaptop;
    }

    protected List<Peminjaman> daftarMutable() {
        return daftar;
    }

    /** Menambah peminjaman tanpa pemeriksaan. */
    public void tambah(Peminjaman p) {
        daftar.add(p);
    }

    /** Memeriksa bentrok pada aset yang sama. */
    public boolean bentrok(Peminjaman baru) {
        for (Peminjaman p : daftar) {

            if (p.getStatus() == StatusPeminjaman.DITOLAK
                    || p.getStatus() == StatusPeminjaman.DIBATALKAN) {
                continue;
            }

            boolean asetSama = p.getAset().getKode()
                    .equals(baru.getAset().getKode());

            boolean waktuBentrok =
                    !baru.getMulai().isAfter(p.getSelesai())
                    && !baru.getSelesai().isBefore(p.getMulai());

            if (asetSama && waktuBentrok) {
                return true;
            }
        }

        return false;
    }

    /** Mengurutkan semua peminjaman berdasarkan waktu mulai. */
    public List<Peminjaman> semuaUrutMulai() {
        List<Peminjaman> hasil = new ArrayList<>(daftar);
        hasil.sort(Comparator.comparing(Peminjaman::getMulai));
        return hasil;
    }

    /** Mengelompokkan peminjaman berdasarkan kode aset. */
    public Map<String, List<Peminjaman>> perAset() {
        Map<String, List<Peminjaman>> hasil =
                new java.util.LinkedHashMap<>();

        for (Peminjaman p : daftar) {
            String kodeAset = p.getAset().getKode();
            hasil.computeIfAbsent(kodeAset, k -> new ArrayList<>()).add(p);
        }

        return hasil;
    }

    /** Menghapus peminjaman berdasarkan ID. */
    public boolean hapus(String id) {
        return daftar.removeIf(p -> p.getId().equals(id));
    }

    /**
     * Mengajukan peminjaman setelah memeriksa bentrok dan kuota laptop.
     */
    public void ajukan(Peminjaman baru) {

        // Memeriksa jadwal bentrok.
        if (bentrok(baru)) {
            throw new PeminjamanBentrokException(
                    baru.getAset().getKode()
            );
        }

        // Kuota hanya berlaku untuk aset laptop.
        if (baru.getAset().getJenis() == JenisAset.LAPTOP) {

            int jumlahLaptopAktif = 0;

            for (Peminjaman p : daftar) {

                boolean peminjamSama = p.getPeminjam().id()
                        .equals(baru.getPeminjam().id());

                boolean laptopAktif =
                        p.getAset().getJenis() == JenisAset.LAPTOP
                        && (p.getStatus() == StatusPeminjaman.DISETUJUI
                        || p.getStatus() == StatusPeminjaman.DIPINJAM);

                if (peminjamSama && laptopAktif) {
                    jumlahLaptopAktif++;
                }
            }

            if (jumlahLaptopAktif >= kuotaLaptop) {
                throw new KuotaHabisException(
                        baru.getPeminjam().id(),
                        kuotaLaptop
                );
            }
        }

        // Jika semua pemeriksaan berhasil, tambahkan peminjaman.
        daftar.add(baru);
    }
}
