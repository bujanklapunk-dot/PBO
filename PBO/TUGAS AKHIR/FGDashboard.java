import javax.swing.*;

public class FGDashboard extends DashboardFrame {

    private final FG fg;

    public FGDashboard(FG fg) {
        super(fg, "Dashboard Fotografer");
        this.fg = fg;
        susunTampilan();
    }

    @Override
    protected JPanel buatKonten() {
        int total = DataStore.getSemuaBooking().size();
        int menunggu = 0;
        for (Booking b : DataStore.getSemuaBooking()) {
            if (b.getStatus() == StatusBooking.Dipesan) {
                menunggu++;
            }
        }
        return panelRingkasan("Booking masuk", String.valueOf(total),
                menunggu + " menunggu konfirmasi. Daftar booking dan ubah status menyusul.");
    }
}
