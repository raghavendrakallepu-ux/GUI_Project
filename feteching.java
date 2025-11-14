package product_select_selection;



import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class feteching extends JFrame implements ActionListener {
    JLabel jf, jt, jdn, pn;
    JTextField jtn, dname;
    JPasswordField jdp;
    JButton st;
    JLabel bg;
    ImageIcon ii;

    String tablename = "PRODUCTS";
    String DBname = "raghavendra";
    String DBpass = "root";

    public feteching() {
        setTitle("Database Fetcher");
        setSize(650, 700);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Background
        ii = new ImageIcon("C:\\Users\\HP\\eclipse-workspace\\GUI_Task\\taskassets\\simple-background-backgrounds-passion-simple-1-5c9b95d2b9dfb.png");
        bg = new JLabel(ii);
        bg.setBounds(0, 0, 650, 700);
        add(bg);

        jf = new JLabel("Fetch Product Information");
        jf.setFont(new Font("Times New Roman", Font.BOLD, 22));
        jf.setForeground(Color.YELLOW);
        jf.setBounds(170, 30, 350, 40);
        bg.add(jf);

        jt = new JLabel("Table Name:");
        jt.setFont(new Font("Times New Roman", Font.BOLD, 22));
        jt.setForeground(Color.BLACK);
        jt.setBounds(100, 150, 200, 30);
        bg.add(jt);

        jtn = new JTextField();
        jtn.setBounds(310, 150, 200, 30);
        bg.add(jtn);

        jdn = new JLabel("Database User:");
        jdn.setFont(new Font("Times New Roman", Font.BOLD, 22));
        jdn.setForeground(Color.BLACK);
        jdn.setBounds(100, 220, 200, 30);
        bg.add(jdn);

        dname = new JTextField();
        dname.setBounds(310, 220, 200, 30);
        bg.add(dname);

        pn = new JLabel("Password:");
        pn.setFont(new Font("Times New Roman", Font.BOLD, 22));
        pn.setForeground(Color.BLACK);
        pn.setBounds(100, 290, 200, 30);
        bg.add(pn);

        jdp = new JPasswordField();
        jdp.setBounds(310, 290, 200, 30);
        bg.add(jdp);

        st = new JButton("Fetch Data");
        st.setFont(new Font("Times New Roman", Font.BOLD, 18));
        st.setBackground(new Color(70, 130, 180));
        st.setForeground(Color.WHITE);
        st.setBounds(230, 380, 180, 40);
        st.addActionListener(this);
        bg.add(st);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        String tname = jtn.getText().trim();
        String Dname = dname.getText().trim();
        String pswd = new String(jdp.getPassword());

        if (tname.isEmpty() || Dname.isEmpty() || pswd.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields.");
            return;
        }

        if (tname.equalsIgnoreCase(tablename) && Dname.equalsIgnoreCase(DBname) && pswd.equals(DBpass)) {
            try {
                // ✅ Connect to Oracle Database
                Class.forName("oracle.jdbc.driver.OracleDriver");
                Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", Dname, pswd);

                // ✅ Fetch data
                String query = "SELECT * FROM " + tname;
                PreparedStatement psmt = con.prepareStatement(query);
                ResultSet rs = psmt.executeQuery();

                // ✅ Create new window to display data
                JFrame dataFrame = new JFrame("Fetched Data - " + tname);
                dataFrame.setSize(800, 500);
                dataFrame.setLocationRelativeTo(null);
                dataFrame.setDefaultCloseOperation(DISPOSE_ON_CLOSE);

                // ✅ Create table model
                DefaultTableModel model = new DefaultTableModel();
                JTable table = new JTable(model);
                JScrollPane scroll = new JScrollPane(table);
                dataFrame.add(scroll);

                // ✅ Get column names dynamically
                ResultSetMetaData rsmd = rs.getMetaData();
                int colCount = rsmd.getColumnCount();
                for (int i = 1; i <= colCount; i++) {
                    model.addColumn(rsmd.getColumnName(i));
                }

                // ✅ Add data to table
                while (rs.next()) {
                    Object[] row = new Object[colCount];
                    for (int i = 1; i <= colCount; i++) {
                        row[i - 1] = rs.getObject(i);
                    }
                    model.addRow(row);
                }

                con.close();
                rs.close();

                dataFrame.setVisible(true);
                JOptionPane.showMessageDialog(this, "✅ Data fetched successfully!");
                

            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "❌ Error fetching data: " + e.getMessage());
                e.printStackTrace();
            }

        } else {
            JOptionPane.showMessageDialog(this, "❌ Invalid credentials! Check your table name, username, or password.");
        }
    }

    public static void main(String[] args) {
        new feteching().setVisible(true);
    }
}
