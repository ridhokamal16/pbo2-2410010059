package id.ac.uniska.pbo2.siperpus.service;

/** Pelanggaran aturan bisnis perpustakaan (checked exception). */
public class AturanPeminjamanException extends Exception {
    public AturanPeminjamanException(String pesan) {
        super(pesan);
    }
}