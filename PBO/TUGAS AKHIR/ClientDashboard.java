import javax.swing.*;

public class ClientDashboard extends DashboardFrame {

    private final Client client;

    public ClientDashboard(Client client) {
        super(client, "Dashboard Klien");
        this.client = client;
        susunTampilan();
    }

    @Override
    protected JPanel buatKonten() {
        int jumlah = DataStore.getBookingMilik(client).size();
        return panelRingkasan("Booking kamu", String.valueOf(jumlah),
                "Katalog, form booking, dan tracking status menyusul di tahap berikutnya.");
    }
}
