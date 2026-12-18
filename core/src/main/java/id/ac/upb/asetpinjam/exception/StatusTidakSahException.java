
package id.ac.upb.asetpinjam.exception;

/** Minggu 9: perpindahan status peminjaman tidak sah. */
public class StatusTidakSahException extends AsetPinjamException {

    public StatusTidakSahException(String statusAsal, String statusTujuan) {
        super("Perubahan status dari " + statusAsal
                + " ke " + statusTujuan + " tidak diperbolehkan.");
    }
}
