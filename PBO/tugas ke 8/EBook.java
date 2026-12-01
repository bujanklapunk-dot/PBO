/**
 * SUBCLASS dari Koleksi, TIDAK meng-implements Peminjaman.
 * E-book hanya bisa dibaca di tempat (di perpustakaan), jadi tidak punya pinjam() dan kembalikan().
 */
public class EBook extends Koleksi {

    private double ukuranFileMB;

    public EBook(String judul, int tahunTerbit, double ukuranFileMB) {
        super(judul, tahunTerbit);
        this.ukuranFileMB = ukuranFileMB;
    }

    // ===== OVERRIDE dari class Koleksi =====
    @Override
    public void info() {
        System.out.println("[E-BOOK]");
        super.info();
        System.out.println("Ukuran File  : " + ukuranFileMB + " MB");
        System.out.println("Akses        : Hanya bisa dibaca di tempat");
    }

    // Implementasi method abstract: e-book tidak dibawa pulang, jadi tidak ada denda keterlambatan
    @Override
    public double hitungDenda(int hariTerlambat) {
        return 0;
    }
}
