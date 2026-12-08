import java.util.Date;

class booking implements Payable {
    private String idBooking;
    private Client client;          // siapa yang booking
    private PaketFoto paket;        // paket yang dipilih (tipe induk)
    private Date tanggal;
    private String lokasi, catatan;
    private StatusBooking status = StatusBooking.Dipesan;

    
    @Override
    public double HitungTotalharga() {
        return paket.hitungHarga();
    }
}