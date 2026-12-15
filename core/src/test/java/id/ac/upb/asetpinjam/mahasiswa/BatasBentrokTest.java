
package id.ac.upb.asetpinjam.mahasiswa;

import id.ac.upb.asetpinjam.jadwal.JadwalPeminjaman;
import id.ac.upb.asetpinjam.model.Laptop;
import id.ac.upb.asetpinjam.model.Peminjam;
import id.ac.upb.asetpinjam.model.Peminjaman;
import java.time.LocalDateTime;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

@Tag("week7")
class BatasBentrokTest {

    @Test
    void selesaiSamaDenganMulai() {
        Laptop aset = new Laptop(
                "L001",
                "Laptop",
                "Intel Core i5",
                "INV001"
        );

        Peminjam peminjam = new Peminjam("P001", "Virli");

        LocalDateTime mulaiPertama =
                LocalDateTime.of(2026, 12, 15, 9, 0);

        LocalDateTime selesaiPertama =
                LocalDateTime.of(2026, 12, 15, 11, 0);

        LocalDateTime mulaiKedua =
                LocalDateTime.of(2026, 12, 15, 11, 0);

        LocalDateTime selesaiKedua =
                LocalDateTime.of(2026, 12, 15, 13, 0);

        Peminjaman pertama = new Peminjaman(
                "PM001", peminjam, aset,
                mulaiPertama, selesaiPertama
        );

        Peminjaman kedua = new Peminjaman(
                "PM002", peminjam, aset,
                mulaiKedua, selesaiKedua
        );

        JadwalPeminjaman jadwal = new JadwalPeminjaman(2);
        jadwal.tambah(pertama);

        assertThat(jadwal.bentrok(kedua)).isTrue();
    }
}
