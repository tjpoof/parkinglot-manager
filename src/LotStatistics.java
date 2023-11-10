/**
 * @author James Donlon, Matthew Hobden, Tau Duelz, Sean Diep, TJ Harrison
 * @description Provides functionality to see lot statistics
 */
package src;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * The class Display parking capacity extends J panel
 */
public class LotStatistics extends JPanel {
    private final LotDB DB;
    private final DashboardTab dashTab;
    private final JLabel createLotLabel;
    private final JTextField lotNameField;
    private final JButton saveButton;
    private JTextField lotSizeField;
    private final JLabel lotSizeLabel;
    static JComboBox lotStatusComboBox;
    private final JLabel comboBoxLabel;
    private final JLabel nameLabel;
    JScrollPane jsp;
    ResultSet rs;
    JTable table;
    int deleteCol = 8; // delete column index

    public LotStatistics(LotDB DB, DashboardTab dashTab) {
        this.dashTab = dashTab;
        this.DB = DB;
        this.setLayout(null);

        String lotStatus[] = {"Open", "Closed"};
        lotStatusComboBox = new JComboBox(lotStatus);
        lotStatusComboBox.setBounds(500, 330, 100, 25);

        comboBoxLabel = new JLabel("select Lot Status");
        comboBoxLabel.setBounds(500, 270, 200, 100);

        nameLabel = new JLabel("Lot Name");
        nameLabel.setBounds(30, 270, 200, 100);
        createLotLabel = new JLabel("Add Lot Here");
        createLotLabel.setFont(new Font("Arial", Font.BOLD, 18));
        createLotLabel.setBounds(30, 240, 200, 100);

        lotNameField = new JTextField();
        lotNameField.setBounds(30, 330, 180, 25);

        lotSizeLabel = new JLabel("Enter Lot Size Here");
        lotSizeLabel.setBounds(250, 270, 300, 100);

        lotSizeField = new JTextField();
        lotSizeField.setBounds(250, 330, 180, 25);

        createTable();

        saveButton = new JButton("Add Lot");
        saveButton.addActionListener(new saveButton());
        saveButton.setBounds(650, 330, 180, 25);

        this.add(createLotLabel);
        this.add(lotNameField);
        this.add(lotSizeLabel);
        this.add(lotSizeField);
        this.add(saveButton);
        this.add(lotStatusComboBox);
        this.add(comboBoxLabel);
        this.add(nameLabel);

        setVisible(true);
    }// end window


    private void createTable() {
        Object[][] rowData = {{"Row1-Column1", "Row1-Column2", "Row1-Column3", "Row1-Column4", "Row1-Column5", "Row1-Column6", "Row1-Column7", "Row1-Column8", "Row1-Column9"}};
        Object[] columnNames = {"Lot Name", "Total Capacity", "Commuter Capacity", "Employee Capacity", "Student Capacity", "Vehicles Assigned", "Spots remaining", "Status", "Delete Lot"};

        DefaultTableModel mTableModel = new DefaultTableModel(rowData, columnNames) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        mTableModel.removeRow(0);

        Object[] rows;
        try {
            rs = DB.getTotalLotEntries();

            while (rs.next()) {
                // add the values to the temporary row
                int commuterCapacity = rs.getInt("commuterCapacity");
                int employeeCapacity = rs.getInt("employeeCapacity");
                int studentCapacity = rs.getInt("studentCapacity");
                int totalCap = commuterCapacity + employeeCapacity + studentCapacity;
                int assigned = 0;
                int spotsRemain = totalCap - assigned;
                rows = new Object[]{rs.getString("lotName"), totalCap, commuterCapacity, employeeCapacity, studentCapacity, assigned, spotsRemain, rs.getString("status"), "         [X]"};

                mTableModel.addRow(rows);
            }
        } catch (SQLException ex) {
            System.out.print("Lot table making Failed!");
        }

        table = new JTable(mTableModel);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        jsp = new JScrollPane(table);
        jsp.setBounds(10, 40, 973, 200);
        int A = this.getWidth();
        int B = this.getHeight();
        table.setSize(A, B);

        table.getColumnModel().getColumn(0).setPreferredWidth(100);
        table.getColumnModel().getColumn(1).setPreferredWidth(100);
        table.getColumnModel().getColumn(2).setPreferredWidth(120);
        table.getColumnModel().getColumn(3).setPreferredWidth(125);
        table.getColumnModel().getColumn(4).setPreferredWidth(125);
        table.getColumnModel().getColumn(5).setPreferredWidth(125);
        table.getColumnModel().getColumn(6).setPreferredWidth(125);
        table.getColumnModel().getColumn(7).setPreferredWidth(80);
        table.getColumnModel().getColumn(deleteCol).setPreferredWidth(70);
        this.add(jsp);

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent me) {
                int row = table.rowAtPoint(me.getPoint());
                int col = table.columnAtPoint(me.getPoint());
                if (row >= 0 && col >= 0) {
                    System.out.println(row + "  " + col); // just shows where clicked in terminal good for debugging, remove later
                }

                if (col == deleteCol) {

                    String remove = "";
                    try {
                        remove = table.getModel().getValueAt(row, 0).toString();
                    } catch (NumberFormatException e) {
                        System.out.println("Parse Error");
                    }
                    try {
                        DB.deleteLotEntry(remove);
                        updateTable();
                        createTable();
                    } catch (SQLException e) {
                        System.out.println("Person not deleted");
                    }
                }
            }
        });
    }

    private void updateTable() {
        this.removeAll();

        this.add(createLotLabel);
        this.add(lotNameField);
        this.add(lotSizeLabel);
        this.add(lotSizeField);
        this.add(saveButton);
        this.add(lotStatusComboBox);
        this.add(comboBoxLabel);
        this.add(nameLabel);
        this.dashTab.updateChart();
    }

    private class saveButton implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            try {
                String name = lotNameField.getText();
                String capicityString = lotSizeField.getText();
                String status = (String) lotStatusComboBox.getSelectedItem();
                int capacity = Integer.parseInt(capicityString);

                // FIXME: 10% Employee, 80% Student, 10% Commuter,
                int employeeCapacity = (int) (capacity * .10);
                int studentCapacity = (int) (capacity * .80);
                int commuterCapacity = (int) (capacity * .10);

                DB.insertLot(name, commuterCapacity, employeeCapacity, studentCapacity, status, capacity);
                lotNameField.setText("");
                lotSizeField.setText("");
                updateTable();
                createTable(); // updateChart table
                ViolationManagement.updateComboBox();
            } catch (SQLException ex) {
                System.out.print("Person Adding Failed!");
            }
        }

        private int parseLotSize(String sizeIn) {
            try {
                String capicityString = lotSizeField.getText();
                int cap = Integer.parseInt(capicityString);
                return cap;
            } catch (NumberFormatException e) {

                return -1;
            }

        }

    }//end clas
}




