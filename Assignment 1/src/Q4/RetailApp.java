/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Q4;

/**
 *
 * @author root
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class RetailApp extends JFrame {
    // UI Components
    JTextField txtName, txtHomeAddr, txtHomePh, txtBizAddr, txtBizPh, txtFax, txtCell, txtPager, txtChildren, txtIncome, txtPhoto;
    JComboBox<String> comboMarital;
    JLabel lblPhoto;
    
    // JDBC Objects
    Connection conn;
    Statement stmt;
    ResultSet rs;

    public RetailApp() {
        setTitle("Retail Customer Management");
        setSize(600, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // --- 1. Form Panel ---
        JPanel pnlForm = new JPanel(new GridLayout(12, 2, 5, 5));
        pnlForm.add(new JLabel("Name:")); txtName = new JTextField(); pnlForm.add(txtName);
        pnlForm.add(new JLabel("Home Address:")); txtHomeAddr = new JTextField(); pnlForm.add(txtHomeAddr);
        pnlForm.add(new JLabel("Home Phone:")); txtHomePh = new JTextField(); pnlForm.add(txtHomePh);
        pnlForm.add(new JLabel("Biz Address:")); txtBizAddr = new JTextField(); pnlForm.add(txtBizAddr);
        pnlForm.add(new JLabel("Biz Phone:")); txtBizPh = new JTextField(); pnlForm.add(txtBizPh);
        pnlForm.add(new JLabel("Fax:")); txtFax = new JTextField(); pnlForm.add(txtFax);
        pnlForm.add(new JLabel("Cell:")); txtCell = new JTextField(); pnlForm.add(txtCell);
        pnlForm.add(new JLabel("Pager:")); txtPager = new JTextField(); pnlForm.add(txtPager);
        pnlForm.add(new JLabel("Marital Status:")); 
        comboMarital = new JComboBox<>(new String[]{"Single", "Married", "Divorced"}); pnlForm.add(comboMarital);
        pnlForm.add(new JLabel("No of Children:")); txtChildren = new JTextField(); pnlForm.add(txtChildren);
        pnlForm.add(new JLabel("Annual Income:")); txtIncome = new JTextField(); pnlForm.add(txtIncome);
        pnlForm.add(new JLabel("Photo Path:")); txtPhoto = new JTextField(); pnlForm.add(txtPhoto);

        // --- 2. Button Panels ---
        JPanel pnlControls = new JPanel(new GridLayout(2, 1));
        JPanel pnlNav = new JPanel(); // Navigation
        JPanel pnlCRUD = new JPanel(); // Actions

        JButton btnFirst = new JButton("|<");
        JButton btnPrev = new JButton("<");
        JButton btnNext = new JButton(">");
        JButton btnLast = new JButton(">|");
        pnlNav.add(btnFirst); pnlNav.add(btnPrev); pnlNav.add(btnNext); pnlNav.add(btnLast);

        JButton btnAdd = new JButton("Add New");
        JButton btnSave = new JButton("Save");
        JButton btnDel = new JButton("Delete");
        JButton btnFind = new JButton("Find (Name)");
        JButton btnAvg = new JButton("Avg Married Income");
        pnlCRUD.add(btnAdd); pnlCRUD.add(btnSave); pnlCRUD.add(btnDel); pnlCRUD.add(btnFind); pnlCRUD.add(btnAvg);

        pnlControls.add(pnlNav);
        pnlControls.add(pnlCRUD);

        add(pnlForm, BorderLayout.CENTER);
        add(pnlControls, BorderLayout.SOUTH);

        connectToDB();

        // --- 3. Event Listeners ---
        btnNext.addActionListener(e -> { try { if(rs.next()) display(); } catch(Exception ex){} });
        btnPrev.addActionListener(e -> { try { if(rs.previous()) display(); } catch(Exception ex){} });
        btnFirst.addActionListener(e -> { try { if(rs.first()) display(); } catch(Exception ex){} });
        btnLast.addActionListener(e -> { try { if(rs.last()) display(); } catch(Exception ex){} });

        btnAdd.addActionListener(e -> clearFields());

        btnSave.addActionListener(e -> saveData());

        btnAvg.addActionListener(e -> showAverageIncome());

        btnFind.addActionListener(e -> findRecord());

        setVisible(true);
    }

    private void connectToDB() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/retailer", "root", "root");
            stmt = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            rs = stmt.executeQuery("SELECT * FROM customers");
            if (rs.next()) display();
        } catch (Exception e) { e.printStackTrace(); }
    }

    private void display() throws Exception {
        txtName.setText(rs.getString("name"));
        txtHomeAddr.setText(rs.getString("home_addr"));
        txtHomePh.setText(rs.getString("home_phone"));
        txtBizAddr.setText(rs.getString("biz_addr"));
        txtBizPh.setText(rs.getString("biz_phone"));
        txtFax.setText(rs.getString("fax"));
        txtCell.setText(rs.getString("cell_phone"));
        txtPager.setText(rs.getString("pager"));
        comboMarital.setSelectedItem(rs.getString("marital_status"));
        txtChildren.setText(rs.getString("children"));
        txtIncome.setText(rs.getString("annual_income"));
        txtPhoto.setText(rs.getString("photo_path"));
    }

    private void clearFields() {
        txtName.setText(""); txtHomeAddr.setText(""); txtHomePh.setText("");
        txtBizAddr.setText(""); txtBizPh.setText(""); txtFax.setText("");
        txtCell.setText(""); txtPager.setText(""); txtChildren.setText("");
        txtIncome.setText(""); txtPhoto.setText("");
    }

    private void saveData() {
        try {
            String sql = "INSERT INTO customers (name, home_addr, home_phone, biz_addr, biz_phone, fax, cell_phone, pager, marital_status, children, annual_income, photo_path) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, txtName.getText());
            ps.setString(2, txtHomeAddr.getText());
            ps.setString(3, txtHomePh.getText());
            ps.setString(4, txtBizAddr.getText());
            ps.setString(5, txtBizPh.getText());
            ps.setString(6, txtFax.getText());
            ps.setString(7, txtCell.getText());
            ps.setString(8, txtPager.getText());
            ps.setString(9, comboMarital.getSelectedItem().toString());
            ps.setInt(10, Integer.parseInt(txtChildren.getText()));
            ps.setDouble(11, Double.parseDouble(txtIncome.getText()));
            ps.setString(12, txtPhoto.getText());
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Record Saved!");
            refreshData();
        } catch (Exception e) { e.printStackTrace(); }
    }

    private void showAverageIncome() {
        try {
            CallableStatement cs = conn.prepareCall("{call GetAvgMarriedIncome(?)}");
            cs.registerOutParameter(1, Types.DOUBLE);
            cs.execute();
            double avg = cs.getDouble(1);
            JOptionPane.showMessageDialog(this, "Average Salary (Married): " + avg);
        } catch (Exception e) { e.printStackTrace(); }
    }

    private void findRecord() {
        String nameToFind = JOptionPane.showInputDialog("Enter Customer Name:");
        try {
            rs.beforeFirst();
            boolean found = false;
            while (rs.next()) {
                if (rs.getString("name").equalsIgnoreCase(nameToFind)) {
                    display();
                    found = true;
                    break;
                }
            }
            if (!found) JOptionPane.showMessageDialog(this, "Not Found");
        } catch (Exception e) { e.printStackTrace(); }
    }

    private void refreshData() throws Exception {
        rs = stmt.executeQuery("SELECT * FROM customers");
        if (rs.last()) display();
    }

    public static void main(String[] args) {
        new RetailApp();
    }
}
