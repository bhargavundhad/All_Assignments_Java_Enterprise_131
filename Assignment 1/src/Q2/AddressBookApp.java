/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Q2;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.HeadlessException;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author root
 */
public class AddressBookApp extends JFrame {

    private ArrayList<AddressEntity> addressList = new ArrayList<>();

    private JTextField txtname, txtHomeAdr, txtHomePhon, txtBusAdd, txtBusPho, txtFax, txtCell, txtPager;
    private JTable table;
    private DefaultTableModel tableModel;

   

    public AddressBookApp() {
        JPanel inPanel = new JPanel(new GridLayout(8, 2, 10, 10)); // Changed to 8 rows, 2 columns for better look
        inPanel.setBorder(BorderFactory.createTitledBorder("Contact Details"));

        // 2. INITIALIZE ALL FIELDS (Crucial to prevent NullPointerException)
        txtname = new JTextField();
        txtHomeAdr = new JTextField();
        txtHomePhon = new JTextField();
        txtBusAdd = new JTextField();
        txtBusPho = new JTextField();
        txtFax = new JTextField();
        txtCell = new JTextField();
        txtPager = new JTextField();

        // 3. ADD LABELS AND FIELDS TO THE PANEL
        inPanel.add(new JLabel("Name:"));
        inPanel.add(txtname);
        inPanel.add(new JLabel("Home Address:"));
        inPanel.add(txtHomeAdr);
        inPanel.add(new JLabel("Home Phone:"));
        inPanel.add(txtHomePhon);
        inPanel.add(new JLabel("Business Address:"));
        inPanel.add(txtBusAdd);
        inPanel.add(new JLabel("Business Phone:"));
        inPanel.add(txtBusPho);
        inPanel.add(new JLabel("Fax:"));
        inPanel.add(txtFax);
        inPanel.add(new JLabel("Cell:"));
        inPanel.add(txtCell);
        inPanel.add(new JLabel("Pager:"));
        inPanel.add(txtPager);

        String[] columns = {"Name", "Cell", "Home Phone", "Business"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);

        JPanel buttonPanel = new JPanel();
        JButton btnAdd = new JButton("Add");
        JButton btnDelete = new JButton("Delete");
        JButton btnFind = new JButton("Find");
        JButton btnUpdate = new JButton("Update");

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnFind);
        buttonPanel.add(btnUpdate);

        add(inPanel, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        btnAdd.addActionListener(e -> {
            // 1. Collect data from fields
            AddressEntity newEntry = new AddressEntity(
                    txtname.getText(),
                    txtHomeAdr.getText(),
                    txtHomePhon.getText(),
                    txtBusAdd.getText(),
                    txtBusPho.getText(),
                    txtFax.getText(),
                    txtCell.getText(),
                    txtPager.getText()
            );

            addressList.add(newEntry);

            tableModel.addRow(new Object[]{
                newEntry.getName(),
                newEntry.getCell(),
                newEntry.getHomePhone()
            });

            clearFields();
        });

        btnDelete.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow != -1) {
                // Remove from the ArrayList and TableModel
                addressList.remove(selectedRow);
                tableModel.removeRow(selectedRow);
            } else {
                JOptionPane.showMessageDialog(this, "Please select a row to delete.");
            }
        });

        btnFind.addActionListener(e -> {
            String searchName = JOptionPane.showInputDialog("Enter name to search:");
            for (int i = 0; i < addressList.size(); i++) {
                if (addressList.get(i).getName().equalsIgnoreCase(searchName)) {
                    table.setRowSelectionInterval(i, i); // Highlighting the row
                    table.scrollRectToVisible(table.getCellRect(i, 0, true)); // Scroll to it
                    return;
                }
            }
            JOptionPane.showMessageDialog(this, "Contact not found.");
        });

        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                // Get the entry from your list based on the table row
                AddressEntity entry = addressList.get(row);

                // Fill the text fields with the data
                txtname.setText(entry.getName());
                txtCell.setText(entry.getCell());
                txtHomePhon.setText(entry.getHomePhone());
                // ... fill the rest of the fields ...
            }
        });

        btnUpdate.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                // 1. Get the existing object from the list
                AddressEntity entry = addressList.get(row);

                // 2. Update the object's fields with current text field values
                entry.setName(txtname.getText());
                entry.setCell(txtCell.getText());
                // ... update all other fields using setters ...

                // 3. Update the table view so it shows the new data
                tableModel.setValueAt(txtname.getText(), row, 0); // Update Name column
                tableModel.setValueAt(txtCell.getText(), row, 1); // Update Cell column

                JOptionPane.showMessageDialog(this, "Record Updated!");
            }
        });

    }

    // Place this inside your AddressBookApp class, at the bottom
    private void clearFields() {
        txtname.setText("");
        txtHomeAdr.setText("");
        txtHomePhon.setText("");
        txtBusAdd.setText("");
        txtBusPho.setText("");
        txtFax.setText("");
        txtCell.setText("");
        txtPager.setText("");
    }

}
