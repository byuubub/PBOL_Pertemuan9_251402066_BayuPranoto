import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.KeyStroke;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main extends JFrame {

    private static final long serialVersionUID = 1L;
    private static final int LEBAR_FRAME = 750;
    private static final int TINGGI_FRAME = 480;

    public Main() {
        super("Galeri Hewan");
        aturFrame();
        setJMenuBar(buatMenuBar());
        setVisible(true);
    }

    private void aturFrame() {
        setSize(LEBAR_FRAME, TINGGI_FRAME);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        setIconImage(buatIkonFrame());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    private JMenuBar buatMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu menuFile = new JMenu("File");
        menuFile.setMnemonic(KeyEvent.VK_F);

        JMenuItem itemSapaSemua = new JMenuItem("Sapa Semua Hewan");
        itemSapaSemua.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, InputEvent.CTRL_DOWN_MASK));

        JMenuItem itemKeluar = new JMenuItem("Keluar");
        itemKeluar.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, InputEvent.CTRL_DOWN_MASK));

        menuFile.add(itemSapaSemua);
        menuFile.addSeparator();
        menuFile.add(itemKeluar);

        JMenu menuBantuan = new JMenu("Bantuan");
        menuBantuan.setMnemonic(KeyEvent.VK_B);

        JMenuItem itemCaraInteraksi = new JMenuItem("Cara Interaksi");
        itemCaraInteraksi.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F1, 0));

        menuBantuan.add(itemCaraInteraksi);

        menuBar.add(menuFile);
        menuBar.add(menuBantuan);
        return menuBar;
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
