public abstract class PaketFoto {

    // protected: bisa diakses langsung oleh class anak
    protected String kode;
    protected String nama;
    protected double hargaDasar;
    protected String deskripsi;

    public PaketFoto(String kode, String nama, double hargaDasar, String deskripsi) {
        this.kode = kode;
        this.nama = nama;
        this.hargaDasar = hargaDasar;
        this.deskripsi = deskripsi;
    }

    public abstract double hitungHarga();

    public abstract String getRincian();

    public String getKode() {
        return kode;
    }

    public String getNama() {
        return nama;
    }

    public double getHargaDasar() {
        return hargaDasar;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    protected String formatRupiah(double nominal) {
        return "Rp " + String.format("%,.0f", nominal);
    }

    @Override
    public String toString() {
        return nama + " - mulai " + formatRupiah(hargaDasar);
    }
}