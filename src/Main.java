import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.KeyStroke;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.border.Border;

public class Main extends JFrame {

    private static final long serialVersionUID = 1L;
    private static final int LEBAR_FRAME = 750;
    private static final int TINGGI_FRAME = 480;
    private static final int UKURAN_GAMBAR = 190;
    private static final int TEBAL_BORDER_HOVER = 3;

    public Main() {
        super("Galeri Hewan");
        aturFrame();
        setJMenuBar(buatMenuBar());
        add(buatPanelKartu(), BorderLayout.CENTER);
        add(buatTombolSapa(), BorderLayout.SOUTH);
        setVisible(true);
    }

    private void aturFrame() {
        setSize(LEBAR_FRAME, TINGGI_FRAME);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        setIconImage(buatIkonFrame());
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                konfirmasiKeluar();
            }
        });
    }

    private JMenuBar buatMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu menuFile = new JMenu("File");
        menuFile.setMnemonic(KeyEvent.VK_F);

        JMenuItem itemSapaSemua = new JMenuItem("Sapa Semua Hewan");
        itemSapaSemua.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, InputEvent.CTRL_DOWN_MASK));
        itemSapaSemua.addActionListener(e -> JOptionPane.showMessageDialog(
                this,
                "Semua hewan senang disapa olehmu!",
                "Pesan",
                JOptionPane.INFORMATION_MESSAGE
        ));

        JMenuItem itemKeluar = new JMenuItem("Keluar");
        itemKeluar.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, InputEvent.CTRL_DOWN_MASK));
        itemKeluar.addActionListener(e -> konfirmasiKeluar());

        menuFile.add(itemSapaSemua);
        menuFile.addSeparator();
        menuFile.add(itemKeluar);

        JMenu menuBantuan = new JMenu("Bantuan");
        menuBantuan.setMnemonic(KeyEvent.VK_B);

        JMenuItem itemCaraInteraksi = new JMenuItem("Cara Interaksi");
        itemCaraInteraksi.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F1, 0));
        itemCaraInteraksi.addActionListener(e -> tampilkanPetunjuk());

        menuBantuan.add(itemCaraInteraksi);

        menuBar.add(menuFile);
        menuBar.add(menuBantuan);
        return menuBar;
    }

    private JPanel buatPanelKartu() {
        JPanel panelTengah = new JPanel(new GridLayout(1, 3, 20, 0));
        panelTengah.setBackground(Color.WHITE);
        panelTengah.setBorder(BorderFactory.createEmptyBorder(25, 25, 20, 25));

        panelTengah.add(buatKartuHewan(
                "Anjing",
                "dog.jpg",
                "Guk Guk",
                "Guk Guk! Ayo main lempar bola bersama!",
                "Anjing adalah sahabat setia yang ceria dan penuh energi."
        ));
        panelTengah.add(buatKartuHewan(
                "Kucing",
                "cat.jpg",
                "Meow Meow",
                "Meow Meow! Elus kepalaku dong!",
                "Kucing adalah hewan menggemaskan yang suka bermanja."
        ));
        panelTengah.add(buatKartuHewan(
                "Hamster",
                "hamster.jpg",
                "Ciittt Cittt",
                "Ciittt Cittt! Aku sedang asyik mengunyah kuaci!",
                "Hamster adalah hewan mungil yang lincah dan suka menyimpan camilan."
        ));

        return panelTengah;
    }

    JPanel buatKartuHewan(
            String namaHewan,
            String namaFileGambar,
            String suaraHewan,
            String sapaanHewan,
            String infoHewan
    ) {
        JPanel kartu = new JPanel(new BorderLayout(0, 10));
        kartu.setBackground(Color.WHITE);

        Border borderNormal = BorderFactory.createEmptyBorder(
                TEBAL_BORDER_HOVER, TEBAL_BORDER_HOVER, TEBAL_BORDER_HOVER, TEBAL_BORDER_HOVER
        );
        Border borderHover = BorderFactory.createLineBorder(Color.BLUE, TEBAL_BORDER_HOVER);

        JLabel labelGambar = new JLabel();
        labelGambar.setHorizontalAlignment(SwingConstants.CENTER);
        labelGambar.setVerticalAlignment(SwingConstants.CENTER);
        labelGambar.setBorder(borderNormal);
        labelGambar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        labelGambar.setToolTipText("Klik untuk menyapa " + namaHewan + " (klik kanan untuk opsi lain)");

        Dimension ukuranLabelGambar = new Dimension(
                UKURAN_GAMBAR + TEBAL_BORDER_HOVER * 2,
                UKURAN_GAMBAR + TEBAL_BORDER_HOVER * 2
        );
        labelGambar.setPreferredSize(ukuranLabelGambar);
        labelGambar.setMinimumSize(ukuranLabelGambar);
        labelGambar.setMaximumSize(ukuranLabelGambar);

        ImageIcon ikonGambar = muatGambarHewan(namaFileGambar);
        if (ikonGambar != null) {
            labelGambar.setIcon(ikonGambar);
        } else {
            labelGambar.setText("<html><center>[" + namaFileGambar + " tidak ditemukan]</center></html>");
            labelGambar.setOpaque(true);
            labelGambar.setBackground(Color.LIGHT_GRAY);
            labelGambar.setForeground(Color.DARK_GRAY);
        }

        JLabel labelSuara = new JLabel(suaraHewan, SwingConstants.CENTER);
        labelSuara.setFont(labelSuara.getFont().deriveFont(Font.BOLD));
        labelSuara.setForeground(Color.BLACK);

        JPopupMenu popupMenu = buatPopupHewan(namaHewan, sapaanHewan, infoHewan);

        labelGambar.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                labelGambar.setBorder(borderHover);
                labelSuara.setForeground(Color.BLUE);
                labelSuara.setText(suaraHewan + "!");
            }

            @Override
            public void mouseExited(MouseEvent e) {
                labelGambar.setBorder(borderNormal);
                labelSuara.setForeground(Color.BLACK);
                labelSuara.setText(suaraHewan);
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                if (SwingUtilities.isLeftMouseButton(e)) {
                    sapaHewan(namaHewan, sapaanHewan);
                }
            }

            @Override
            public void mousePressed(MouseEvent e) {
                tampilkanPopupJikaPemicu(e, popupMenu);
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                tampilkanPopupJikaPemicu(e, popupMenu);
            }
        });

        JPanel wadahGambar = new JPanel(new GridBagLayout());
        wadahGambar.setBackground(Color.WHITE);
        wadahGambar.add(labelGambar);

        kartu.add(wadahGambar, BorderLayout.CENTER);
        kartu.add(labelSuara, BorderLayout.SOUTH);

        return kartu;
    }

    private JPopupMenu buatPopupHewan(String namaHewan, String sapaanHewan, String infoHewan) {
        JPopupMenu popupMenu = new JPopupMenu();

        JMenuItem itemSapa = new JMenuItem("Sapa " + namaHewan);
        itemSapa.addActionListener(e -> sapaHewan(namaHewan, sapaanHewan));

        JMenuItem itemInfo = new JMenuItem("Info " + namaHewan);
        itemInfo.addActionListener(e -> JOptionPane.showMessageDialog(
                this,
                infoHewan,
                "Info " + namaHewan,
                JOptionPane.INFORMATION_MESSAGE
        ));

        popupMenu.add(itemSapa);
        popupMenu.add(itemInfo);
        return popupMenu;
    }

    private void tampilkanPopupJikaPemicu(MouseEvent e, JPopupMenu popupMenu) {
        if (e.isPopupTrigger()) {
            popupMenu.show(e.getComponent(), e.getX(), e.getY());
        }
    }

    private File cariFileGambar(String namaFile) {
        File langsung = new File(namaFile);
        if (langsung.exists() && langsung.isFile()) {
            return langsung;
        }

        File diInduk = new File("..", namaFile);
        if (diInduk.exists() && diInduk.isFile()) {
            return diInduk;
        }

        try {
            URL lokasiKode = Main.class.getProtectionDomain().getCodeSource().getLocation();
            if (lokasiKode != null) {
                File folderKode = new File(lokasiKode.toURI());
                if (folderKode.isFile()) {
                    folderKode = folderKode.getParentFile();
                }
                if (folderKode != null) {
                    File diFolderKode = new File(folderKode, namaFile);
                    if (diFolderKode.exists() && diFolderKode.isFile()) {
                        return diFolderKode;
                    }
                    File indukKode = folderKode.getParentFile();
                    if (indukKode != null) {
                        File diIndukKode = new File(indukKode, namaFile);
                        if (diIndukKode.exists() && diIndukKode.isFile()) {
                            return diIndukKode;
                        }
                    }
                }
            }
        } catch (URISyntaxException | SecurityException ignored) {
        }

        return null;
    }

    private ImageIcon muatGambarHewan(String namaFile) {
        File fileGambar = cariFileGambar(namaFile);
        if (fileGambar == null) {
            return null;
        }
        try {
            BufferedImage gambarAsli = ImageIO.read(fileGambar);
            if (gambarAsli == null) {
                return null;
            }
            BufferedImage gambarResize = new BufferedImage(
                    UKURAN_GAMBAR,
                    UKURAN_GAMBAR,
                    BufferedImage.TYPE_INT_ARGB
            );
            Graphics2D g2d = gambarResize.createGraphics();
            g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
            g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2d.drawImage(gambarAsli, 0, 0, UKURAN_GAMBAR, UKURAN_GAMBAR, null);
            g2d.dispose();
            return new ImageIcon(gambarResize);
        } catch (IOException e) {
            return null;
        }
    }

    private JButton buatTombolSapa() {
        JButton tombolSapa = new JButton("Sapa Mereka!");
        tombolSapa.setFont(tombolSapa.getFont().deriveFont(Font.BOLD));
        tombolSapa.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        tombolSapa.setFocusPainted(false);
        tombolSapa.addActionListener(e -> sapaSemuaHewanDariTombol());
        return tombolSapa;
    }

    private void sapaHewan(String namaHewan, String sapaanHewan) {
        JOptionPane.showMessageDialog(
                this,
                namaHewan + " berkata: \"" + sapaanHewan + "\"",
                "Sapa " + namaHewan,
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void sapaSemuaHewanDariTombol() {
        String pesan = "Halo teman-teman kecil!\n"
                + "Anjing: Guk Guk!\n"
                + "Kucing: Meow Meow!\n"
                + "Hamster: Ciittt Cittt!";
        JOptionPane.showMessageDialog(
                this,
                pesan,
                "Sapaan Terkirim",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void tampilkanPetunjuk() {
        String petunjuk = "\u2022 Arahkan kursor (hover) ke gambar hewan untuk efek sorotan.\n"
                + "\u2022 Klik gambar hewan untuk menyapa masing-masing hewan.\n"
                + "\u2022 Klik tombol 'Sapa Mereka!' di bagian bawah untuk menyapa semuanya.";
        JOptionPane.showMessageDialog(
                this,
                petunjuk,
                "Petunjuk",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    void konfirmasiKeluar() {
        Object[] pilihan = {"Ya", "Tidak"};
        int hasil = JOptionPane.showOptionDialog(
                this,
                "Kamu yakin gamau sapa mereka :(",
                "Konfirmasi Keluar",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                pilihan,
                pilihan[1]
        );
        if (hasil == JOptionPane.YES_OPTION) {
            dispose();
            System.exit(0);
        }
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
