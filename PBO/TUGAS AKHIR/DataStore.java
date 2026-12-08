import java.util.ArrayList;

/**
 * Penyimpanan data terpusat (sementara di memori).
 * Semua halaman GUI mengambil dan menyimpan data lewat class ini.
 */
public class DataStore {

    private static ArrayList<User> daftarUser = new ArrayList<User>();
    private static ArrayList<Booking> daftarBooking = new ArrayList<Booking>();
    private static Katalog katalog = new Katalog();
    private static int counterBooking = 0;

    private DataStore() { }   // class utilitas, tidak untuk di-new

    // ===== Data contoh =====
    public static void muatDataContoh() {
        daftarUser.clear();
        daftarBooking.clear();
        counterBooking = 0;
        katalog = new Katalog();

        daftarUser.add(new FG("admin", "admin123"));
        daftarUser.add(new Client("budi", "123"));
        daftarUser.add(new Client("sari", "123"));
    }

    // ===== User =====
    public static boolean usernameTerpakai(String name) {
        for (User u : daftarUser) {
            if (u.getName().equalsIgnoreCase(name)) {
                return true;
            }
        }
        return false;
    }

    /** Untuk Register. Return false kalau username sudah dipakai. */
    public static boolean tambahUser(User user) {
        if (usernameTerpakai(user.getName())) {
            return false;
        }
        daftarUser.add(user);
        return true;
    }

    /** Untuk Login. Return null kalau username atau password salah. */
    public static User login(String name, String password) {
        for (User u : daftarUser) {
            if (u.getName().equals(name) && u.getPassword().equals(password)) {
                return u;
            }
        }
        return null;
    }

    // ===== Paket (lewat Katalog) =====
    public static ArrayList<PaketFoto> getDaftarPaket() {
        return katalog.getDaftarPaket();
    }

    public static PaketFoto cariPaket(String kode) {
        return katalog.cariPaket(kode);
    }

    // ===== Booking =====
    public static String buatIdBooking() {
        counterBooking++;
        return String.format("BK-%03d", counterBooking);
    }

    public static void tambahBooking(Booking booking) {
        daftarBooking.add(booking);
    }

    /** Untuk fotografer: semua booking. */
    public static ArrayList<Booking> getSemuaBooking() {
        return new ArrayList<Booking>(daftarBooking);
    }

    /** Untuk klien: hanya booking miliknya. */
    public static ArrayList<Booking> getBookingMilik(Client client) {
        ArrayList<Booking> hasil = new ArrayList<Booking>();
        for (Booking b : daftarBooking) {
            if (b.getClient().getName().equals(client.getName())) {
                hasil.add(b);
            }
        }
        return hasil;
    }
}
