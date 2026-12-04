import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class Main extends JFrame {

    private static final long serialVersionUID = 1L;

    public Main() {
        super("Galeri Hewan");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::new);
    }
}
