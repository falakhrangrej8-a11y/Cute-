import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.util.Random;

public class CuteApp extends JFrame {

    private JButton yesButton, noButton;
    private JLabel messageLabel, cuteCharLabel;
    private Random random = new Random();

    public CuteApp() {
        setTitle("Am I Pretty?");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 600);
        setMinimumSize(new Dimension(400, 500));

        // Main panel for image + text
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(255, 228, 235));
        add(mainPanel);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20, 20, 20, 20);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.CENTER;

        // Cinnamoroll image
        ImageIcon icon = new ImageIcon(getClass().getResource("/images/Cinnamoroll-PNG-Photos.png"));
        Image img = icon.getImage();
        BufferedImage scaledImg = new BufferedImage(200, 200, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = scaledImg.createGraphics();
        g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g2d.drawImage(img, 0, 0, 200, 200, null);
        g2d.dispose();
        cuteCharLabel = new JLabel(new ImageIcon(scaledImg));
        mainPanel.add(cuteCharLabel, gbc);

        // Message label
        gbc.gridy = 1;
        messageLabel = new JLabel("Do you think I am pretty?", SwingConstants.CENTER);
        messageLabel.setFont(new Font("Comic Sans MS", Font.BOLD, 24));
        messageLabel.setForeground(new Color(255, 105, 180));
        mainPanel.add(messageLabel, gbc);

        // Layered pane for buttons (so No button can move freely)
        JLayeredPane buttonLayer = new JLayeredPane();
        buttonLayer.setPreferredSize(new Dimension(500, 200));
        gbc.gridy = 2;
        mainPanel.add(buttonLayer, gbc);

        // Yes button
        yesButton = new JButton("Yes 💖");
        yesButton.setBounds(100, 50, 120, 50);
        yesButton.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 18));
        yesButton.setBackground(new Color(255, 192, 203));
        yesButton.setFocusPainted(false);
        yesButton.setBorder(BorderFactory.createLineBorder(Color.PINK, 3, true));
        yesButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(this,
                    "Awww! I knew it! You’re the sweetest! (✿◠‿◠) 💕",
                    "Yay!", JOptionPane.INFORMATION_MESSAGE);
        });
        buttonLayer.add(yesButton, JLayeredPane.DEFAULT_LAYER);

        // No button
        noButton = new JButton("No 😅");
        noButton.setBounds(280, 50, 120, 50);
        noButton.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 18));
        noButton.setBackground(new Color(255, 182, 193));
        noButton.setFocusPainted(false);
        noButton.setBorder(BorderFactory.createLineBorder(Color.PINK, 3, true));
        buttonLayer.add(noButton, JLayeredPane.PALETTE_LAYER);

        // Mouse hover effect for No button
        noButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                moveNoButton(buttonLayer);
            }
        });
    }

    private void moveNoButton(JLayeredPane parent) {
        int maxX = parent.getWidth() - noButton.getWidth();
        int maxY = parent.getHeight() - noButton.getHeight();

        int x = random.nextInt(Math.max(maxX, 1));
        int y = random.nextInt(Math.max(maxY, 1));

        noButton.setLocation(x, y);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CuteApp app = new CuteApp();
            app.setVisible(true);
        });
    }
}
