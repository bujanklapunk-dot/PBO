import javax.swing.*;

/** Titik masuk aplikasi GUI. (Main.java tetap dipakai untuk tes di console.) */
public class App {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // pakai tampilan bawaan Swing kalau gagal
        }
        DataStore.muatDataContoh();
        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}
