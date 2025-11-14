package product_select_selection;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class Main_frame extends JFrame {

    private Image backgroundImage;
    private JTable table;
    private DefaultTableModel model;

    public Main_frame() {
        setTitle("Grocery Items - Raghu Shop");
        setSize(800, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // ---------- Load Background Image ----------
        // ⚠️ Make sure this image path is correct and points to your actual image file
        backgroundImage = new ImageIcon("C:\\Users\\ragha\\OneDrive\\Documents\\Project1\\grocery_bg.jpg").getImage();
        // Example: new ImageIcon("C:/images/grocery_bg.jpg").getImage();

        // ---------- Background Panel ----------
        BackgroundPanel bgPanel = new BackgroundPanel();
        bgPanel.setLayout(new BorderLayout());
        setContentPane(bgPanel);

        // ---------- Title ----------
        JLabel titleLabel = new JLabel("GROCERY ITEMS", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 32));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        bgPanel.add(titleLabel, BorderLayout.NORTH);

        // ---------- Table ----------
        String[] columnNames = {"Item ID", "Item Name", "Quantity", "Price"};
        model = new DefaultTableModel(columnNames, 0);
        table = new JTable(model);
        table.setFont(new Font("SansSerif", Font.PLAIN, 16));
        table.setRowHeight(28);
        table.setOpaque(false);
        ((DefaultTableCellRenderer) table.getDefaultRenderer(Object.class)).setOpaque(false);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        bgPanel.add(scrollPane, BorderLayout.CENTER);

        // ---------- Buttons ----------
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout());
        buttonPanel.setOpaque(false);

        JButton btnAdd = new JButton("Add Item");
        JButton btnRemove = new JButton("Remove Item");
        JButton btnBack = new JButton("Back");
        JButton btnProceed = new JButton("Proceed");

        Font btnFont = new Font("SansSerif", Font.BOLD, 18);
        btnAdd.setFont(btnFont);
        btnRemove.setFont(btnFont);
        btnBack.setFont(btnFont);
        btnProceed.setFont(btnFont);

        // Button colors (optional aesthetic)
        btnAdd.setBackground(new Color(0, 153, 76));
        btnAdd.setForeground(Color.black);
        btnRemove.setBackground(new Color(204, 0, 0));
        btnRemove.setForeground(Color.black);
        btnBack.setBackground(new Color(0, 102, 204));
        btnBack.setForeground(Color.black);
        btnProceed.setBackground(new Color(255, 153, 0));
        btnProceed.setForeground(Color.black);

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnRemove);
        buttonPanel.add(btnBack);
        buttonPanel.add(btnProceed);
        bgPanel.add(buttonPanel, BorderLayout.SOUTH);

        // ---------- Add Sample Items ----------
        addSampleItems();

        // ---------- Button Actions ----------
        btnAdd.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addNewItem();
            }
        });

        btnRemove.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                removeSelectedItem();
            }
        });

        btnBack.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new SelectProductFrame().setVisible(true);
                dispose();
            }
        });

        btnProceed.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, "Proceeding to Billing Section...");
                // new BillingFrame().setVisible(true);
                dispose();
            }
        });
    }

    // ---------- Add Sample Items ----------
    private void addSampleItems() {
        Object[][] sampleItems = {
            {"101", "Rice (1kg)", "1", "70"},
            {"102", "Sugar (1kg)", "1", "45"},
            {"103", "Wheat Flour (1kg)", "1", "55"},
            {"104", "Salt (1kg)", "1", "25"},
            {"105", "Tea Powder (250g)", "1", "120"},
            {"106", "Cooking Oil (1L)", "1", "150"}
        };

        for (Object[] row : sampleItems) {
            model.addRow(row);
        }
    }

    // ---------- Add New Item ----------
    private void addNewItem() {
        JTextField itemId = new JTextField();
        JTextField itemName = new JTextField();
        JTextField quantity = new JTextField();
        JTextField price = new JTextField();

        Object[] message = {
            "Item ID:", itemId,
            "Item Name:", itemName,
            "Quantity:", quantity,
            "Price:", price
        };

        int option = JOptionPane.showConfirmDialog(null, message, "Add New Item", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            if (!itemId.getText().isEmpty() && !itemName.getText().isEmpty()) {
                model.addRow(new Object[]{
                    itemId.getText(), itemName.getText(), quantity.getText(), price.getText()
                });
            } else {
                JOptionPane.showMessageDialog(null, "Please fill all fields!");
            }
        }
    }

    // ---------- Remove Selected Item ----------
    private void removeSelectedItem() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            model.removeRow(selectedRow);
        } else {
            JOptionPane.showMessageDialog(null, "Please select an item to remove!");
        }
    }

    // ---------- Custom Background Panel ----------
    private class BackgroundPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (backgroundImage != null) {
                // Draw scaled image to fill the frame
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
            new Main_frame().setVisible(true);
        });
    }
}
