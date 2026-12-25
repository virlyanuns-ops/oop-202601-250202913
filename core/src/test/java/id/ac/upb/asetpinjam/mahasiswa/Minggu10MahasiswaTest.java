
package id.ac.upb.asetpinjam.mahasiswa;

import id.ac.upb.asetpinjam.factory.AsetFactory;
import id.ac.upb.asetpinjam.denda.LayananDenda;
import id.ac.upb.asetpinjam.kontrak.AturanDenda;
import id.ac.upb.asetpinjam.model.*;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Minggu10MahasiswaTest {

    // TEST 1: Factory berhasil membuat Ruang
    @Test
    void factoryMembuatRuang() {
        Aset aset = AsetFactory.buat(
                JenisAset.RUANG, "R001", "Ruang Komputer", "30"
        );

        assertInstanceOf(Ruang.class, aset);
        assertEquals(30, ((Ruang) aset).getKapasitas());
    }

    // TEST 2: Factory berhasil membuat Laptop
    @Test
    void factoryMembuatLaptop() {
        Aset aset = AsetFactory.buat(
                JenisAset.LAPTOP, "L001", "Laptop ASUS",
                "Intel Core i5", "INV001"
        );

        assertInstanceOf(Laptop.class, aset);
        assertEquals("Intel Core i5", ((Laptop) aset).getSpesifikasi());
        assertEquals("INV001", ((Laptop) aset).getNomorInventaris());
    }

    // TEST 3: Factory berhasil membuat AlatLab
    @Test
    void factoryMembuatAlatLab() {
        Aset aset = AsetFactory.buat(
                JenisAset.ALAT_LAB, "A001", "Mikroskop",
                "Laboratorium Biologi", "TINGGI"
        );

        assertInstanceOf(AlatLab.class, aset);
        assertEquals(
                TingkatRisiko.TINGGI,
                ((AlatLab) aset).getTingkatRisiko()
        );
    }

    // TEST 4: Factory menolak jenis aset null
    @Test
    void factoryMenolakJenisNull() {
        assertThrows(IllegalArgumentException.class, () ->
                AsetFactory.buat(null, "R001", "Ruang Komputer", "30")
        );
    }

    // TEST 5: Factory menolak kapasitas yang tidak valid
    @Test
    void factoryMenolakKapasitasTidakValid() {
        assertThrows(IllegalArgumentException.class, () ->
                AsetFactory.buat(
                        JenisAset.RUANG, "R001", "Ruang Komputer", "abc"
                )
        );
    }

    // TEST 6: LayananDenda menolak strategi null
    @Test
    void layananDendaMenolakStrategiNull() {
        assertThrows(IllegalArgumentException.class, () ->
                new LayananDenda(null)
        );
    }

    // TEST 7: LayananDenda menggunakan strategi yang diberikan
    @Test
    void layananDendaMenggunakanStrategi() {
        AturanDenda strategi = (aset, hari) -> 15000L;

        LayananDenda layanan = new LayananDenda(strategi);

        Aset aset = new Ruang("R001", "Ruang Komputer", 30);

        assertEquals(15000L, layanan.hitung(aset, 2));
    }

    // TEST 8: Factory menolak tingkat risiko yang tidak valid
    @Test
    void factoryMenolakRisikoTidakValid() {
        assertThrows(IllegalArgumentException.class, () ->
                AsetFactory.buat(
                        JenisAset.ALAT_LAB, "A001", "Mikroskop",
                        "Laboratorium Biologi", "BERBAHAYA"
                )
        );
    }
}
