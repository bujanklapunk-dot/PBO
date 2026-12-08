import java.awt.*;
import javax.swing.*;

/**
 * Class induk (abstract) untuk semua dashboard.
 * Header dan tombol logout dibuat di sini, isi tengah dibuat oleh class anak.
 */
abstract class DashboardFrame extends JFrame {

    protected final User user;

    protected DashboardFrame(User user, String judul) {
        super("PhotoBook - " + judul);
        this.user = user;
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(820, 540);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
    }

    /** Dipanggil class anak di baris terakhir constructor-nya. */
    protected final void susunTampilan() {
        add(buatHeader(), BorderLayout.NORTH);
        add(buatKonten(), BorderLayout.CENTER);
    }

    /** Isi bagian tengah. Berbeda untuk Client dan FG (polymorphism). */
    protected abstract JPanel buatKonten();

    private JPanel buatHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));
        header.setBackground(new Color(35, 45, 63));

        JLabel lblSapa = new JLabel("Halo, " + user.getName() + "  (" + user.getRole() + ")");
        lblSapa.setForeground(Color.WHITE);
        lblSapa.setFont(lblSapa.getFont().deriveFont(Font.BOLD, 15f));

        JButton btnLogout = new JButton("Logout");
        btnLogout.addActionListener(e -> logout());

        header.add(lblSapa, BorderLayout.WEST);
        header.add(btnLogout, BorderLayout.EAST);
        return header;
    }

    private void logout() {
        int pilih = JOptionPane.showConfirmDialog(this,
                "Yakin ingin logout?", "Logout", JOptionPane.YES_NO_OPTION);
        if (pilih == JOptionPane.YES_OPTION) {
            dispose();
            new LoginFrame().setVisible(true);
        }
    }

    /** Panel ringkasan sederhana: judul, angka besar, dan catatan. */
    protected JPanel panelRingkasan(String judul, String angka, String catatan) {
        JPanel luar = new JPanel(new GridBagLayout());
        JPanel isi = new JPanel();
        isi.setLayout(new BoxLayout(isi, BoxLayout.Y_AXIS));

        JLabel l1 = new JLabel(judul);
        l1.setFont(l1.getFont().deriveFont(16f));
        l1.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel l2 = new JLabel(angka);
        l2.setFont(l2.getFont().deriveFont(Font.BOLD, 54f));
        l2.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel l3 = new JLabel(catatan);
        l3.setForeground(Color.GRAY);
        l3.setAlignmentX(Component.CENTER_ALIGNMENT);

        isi.add(l1);
        isi.add(l2);
        isi.add(Box.createVerticalStrut(8));
        isi.add(l3);
        luar.add(isi);
        return luar;
    }
}
