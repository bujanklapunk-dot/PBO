import java.util.ArrayList;

public class Katalog {
    private ArrayList<PaketFoto> daftarPaket = new ArrayList<PaketFoto>();

    public Katalog() {
        daftarPaket.add(new PaketWedding("W01", "Paket Wedding", 3000000, 5));
        daftarPaket.add(new PaketWisuda("S01", "Paket Wisuda", 500000, 2));
    }

    // ===== Ditambahkan supaya DataStore/GUI bisa mengambil paket =====
    public ArrayList<PaketFoto> getDaftarPaket() {
        return new ArrayList<PaketFoto>(daftarPaket);
    }

    public PaketFoto cariPaket(String kode) {
        for (PaketFoto p : daftarPaket) {
            if (p.getKode().equals(kode)) {
                return p;
            }
        }
        return null;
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
