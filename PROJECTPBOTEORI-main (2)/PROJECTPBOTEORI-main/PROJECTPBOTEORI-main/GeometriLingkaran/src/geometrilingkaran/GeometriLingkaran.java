package geometrilingkaran;

import ui.MainFrame;
import javax.swing.SwingUtilities;

public class GeometriLingkaran {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}