import java.util.ArrayList;

/**
 * Program utama untuk mendemonstrasikan POLYMORPHISM.
 */
public class Main {

    public static void main(String[] args) {

        // POLYMORPHISM: satu list bertipe Koleksi berisi objek Buku DAN EBook
        ArrayList<Koleksi> daftarKoleksi = new ArrayList<>();
        daftarKoleksi.add(new Buku("Bumi", 2014, "Tere LIye"));
        daftarKoleksi.add(new Buku("Bulan", 2015, "Tere Liye"));
        daftarKoleksi.add(new EBook("Yang Fana Adalah Waktu ", 2018, 15.5));
        daftarKoleksi.add(new EBook("Ayat-Ayat Api", 2000, 8.2));

        int hariTerlambat = 5;

        // ---------- 1. Override: info() dan hitungDenda() ----------
        System.out.println("========== DAFTAR KOLEKSI PERPUSTAKAAN ==========");
        for (Koleksi k : daftarKoleksi) {
            k.info(); // method yang dijalankan menyesuaikan objek aslinya (Buku / EBook)
            System.out.println("Denda telat " + hariTerlambat + " hari : Rp"
                    + (long) k.hitungDenda(hariTerlambat));
            System.out.println("-------------------------------------------------");
        }

        // ---------- 2. Interface: pinjam() dan kembalikan() ----------
        System.out.println();
        System.out.println("========== PROSES PEMINJAMAN ==========");
        for (Koleksi k : daftarKoleksi) {
            // Cek apakah koleksi ini meng-implements interface Peminjaman
            if (k instanceof Peminjaman) {
                Peminjaman p = (Peminjaman) k;
                p.pinjam("Andre");
                p.pinjam("Alexa"); // mencoba meminjam buku yang sama
                p.kembalikan();
            } else {
                System.out.println("\"" + k.getJudul() + "\" adalah e-book, hanya bisa dibaca di tempat.");
            }
        }
    }
}
