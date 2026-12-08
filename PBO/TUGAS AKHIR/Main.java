import java.util.Date;

/** Main untuk tes logika di console, sebelum GUI dibuat. */
public class Main {

    public static void main(String[] args) {
        DataStore.muatDataContoh();

        garis("1. Tes login (role dari getRole)");
        tesLogin("budi", "123");
        tesLogin("budi", "salah");
        tesLogin("admin", "admin123");

        garis("2. Katalog paket (polymorphism hitungHarga)");
        for (PaketFoto p : DataStore.getDaftarPaket()) {
            System.out.println(p.getNama());
            System.out.println("   Rincian : " + p.getRincian());
            System.out.println("   Total   : " + rupiah(p.hitungHarga()));
        }

        garis("3. Klien membuat booking");
        User u = DataStore.login("budi", "123");
        if (!(u instanceof Client)) {
            System.out.println("Login klien gagal, tes dihentikan.");
            return;
        }
        Client budi = (Client) u;
        PaketFoto pilihan = DataStore.cariPaket("W01");

        Booking booking = new Booking(
                DataStore.buatIdBooking(), budi, pilihan,
                new Date(), "Studio Utama", "Tema rustic, outfit putih");
        DataStore.tambahBooking(booking);

        System.out.println("ID      : " + booking.getIdBooking());
        System.out.println("Klien   : " + booking.getClient().getName());
        System.out.println("Paket   : " + booking.getPaket().getNama());
        System.out.println("Jadwal  : " + booking.getTanggalFormat());
        System.out.println("Lokasi  : " + booking.getLokasi());
        System.out.println("Catatan : " + booking.getCatatan());
        System.out.println("Total   : " + rupiah(booking.HitungTotalharga()));
        System.out.println("Status  : " + booking.getStatus());

        garis("4. Fotografer mengubah status");
        while (booking.getStatus() != StatusBooking.Selesai) {
            booking.lanjutkanStatus();
            System.out.println("  -> " + booking.getStatus());
        }

        garis("5. Polymorphism lewat interface Payable");
        Payable tagihan = booking;
        System.out.println("Tagihan: " + rupiah(tagihan.HitungTotalharga()));

        garis("6. Booking kedua: dibatalkan");
        Client sari = (Client) DataStore.login("sari", "123");
        Booking b2 = new Booking(
                DataStore.buatIdBooking(), sari, DataStore.cariPaket("S01"),
                new Date(), "Kampus", "Foto bersama teman");
        DataStore.tambahBooking(b2);
        System.out.println("Dibatalkan? " + b2.batalkan() + " -> " + b2.getStatus());
        b2.lanjutkanStatus();
        System.out.println("Setelah lanjutkanStatus: " + b2.getStatus() + " (tetap)");
        System.out.println("Booking selesai bisa dibatalkan? " + booking.batalkan());

        garis("7. Daftar booking");
        System.out.println("Milik budi : " + DataStore.getBookingMilik(budi).size());
        System.out.println("Milik sari : " + DataStore.getBookingMilik(sari).size());
        System.out.println("Semua      : " + DataStore.getSemuaBooking().size());
        for (Booking b : DataStore.getSemuaBooking()) {
            System.out.println("  " + b);
        }
    }

    private static void tesLogin(String name, String password) {
        User u = DataStore.login(name, password);
        if (u == null) {
            System.out.println("  " + name + " -> GAGAL (username/password salah)");
        } else {
            System.out.println("  " + name + " -> berhasil, role: " + u.getRole());
        }
    }

    private static void garis(String judul) {
        System.out.println();
        System.out.println("=== " + judul + " ===");
    }

    private static String rupiah(double nominal) {
        return "Rp " + String.format("%,.0f", nominal);
    }
}
