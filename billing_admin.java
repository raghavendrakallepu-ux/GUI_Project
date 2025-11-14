package product_select_selection;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import com.itextpdf.text.*;
import com.itextpdf.text.Font;
import com.itextpdf.text.Image;
import com.itextpdf.text.pdf.*;

public class billing_admin extends JFrame {

    private java.awt.Image backgroundImage;
    private JTable table;
    private DefaultTableModel model;
    private JTextField gstField, discountField, totalField, dateField, qtyField;
    private JComboBox<String> productBox;

    public billing_admin() {
        setTitle("Admin Billing Page - Raghu Shop");
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // ---------- Background Image ----------
        backgroundImage = new ImageIcon().getImage();

        BackgroundPanel bgPanel = new BackgroundPanel();
        bgPanel.setLayout(new BorderLayout(10, 10));
        setContentPane(bgPanel);

        // ---------- Header ----------
        JLabel titleLabel = new JLabel("🛒 RAGHU SHOP - ADMIN BILLING PAGE", SwingConstants.CENTER);
        titleLabel.setFont(new Font());
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        bgPanel.add(titleLabel, BorderLayout.NORTH);

        // ---------- Grocery Items Panel ----------
        JPanel groceryPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        groceryPanel.setOpaque(false);

        JLabel productLabel = new JLabel("Select Item:");
        productLabel.setFont(new Font());
        productLabel.setForeground(Color.WHITE);

        String[] products = {
            "Rice - 60", "Sugar - 45", "Milk - 25", "Oil - 150", "Salt - 20",
            "Bread - 30", "Tea Powder - 120", "Soap - 40", "Shampoo - 90", "Toothpaste - 60"
        };
        productBox = new JComboBox<>(products);
        productBox.setFont(new Font("SansSerif", Font.BOLD, 15));

        JLabel qtyLabel = new JLabel("Qty:");
        qtyLabel.setFont(new Font());
        qtyLabel.setForeground(Color.WHITE);

        qtyField = new JTextField("1", 5);
        qtyField.setFont(new Font());

        groceryPanel.add(productLabel);
        groceryPanel.add(productBox);
        groceryPanel.add(qtyLabel);
        groceryPanel.add(qtyField);

        bgPanel.add(groceryPanel, BorderLayout.BEFORE_FIRST_LINE);

        // ---------- Table ----------
        String[] columnNames = {"Item ID", "Item Name", "Quantity", "Price", "Total"};
        model = new DefaultTableModel(columnNames, 0);
        table = new JTable(model);
        table.setFont(new Font("SansSerif", Font.BOLD, 16));
        table.setRowHeight(28);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        bgPanel.add(scrollPane, BorderLayout.CENTER);

        // ---------- Bottom Panel ----------
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setOpaque(false);

        // ---------- Calculation Fields ----------
        JPanel calcPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        calcPanel.setOpaque(false);

        JLabel dateLabel = new JLabel("Bill Date:");
        dateLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        dateLabel.setForeground(Color.WHITE);

        dateField = new JTextField(10);
        dateField.setFont(new Font("SansSerif", Font.BOLD, 16));
        dateField.setText(new SimpleDateFormat("dd-MM-yyyy").format(new Date()));

        JLabel gstLabel = new JLabel("GST (%):");
        gstLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        gstLabel.setForeground(Color.WHITE);

        gstField = new JTextField("18", 5);
        gstField.setFont(new Font("SansSerif", Font.BOLD, 16));

        JLabel discountLabel = new JLabel("Discount (%):");
        discountLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        discountLabel.setForeground(Color.WHITE);

        discountField = new JTextField("5", 5);
        discountField.setFont(new Font("SansSerif", Font.BOLD, 16));

        JLabel totalLabel = new JLabel("Total (₹):");
        totalLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        totalLabel.setForeground(Color.WHITE);

        totalField = new JTextField(10);
        totalField.setFont(new Font("SansSerif", Font.BOLD, 16));
        totalField.setEditable(false);

        calcPanel.add(dateLabel);
        calcPanel.add(dateField);
        calcPanel.add(gstLabel);
        calcPanel.add(gstField);
        calcPanel.add(discountLabel);
        calcPanel.add(discountField);
        calcPanel.add(totalLabel);
        calcPanel.add(totalField);

        bottomPanel.add(calcPanel, BorderLayout.NORTH);

        // ---------- Buttons ----------
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setOpaque(false);

        JButton btnAdd = new JButton("Add Item");
        JButton btnRemove = new JButton("Remove Item");
        JButton btnTotal = new JButton("Tally Bill");
        JButton btnPDF = new JButton("Print Bill (PDF)");
        JButton btnExit = new JButton("Exit");

        Font btnFont = new Font("SansSerif", Font.BOLD, 16);
        JButton[] buttons = {btnAdd, btnRemove, btnTotal, btnPDF, btnExit};

        for (JButton btn : buttons) {
            btn.setFont(btnFont);
            btn.setBackground(Color.BLACK);
            btn.setForeground(Color.WHITE);
            btn.setFocusPainted(false);
            btn.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
            buttonPanel.add(btn);
        }

        bottomPanel.add(buttonPanel, BorderLayout.SOUTH);
        bgPanel.add(bottomPanel, BorderLayout.SOUTH);

        // ---------- Button Actions ----------
        btnAdd.addActionListener(e -> addItem());
        btnRemove.addActionListener(e -> removeItem());
        btnTotal.addActionListener(e -> calculateTotal());
        btnPDF.addActionListener(e -> generatePDF());
        btnExit.addActionListener(e -> System.exit(0));
    }

    // ---------- Add Item ----------
    private void addItem() {
        String selected = (String) productBox.getSelectedItem();
        if (selected == null) return;

        String[] parts = selected.split("-");
        String name = parts[0].trim();
        double price = Double.parseDouble(parts[1].trim());
        int qty = Integer.parseInt(qtyField.getText());
        double total = price * qty;

        model.addRow(new Object[]{
            model.getRowCount() + 1, name, qty, price, total
        });
    }

    // ---------- Remove Selected Item ----------
    private void removeItem() {
        int row = table.getSelectedRow();
        if (row != -1) {
            model.removeRow(row);
        } else {
            JOptionPane.showMessageDialog(this, "Please select an item to remove!");
        }
    }

    // ---------- Calculate Total ----------
    private void calculateTotal() {
        double subtotal = 0.0;
        for (int i = 0; i < model.getRowCount(); i++) {
            subtotal += Double.parseDouble(model.getValueAt(i, 4).toString());
        }

        double gstPercent = Double.parseDouble(gstField.getText());
        double discountPercent = Double.parseDouble(discountField.getText());

        double gstAmount = subtotal * gstPercent / 100;
        double discountAmount = subtotal * discountPercent / 100;

        double total = subtotal + gstAmount - discountAmount;
        totalField.setText(String.format("%.2f", total));
    }

    // ---------- Generate PDF ----------
    private void generatePDF() {
        try {
            Document document = new Document();
            PdfWriter.getInstance(document, new FileOutputStream("C:\\Users\\ragha\\OneDrive\\Documents\\Project1\\Admin_Bill_Receipt.pdf"));
            document.open();

            Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 20);
            Paragraph title = new Paragraph("RAGHU SHOP\nADMIN INVOICE\n\n", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            document.add(title);

            document.add(new Paragraph("Bill Date: " + dateField.getText() + "\n\n"));

            PdfPTable pdfTable = new PdfPTable(5);
            pdfTable.setWidthPercentage(100);
            pdfTable.addCell("Item ID");
            pdfTable.addCell("Item Name");
            pdfTable.addCell("Quantity");
            pdfTable.addCell("Price");
            pdfTable.addCell("Total");

            for (int i = 0; i < model.getRowCount(); i++) {
                for (int j = 0; j < 5; j++) {
                    pdfTable.addCell(model.getValueAt(i, j).toString());
                }
            }

            document.add(pdfTable);
            document.add(new Paragraph("\nGST: " + gstField.getText() + "%"));
            document.add(new Paragraph("Discount: " + discountField.getText() + "%"));
            document.add(new Paragraph("Total Amount: ₹" + totalField.getText()));
            document.add(new Paragraph("\n\n✅ Bill Generated by Admin\nThank you for using Raghu Shop Billing System."));
            document.close();

            JOptionPane.showMessageDialog(this, "✅ PDF Bill generated successfully!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error generating PDF: " + e.getMessage());
        }
    }

    // ---------- Background Panel ----------
    private class BackgroundPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (backgroundImage != null) {
                g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
            }
        }
    }

    // ---------- Main ----------
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}
        SwingUtilities.invokeLater(() -> new billing_admin().setVisible(true));
    }
}
