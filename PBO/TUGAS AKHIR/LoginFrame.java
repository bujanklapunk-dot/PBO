import java.awt.*;
import javax.swing.*;

public class LoginFrame extends JFrame {

    private JTextField txtUsername = new JTextField(18);
    private JPasswordField txtPassword = new JPasswordField(18);
    private JLabel lblPesan = new JLabel(" ");

    public LoginFrame() {
        super("PhotoBook - Login");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setContentPane(buatPanel());
        pack();
        setResizable(false);
        setLocationRelativeTo(null);
    }

    private JPanel buatPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(24, 32, 24, 32));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 4, 6, 4);
        c.fill = GridBagConstraints.HORIZONTAL;

        JLabel judul = new JLabel("PhotoBook", SwingConstants.CENTER);
        judul.setFont(judul.getFont().deriveFont(Font.BOLD, 26f));
        JLabel sub = new JLabel("Booking sesi foto dengan nyaman", SwingConstants.CENTER);
        sub.setForeground(Color.GRAY);

        c.gridx = 0; c.gridy = 0; c.gridwidth = 2; panel.add(judul, c);
        c.gridy = 1; panel.add(sub, c);

        c.gridwidth = 1;
        c.gridy = 2; c.gridx = 0; panel.add(new JLabel("Username"), c);
        c.gridx = 1; panel.add(txtUsername, c);
        c.gridy = 3; c.gridx = 0; panel.add(new JLabel("Password"), c);
        c.gridx = 1; panel.add(txtPassword, c);

        c.gridy = 4; c.gridx = 0; c.gridwidth = 2; panel.add(lblPesan, c);

        JButton btnLogin = new JButton("Login");
        JButton btnDaftar = new JButton("Daftar");
        JPanel tombol = new JPanel(new GridLayout(1, 2, 8, 0));
        tombol.add(btnLogin);
        tombol.add(btnDaftar);
        c.gridy = 5; panel.add(tombol, c);

        // Petunjuk akun contoh: hapus baris ini sebelum dikumpulkan kalau tidak perlu
        JLabel hint = new JLabel("Akun contoh: budi / 123  |  admin / admin123", SwingConstants.CENTER);
        hint.setForeground(Color.GRAY);
        hint.setFont(hint.getFont().deriveFont(11f));
        c.gridy = 6; panel.add(hint, c);

        btnLogin.addActionListener(e -> prosesLogin());
        btnDaftar.addActionListener(e -> bukaRegister());
        getRootPane().setDefaultButton(btnLogin);
        return panel;
    }

    private void tampilPesan(String teks, boolean error) {
        lblPesan.setForeground(error ? new Color(180, 40, 40) : new Color(30, 120, 60));
        lblPesan.setText(teks);
    }

    private void prosesLogin() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            tampilPesan("Username dan password wajib diisi.", true);
            return;
        }

        User user = DataStore.login(username, password);
        if (user == null) {
            tampilPesan("Username atau password salah.", true);
            txtPassword.setText("");
            txtPassword.requestFocus();
            return;
        }
        bukaDashboard(user);
    }

    /** Dashboard dipilih dari role user: inilah polymorphism di sisi GUI. */
    private void bukaDashboard(User user) {
        DashboardFrame dashboard;
        if (user.getRole().equals("Client")) {
            dashboard = new ClientDashboard((Client) user);
        } else {
            dashboard = new FGDashboard((FG) user);
        }
        dashboard.setVisible(true);
        dispose();
    }

    private void bukaRegister() {
        RegisterDialog dialog = new RegisterDialog(this);
        dialog.setVisible(true);

        if (dialog.getUsernameBaru() != null) {
            txtUsername.setText(dialog.getUsernameBaru());
            txtPassword.setText("");
            txtPassword.requestFocus();
            tampilPesan("Akun berhasil dibuat. Silakan login.", false);
        }
    }
}
