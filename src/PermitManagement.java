package src;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.*;

public class PermitManagement extends JPanel {
    private final JLabel searchPersonLabel;
    private final JTextField searchPersonNameField;
    private final JButton searchButton;
    private final JButton resetTableButton;
    private JScrollPane jsp;
    private ResultSet rs;
    private ResultSet searchRS;
    private JTable table;
    private static PersonDB personDB;
    private static PermitDB permitDB;
    private static VehicleDB vehicleDB;
    int modifyCol = 1; // modify permit column index
    int deleteCol = 5; // delete permit column index
    static String permitID;
    boolean search = false;
    static String searchKey;

    public PermitManagement(PermitDB permitDB, PersonDB personDB, VehicleDB vehicleDB) {
        this.permitDB = permitDB;
        this.personDB = personDB;
        this.vehicleDB = vehicleDB;

        setLayout(null);

        searchPersonLabel = new JLabel("Search Person Here");
        searchPersonLabel.setBounds(700,40,300,25);

        searchPersonNameField = new JTextField();
        searchPersonNameField.setBounds(700,83,180,25);

        createTable();

        searchButton = new JButton("Search for Person");
        searchButton.addActionListener(new searchButton());
        searchButton.setBounds(700,120,180,25);

        resetTableButton = new JButton("Reset Table");
        resetTableButton.addActionListener(new resetTableButton());
        resetTableButton.setBounds(700,160,180,25);

        this.add(searchPersonLabel);
        this.add(searchPersonNameField);
        this.add(searchButton);
        this.add(resetTableButton);

        setVisible(true);
    } // end window

    private void createTable() {
        Object rowData[][] = {{"Row1-Column1", "Row1-Column2", "Row1-Column3", "Row1-Column4", "Row1-Column5", "Row1-Column6"}};
        Object columnNames[] = {"Name", "Modify Permit", "Permit Number", "Permit Type", "Expiration Date", "Delete Permit"};

        DefaultTableModel mTableModel = new DefaultTableModel(rowData, columnNames);

        mTableModel.removeRow(0);

        Object[] rows;

        if (search == true) {
            try {
                rs = permitDB.getPermitSearch(searchKey);
                while (rs.next()) {
                    // add values to temp row
                    rows = new Object[]{rs.getString("name"), "Permit", rs.getString("permitID"), rs.getString("permitType"),
                            rs.getString("permitExpiration"), "           [X]"};
                    mTableModel.addRow(rows);
                }
            } catch (SQLException e) {
                System.out.println("Table Making Failed!");
            }
        } else {
            try {
                rs = permitDB.getPermits();
                while (rs.next()) {
                    rows = new Object[]{rs.getString("name"), "           \u270E", rs.getString("permitID"), rs.getString("permitType"),
                            rs.getString("permitExpiration"), "           [X]"};
                    mTableModel.addRow(rows);
                }
            } catch (SQLException e) {
                System.out.println("Table Making Failed!");
            }
        }

        table = new JTable(mTableModel);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        jsp = new JScrollPane(table);
        jsp.setBounds(10,60,650,300);
        int width = this.getWidth();
        int height = this.getHeight();
        table.setSize(width, height);

        table.getColumnModel().getColumn(0).setPreferredWidth(117);
        table.getColumnModel().getColumn(modifyCol).setPreferredWidth(100);
        table.getColumnModel().getColumn(2).setPreferredWidth(110);
        table.getColumnModel().getColumn(3).setPreferredWidth(110);
        table.getColumnModel().getColumn(4).setPreferredWidth(110);
        table.getColumnModel().getColumn(deleteCol).setPreferredWidth(100);
        this.add(jsp);

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = table.rowAtPoint(e.getPoint());
                int col = table.columnAtPoint(e.getPoint());
                if (col == modifyCol) {
                    permitID = table.getModel().getValueAt(row, 2).toString();
                    String name = table.getModel().getValueAt(row,0).toString();
                    popup.modPopUp(permitID, name);
                    updateTable();
                    createTable();
                }
                if (col == deleteCol) {
                    String remove = "";
                    try {
                        remove = table.getModel().getValueAt(row, 2).toString();
                    } catch (NumberFormatException n) {
                        System.out.println("Parse Error");
                    }
                    try {
                        permitDB.removePermitForPerson(remove);
                        updateTable();
                        createTable();
                    } catch (SQLException ex) {
                        System.out.println("Permit not deleted");
                    }
                }
            }
        });
    }

    public void updateTable() {
        this.removeAll();
        this.add(searchPersonLabel);
        this.add(searchPersonNameField);
        this.add(searchButton);
        this.add(resetTableButton);
    }

    public static class popup {
        public static void modPopUp(String permitID, String name) {
            JDialog dialogBox = new JDialog();
            dialogBox.add(new Permit(permitDB, permitID, name));
            dialogBox.setSize(600,300);
            dialogBox.setLocation(200,200);
            dialogBox.setVisible(true);
        }
    }

    private class searchButton implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            searchKey = searchPersonNameField.getText();
            search = true;
            searchPersonNameField.setText("");
            updateTable();
            createTable();
        }
    }

    private class resetTableButton implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            search = false;
            updateTable();
            createTable();
        }
    }

    public void updatePermitTableAuto() {
            search = false;
            updateTable();
            createTable();

    }


} // end class
