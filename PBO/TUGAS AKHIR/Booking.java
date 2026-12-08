import java.text.SimpleDateFormat;
import java.util.Date;

class Booking implements Payable {
    private String idBooking;
    private Client client;          // siapa yang booking
    private PaketFoto paket;        // paket yang dipilih (tipe induk)
    private Date tanggal;
    private String lokasi, catatan;
    private StatusBooking status = StatusBooking.Dipesan;

    public Booking(String idBooking, Client client, PaketFoto paket,
                   Date tanggal, String lokasi, String catatan) {
        this.idBooking = idBooking;
        this.client = client;
        this.paket = paket;
        this.tanggal = tanggal;
        this.lokasi = lokasi;
        this.catatan = catatan;
    }

    @Override
    public double HitungTotalharga() {
        return paket.hitungHarga();
    }

    /** Dipanggil fotografer untuk memajukan status ke tahap berikutnya. */
    public void lanjutkanStatus() {
        status = status.berikutnya();
    }

    /** Hanya bisa dibatalkan sebelum sesi foto dimulai. */
    public boolean batalkan() {
        if (status == StatusBooking.Dipesan || status == StatusBooking.Dikonfirmasi) {
            status = StatusBooking.Dibatalkan;
            return true;
        }
        return false;
    }

    public String getIdBooking() { return idBooking; }
    public Client getClient() { return client; }
    public PaketFoto getPaket() { return paket; }
    public Date getTanggal() { return tanggal; }
    public String getLokasi() { return lokasi; }
    public String getCatatan() { return catatan; }
    public StatusBooking getStatus() { return status; }

    public String getTanggalFormat() {
        return new SimpleDateFormat("dd MMM yyyy, HH:mm").format(tanggal);
    }

    @Override
    public String toString() {
        return idBooking + " | " + client.getName() + " | " + paket.getNama()
                + " | " + status;
    }
}
