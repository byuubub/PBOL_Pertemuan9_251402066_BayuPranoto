import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main extends JFrame {

    private static final long serialVersionUID = 1L;
    private static final int LEBAR_FRAME = 750;
    private static final int TINGGI_FRAME = 480;

    public Main() {
        super("Galeri Hewan");
        aturFrame();
        setVisible(true);
    }

    private void aturFrame() {
        setSize(LEBAR_FRAME, TINGGI_FRAME);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        setIconImage(buatIkonFrame());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    private Image buatIkonFrame() {
        int ukuran = 32;
        BufferedImage ikon = new BufferedImage(ukuran, ukuran, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = ikon.createGraphics();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2d.setColor(new Color(41, 121, 255));
        g2d.fillRoundRect(1, 1, ukuran - 2, ukuran - 2, 10, 10);

        g2d.setColor(Color.WHITE);
        g2d.fillOval(9, 15, 14, 11);
        g2d.fillOval(6, 10, 5, 6);
        g2d.fillOval(11, 6, 5, 6);
        g2d.fillOval(16, 6, 5, 6);
        g2d.fillOval(21, 10, 5, 6);

        g2d.dispose();
        return ikon;
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }

        SwingUtilities.invokeLater(Main::new);
    }
}
