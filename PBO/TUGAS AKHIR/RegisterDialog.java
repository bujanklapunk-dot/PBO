import java.awt.*;
import javax.swing.*;

/** Form pendaftaran akun Client. Akun FG tidak bisa dibuat dari sini. */
public class RegisterDialog extends JDialog {

    private JTextField txtUsername = new JTextField(18);
    private JPasswordField txtPassword = new JPasswordField(18);
    private JPasswordField txtKonfirmasi = new JPasswordField(18);
    private JLabel lblPesan = new JLabel(" ");
    private String usernameBaru = null;

    public RegisterDialog(JFrame induk) {
        super(induk, "Daftar Akun Klien", true);
        setContentPane(buatPanel());
        pack();
        setResizable(false);
        setLocationRelativeTo(induk);
    }

    private JPanel buatPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 28, 20, 28));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 4, 6, 4);
        c.fill = GridBagConstraints.HORIZONTAL;

        c.gridy = 0; c.gridx = 0; panel.add(new JLabel("Username"), c);
        c.gridx = 1; panel.add(txtUsername, c);
        c.gridy = 1; c.gridx = 0; panel.add(new JLabel("Password"), c);
        c.gridx = 1; panel.add(txtPassword, c);
        c.gridy = 2; c.gridx = 0; panel.add(new JLabel("Ulangi password"), c);
        c.gridx = 1; panel.add(txtKonfirmasi, c);

        lblPesan.setForeground(new Color(180, 40, 40));
        c.gridy = 3; c.gridx = 0; c.gridwidth = 2; panel.add(lblPesan, c);

        JButton btnDaftar = new JButton("Daftar");
        JButton btnBatal = new JButton("Batal");
        JPanel tombol = new JPanel(new GridLayout(1, 2, 8, 0));
        tombol.add(btnDaftar);
        tombol.add(btnBatal);
        c.gridy = 4; panel.add(tombol, c);

        btnDaftar.addActionListener(e -> prosesDaftar());
        btnBatal.addActionListener(e -> dispose());
        getRootPane().setDefaultButton(btnDaftar);
        return panel;
    }

    private void prosesDaftar() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());
        String konfirmasi = new String(txtKonfirmasi.getPassword());

        if (username.length() < 3) {
            lblPesan.setText("Username minimal 3 karakter.");
        } else if (password.length() < 3) {
            lblPesan.setText("Password minimal 3 karakter.");
        } else if (!password.equals(konfirmasi)) {
            lblPesan.setText("Konfirmasi password tidak sama.");
        } else if (DataStore.usernameTerpakai(username)) {
            lblPesan.setText("Username sudah dipakai.");
        } else {
            DataStore.tambahUser(new Client(username, password));
            usernameBaru = username;
            dispose();
        }
    }

    /** Null kalau pendaftaran dibatalkan atau gagal. */
    public String getUsernameBaru() {
        return usernameBaru;
    }
}
