
package id.ac.upb.asetpinjam.exception;

/** Minggu 9: kuota peminjaman peminjam sudah habis. */
public class KuotaHabisException extends AsetPinjamException {

    public KuotaHabisException(String idPeminjam, int kuota) {
        super("Kuota peminjaman laptop untuk peminjam " 
                + idPeminjam + " sudah habis. Batas kuota: " + kuota);
    }
}
