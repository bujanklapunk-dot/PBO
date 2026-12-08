public class PaketWisuda extends PaketFoto {
    private int jumlahOrang;
    private static final double TARIF_PER_ORANG = 10000;

    public PaketWisuda(String kode, String nama, double hargaDasar, int jumlahOrang) {
        super(kode, nama, hargaDasar, "Dokumentasi wisuda");
        this.jumlahOrang = jumlahOrang;
    }

    @Override
    public double hitungHarga() {
        return hargaDasar + jumlahOrang * TARIF_PER_ORANG;
    }

    @Override
    public String getRincian() {
        return formatRupiah(hargaDasar) + " + " + jumlahOrang + " orang x " + formatRupiah(TARIF_PER_ORANG);
    }
}