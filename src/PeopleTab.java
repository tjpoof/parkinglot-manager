/**
 * @author James Donlon, Matthew Hobden, Tau Duelz, Sean Diep, TJ Harrison
 * @description Provides functionality to add a vehicle.
 */
package src;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PeopleTab extends JPanel  {

    private final JLabel createPersonLabel;
    private final JTextField personNameField;
    private final JButton saveButton;
    private final JLabel searchPersonLabel;
    private final JTextField searchpersonNameField;
    private final JButton searchButton;
    private final JButton resetTableButton;
    private JScrollPane jsp;
    private ResultSet rs;
    private ResultSet SearchRS;
    private JTable table;
    private static PersonDB personDB;
    private static PermitDB permitDB;
    private static VehicleDB vehicleDB;
    private final PermitManagement PM;
    static JComboBox personStatusComboBox;
    private final int modifycol = 1; // modify column index
    private final int deleteCol =3; // delete column index
    private String idNumber;
    static String personId;
    boolean search = false;
    static String searchKey;

    public PeopleTab(PermitDB permitDB, PersonDB personDB, VehicleDB vehicleDB, PermitManagement PM )  {
        this.permitDB = permitDB;
        this.personDB = personDB;
        this.vehicleDB = vehicleDB;
        this.PM = PM;

        setLayout(null);

        createPersonLabel = new JLabel("Add Person Here");
        createPersonLabel.setBounds(700, 40, 300, 25);

        personNameField = new JTextField();
        personNameField.setBounds(700, 83, 180, 25);

        String personStatus[] = {"Visitor", "Student", "Employee"};
        personStatusComboBox = new JComboBox(personStatus);
        personStatusComboBox.setBounds(700, 120, 100, 25);

        searchPersonLabel = new JLabel("Search Person Here");
        searchPersonLabel.setBounds(700, 255, 300, 50);

        searchpersonNameField = new JTextField();
        searchpersonNameField.setBounds(700, 300, 180, 25);

        createTable();

        saveButton = new JButton("Add Person");
        saveButton.addActionListener(new saveButton());
        saveButton.setBounds(700, 160, 180, 25);

        searchButton = new JButton("Search for Person");
        searchButton.addActionListener(new searchButton());
        searchButton.setBounds(700, 350, 180, 25);

        resetTableButton = new JButton("Reset Table");
        resetTableButton.addActionListener(new resetTableButton());
        resetTableButton.setBounds(700, 390, 180, 25);


        this.add(createPersonLabel);
        this.add(personNameField);
        this.add(saveButton);
        this.add(searchButton);
        this.add(searchpersonNameField);
        this.add(searchPersonLabel);
        this.add(resetTableButton);
        this.add(personStatusComboBox);

        setVisible(true);


    }//end window


public void createTable() {
    Object rowData[][] = {{"Row1-Column1", "Row1-Column2", "Row1-Column3", "Row1-Column4", "Row1-Column5"}};
    Object columnNames[] = {"Name", "Modify Vehicles", "Permit Number", "Delete Person", "Category"};
    String spacer = "               ";
    // create a table model and table based on it


    DefaultTableModel mTableModel = new DefaultTableModel(rowData, columnNames) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    mTableModel.removeRow(0);
//String pencil = "\u270E";
    Object[] rows;

    if (search == true) {
        try {
            rs = personDB.getPeopleSearch(searchKey);
                while (rs.next()) {
                    String name = rs.getString("name");
                    String idNum = rs.getString("idNumber");
                    String type = "";
                    if (idNum.charAt(0) == 'E') {
                        type = "Employee";
                    } else if (idNum.charAt(0) == 'S') {
                        type = "Student";
                    } else {
                        type = "Visitor";
                    }
                    rows = new Object[]{name, spacer + "\u270E", idNum, spacer + "[X]", type};
                    mTableModel.addRow(rows);
                }
        } catch (SQLException ex) {
            System.out.print("table making Failed!");
            }
        } else {
            try {
                rs = personDB.getPeople();

                while (rs.next()) {
                    // add the values to the temporary row

                    String name = rs.getString("name");
                    String idNum = rs.getString("idNumber");
                    String type = "";
                    if (idNum.charAt(0) == 'E') {
                        type = "Employee";
                    } else if (idNum.charAt(0) == 'S') {
                        type = "Student";
                    } else {
                        type = "Visitor";
                    }
                    rows = new Object[]{name, spacer + "\u270E", idNum, spacer + "[X]", type};

                    //rows = new Object[]{rs.getString("name"), spacer + "\u270E", rs.getString("idNumber"), spacer + "[X]"};
                    // add the temp row to the table
                    mTableModel.addRow(rows);
                }
            } catch (SQLException ex) {
                System.out.print("table making Failed!");
            }
        }
        table = new JTable(mTableModel);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        jsp = new JScrollPane(table);
        jsp.setBounds(10, 60, 648, 300);
        int A = this.getWidth();
        int B = this.getHeight();
        table.setSize(A, B);

        table.getColumnModel().getColumn(0).setPreferredWidth(130);
        table.getColumnModel().getColumn(1).setPreferredWidth(130);
        table.getColumnModel().getColumn(2).setPreferredWidth(130);
        table.getColumnModel().getColumn(deleteCol).setPreferredWidth(110);
        table.getColumnModel().getColumn(4).setPreferredWidth(130);
        this.add(jsp);

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent me) {
                int row = table.rowAtPoint(me.getPoint());
                int col = table.columnAtPoint(me.getPoint());
                if (row >= 0 && col >= 0) {
                    System.out.println(row + "  " + col); // just shows where clicked in terminal good for debugging, remove later
                }
                if (col == modifycol) {

                    personId = table.getModel().getValueAt(row, 2).toString();
                    popup.modPopUp(personId);
                    updateTable();
                    createTable();
                }
                if (col == deleteCol) {

                    String remove = "";
                    String name = "";
                    int result = 1;
                    try {
                        remove = table.getModel().getValueAt(row, 2).toString();
                        name = table.getModel().getValueAt(row,0).toString();
                        result = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete user " + name + " ?");
                    } catch (NumberFormatException e) {
                        System.out.println("Parse Error");
                    }
                    try {
                        if (result == JOptionPane.YES_OPTION) {
                            vehicleDB.deleteAllVehiclesForPerson(remove);
                            permitDB.removePermitEntry(name, remove);
                            personDB.deletePersonEntry(remove);
                            updateTable();
                            createTable();
                            PM.updatePermitTableAuto();
                        } else if (result == JOptionPane.NO_OPTION){
                            JOptionPane.showMessageDialog(null, "User " + name + " not deleted");
                        }
                    } catch (SQLException e) {
                        System.out.println("Person not deleted");
                    }
                }
            }
        });
    }

    public void updateTable () {
        this.removeAll();
        this.add(createPersonLabel);
        this.add(personNameField);
        this.add(saveButton);
        this.add(searchButton);
        this.add(searchpersonNameField);
        this.add(searchPersonLabel);
        this.add(resetTableButton);
        this.add(personStatusComboBox);
    }

    public static class popup {
        public static void modPopUp(String permitNum) {

            // create a dialog Box
            JDialog d = new JDialog();

            d.add(new Vehicle(vehicleDB, permitNum));
            // setsize of dialog
            d.setSize(625, 400);
            d.setLocation(500, 300);
            // set visibility of dialog
            d.setVisible(true);

        }
    }

    private class saveButton implements ActionListener {
        public void actionPerformed(ActionEvent e) {

            String startLetter = "";
            String status = "";
            status = (String) personStatusComboBox.getSelectedItem();
            if (status == "Employee") {
                startLetter = "E";
            } else if (status == "Student") {
                startLetter = "S";
            } else {
                startLetter = "V";
            }

            try {
                search = false;
                String name = personNameField.getText();

                int idNumberint = permitDB.getIdNumber();

                idNumber = startLetter + idNumberint;

                personDB.insertPerson(idNumber, null, name);
                permitDB.insertPermit(name, idNumber, status, null);
                //System.out.println("Person Adding Successful!"); //debug test
                personNameField.setText("");
                updateTable();
                createTable(); // updateChart table
                PM.updatePermitTableAuto();
            } catch (SQLException ex) {
                System.out.print("Person Adding Failed!");

            }
        }
    }

    private class searchButton implements ActionListener {
        public void actionPerformed(ActionEvent e) {

            searchKey = searchpersonNameField.getText();
            search = true;
            searchpersonNameField.setText("");
            updateTable();
            createTable(); // updateChart table


        }
    }

    private class resetTableButton implements ActionListener {
        public void actionPerformed(ActionEvent e) {

            search = false;
            updateTable();
            createTable(); // updateChart table

        }
    }

}
//end class