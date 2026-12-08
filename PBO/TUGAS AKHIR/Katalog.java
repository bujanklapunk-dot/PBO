import java.util.ArrayList;

public class Katalog {
    private ArrayList<PaketFoto> daftarPaket = new ArrayList<PaketFoto>();

    public Katalog() {
        daftarPaket.add(new PaketWedding("W01", "Paket Wedding", 3000000, 5));
        daftarPaket.add(new PaketWisuda("S01", "Paket Wisuda", 500000, 2));
    }

    public void tampilkanKatalog() {
        for (PaketFoto paket : daftarPaket) {
            System.out.println(paket.getNama() + " - Harga: " + paket.hitungHarga());
            System.out.println("Rincian: " + paket.getRincian());
        }
    }

    public static void main(String[] args) {
        new Katalog().tampilkanKatalog();
    }
}
