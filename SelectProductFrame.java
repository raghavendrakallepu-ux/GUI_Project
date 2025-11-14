package product_select_selection;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SelectProductFrame extends JFrame {

    private Image backgroundImage;

    public SelectProductFrame() {
        setTitle("Select Products - Raghu Shop");
        setSize(600, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // ---------- Load Background Image ----------
        backgroundImage = new ImageIcon("C:\\Users\\ragha\\OneDrive\\Documents\\Project1\\products_bg.jpg").getImage();
        // Example: new ImageIcon("C:/images/products_bg.jpg").getImage();

        // ---------- Custom Background Panel ----------
        BackgroundPanel bgPanel = new BackgroundPanel();
        bgPanel.setLayout(new BorderLayout());
        setContentPane(bgPanel);

        // ---------- Title Label ----------
        JLabel titleLabel = new JLabel("SELECT PRODUCTS", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 32));
        titleLabel.setForeground(Color.blue);
        bgPanel.add(titleLabel, BorderLayout.CENTER);

        // ---------- Button Panel ----------
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout());
        buttonPanel.setOpaque(false);

        JButton btnBack = new JButton("Back");
        JButton btnProceed = new JButton("Proceed");

        btnBack.setFont(new Font("SansSerif", Font.PLAIN, 18));
        btnProceed.setFont(new Font("SansSerif", Font.PLAIN, 18));

        buttonPanel.add(btnBack);
        buttonPanel.add(btnProceed);
        bgPanel.add(buttonPanel, BorderLayout.SOUTH);

        // ---------- Button Actions ----------
        btnBack.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Go back to Home Page
                new homepage_shop().setVisible(true);
                dispose();
            }
        });

        btnProceed.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, "Proceeding to Billing Section...");
                // You can later open your Billing JFrame here
                // new BillingFrame().setVisible(true);
                dispose();
            }
        });
    }

    // ---------- Custom Panel for Background ----------
    private class BackgroundPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (backgroundImage != null) {
                g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
            }
        }
    }

    // ---------- Main for testing ----------
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> {
            new SelectProductFrame().setVisible(true);
        });
    }
}
