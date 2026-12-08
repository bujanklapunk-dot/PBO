public class PaketWedding extends PaketFoto {
    private int durasiJam;
    private static final double TARIF_PER_JAM = 50000;

    public PaketWedding(String kode, String nama, double hargaDasar, int durasiJam) {
        super(kode, nama, hargaDasar, "Dokumentasi pernikahan");
        this.durasiJam = durasiJam;
    }

    @Override
    public double hitungHarga() {
        return hargaDasar + durasiJam * TARIF_PER_JAM;
    }

    @Override
    public String getRincian() {
        return formatRupiah(hargaDasar) + " + " + durasiJam + " jam x " + formatRupiah(TARIF_PER_JAM);
    }
}