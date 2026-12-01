/**
 * ABSTRACT CLASS
 * Dasar dari semua jenis koleksi perpustakaan.
 * Menyimpan atribut umum (judul, tahunTerbit) dan memaksa subclass
 * untuk membuat sendiri cara menghitung denda lewat method abstract hitungDenda().
 */
public abstract class Koleksi {

    private String judul;
    private int tahunTerbit;

    public Koleksi(String judul, int tahunTerbit) {
        this.judul = judul;
        this.tahunTerbit = tahunTerbit;
    }

    // Getter
    public String getJudul() {
        return judul;
    }

    public int getTahunTerbit() {
        return tahunTerbit;
    }

    // Method biasa: boleh dipakai langsung atau di-override oleh subclass
    public void info() {
        System.out.println("Judul        : " + judul);
        System.out.println("Tahun Terbit : " + tahunTerbit);
    }

    // Method ABSTRACT: tidak punya isi, WAJIB di-override oleh subclass
    public abstract double hitungDenda(int hariTerlambat);
}
