package product_select_selection;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class homepage_shop extends JFrame {

    private Image backgroundImage;

    public homepage_shop() {
        setTitle("Raghu Shop - Home Page"); // Frame title
        setSize(500, 400);
        setLocationRelativeTo(null); // Center on screen
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // --------- Load Background Image ----------
        // Make sure to include the image file name (example: shopbg.jpg)
        backgroundImage = new ImageIcon("C:\\Users\\ragha\\OneDrive\\Documents\\Project1\\batmen.jpg").getImage();
        // Example: new ImageIcon("C:/images/shopbg.jpg").getImage();

        // Create custom panel with background image
        BackgroundPanel bgPanel = new BackgroundPanel();
        bgPanel.setLayout(new BorderLayout());
        setContentPane(bgPanel); // Set this as main content panel

        // ---------- Title Label ----------
        JLabel titleLabel = new JLabel("RAGHU SHOP", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 36)); // Bold and large font
        titleLabel.setForeground(Color.green); // White text on image background
        bgPanel.add(titleLabel, BorderLayout.CENTER);

        // ---------- Buttons Panel ----------
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout());
        buttonPanel.setOpaque(false); // Transparent panel (so background shows)

        JButton btnEnter = new JButton("Enter");
        JButton btnExit = new JButton("Exit");

        btnEnter.setFont(new Font("SansSerif", Font.PLAIN, 18));
        btnExit.setFont(new Font("SansSerif", Font.PLAIN, 18));

        buttonPanel.add(btnEnter);
        buttonPanel.add(btnExit);
        bgPanel.add(buttonPanel, BorderLayout.SOUTH);

        // ---------- Button Actions ----------
        btnEnter.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, "Welcome to Raghu Shop POS System!");
                // You can open your RetailPOS JFrame here later
                // new RetailPOS().setVisible(true);
            }
        });

        btnExit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0); // Close the app
            }
        });
    }

    // ---------- Custom Panel Class for Background ----------
    private class BackgroundPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (backgroundImage != null) {
                // Scale image to fit window
                g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
            }
        }
    }

    // ---------- Main Method ----------
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> {
            homepage_shop h = new homepage_shop();
            h.setVisible(true);
        });
    }
}
