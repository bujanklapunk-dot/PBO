/**
 * SUBCLASS dari Koleksi + IMPLEMENTS interface Peminjaman.
 * Buku bisa dipinjam anggota, sehingga wajib memiliki pinjam() dan kembalikan().
 */
public class Buku extends Koleksi implements Peminjaman {

    private static final double DENDA_PER_HARI = 2000;

    private String penulis;
    private boolean sedangDipinjam;
    private String peminjam;

    public Buku(String judul, int tahunTerbit, String penulis) {
        super(judul, tahunTerbit);
        this.penulis = penulis;
        this.sedangDipinjam = false;
    }

    // ===== OVERRIDE dari class Koleksi =====
    @Override
    public void info() {
        System.out.println("[BUKU]");
        super.info(); // memakai info() milik class induk
        System.out.println("Penulis      : " + penulis);
        System.out.println("Status       : " + (sedangDipinjam ? "Dipinjam oleh " + peminjam : "Tersedia"));
    }

    // Implementasi method abstract: denda buku dihitung per hari keterlambatan
    @Override
    public double hitungDenda(int hariTerlambat) {
        if (hariTerlambat <= 0) {
            return 0;
        }
        return hariTerlambat * DENDA_PER_HARI;
    }

    // ===== IMPLEMENTASI dari interface Peminjaman =====
    @Override
    public void pinjam(String namaAnggota) {
        if (sedangDipinjam) {
            System.out.println("Maaf, buku \"" + getJudul() + "\" sedang dipinjam oleh " + peminjam + ".");
        } else {
            sedangDipinjam = true;
            peminjam = namaAnggota;
            System.out.println(namaAnggota + " berhasil meminjam buku \"" + getJudul() + "\".");
        }
    }

    @Override
    public void kembalikan() {
        if (sedangDipinjam) {
            System.out.println(peminjam + " mengembalikan buku \"" + getJudul() + "\".");
            sedangDipinjam = false;
            peminjam = null;
        } else {
            System.out.println("Buku \"" + getJudul() + "\" tidak sedang dipinjam.");
        }
    }
}
