package src;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SearchTab extends JPanel {

    private final JLabel createPersonLabel;
    private final JLabel searchPersonLabel;
    private final JTextField searchpersonNameField;
    private final JButton searchButton;
    private JScrollPane jsp;
    private ResultSet rs;
    private JTable table;
    private static PersonDB personDB;
    private static PermitDB permitDB;
    private static VehicleDB vehicleDB;
    private final PermitManagement PM;
    private final PeopleTab peopleTab;
    static JComboBox choiceComboBox;
    private final int modifycol = 1; // modify column index
    private final int deleteCol =3; // delete column index
    private static String personId;
    private boolean search = false;
    private static String searchKey;
    private static String typeSearch;

    public SearchTab(PermitDB permitDB, PersonDB personDB, VehicleDB vehicleDB, PermitManagement PM, PeopleTab peopleTab)  {
        this.peopleTab = peopleTab;
        this.permitDB = permitDB;
        this.personDB = personDB;
        this.vehicleDB = vehicleDB;
        this.PM = PM;

        setLayout(null);

        createPersonLabel = new JLabel("Search Here");
        createPersonLabel.setBounds(700, 40, 300, 25);

        String personStatus[] = {"Name", "IdNumber", "LicensePlate"};
        choiceComboBox = new JComboBox(personStatus);
        choiceComboBox.setBounds(700, 150, 100, 25);

        searchPersonLabel = new JLabel("Select Type of search");
        searchPersonLabel.setBounds(700, 120, 300, 30);

        searchpersonNameField = new JTextField();
        searchpersonNameField.setBounds(700, 83, 180, 25);

        createTable();

        searchButton = new JButton("Search for Person");
        searchButton.addActionListener(new SearchTab.searchButton());
        searchButton.setBounds(700, 190, 180, 25);

        this.add(createPersonLabel);
        this.add(searchButton);
        this.add(searchpersonNameField);
        this.add(searchPersonLabel);
        this.add(choiceComboBox);

        setVisible(true);


    }//end


    private void createTable() {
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

        Object[] rows;

        if (typeSearch == "Name") {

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
        }
        else if (typeSearch == "IdNumber") {
            try {
                rs = personDB.searchPersonNameById(searchKey);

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


                    // add the temp row to the table
                    mTableModel.addRow(rows);
                }
            } catch (SQLException ex) {
                System.out.print("table making Failed!");
            }
        }

        else  { // license plate search
            try {

                String ownerID = vehicleDB.searchVehicleTableByPlate(searchKey);

                rs = personDB.searchPersonNameById(ownerID);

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
                        result = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete " + name + "?");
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
                            peopleTab.updateTable();
                            peopleTab.createTable();
                        } else if (result == JOptionPane.NO_OPTION){
                            JOptionPane.showMessageDialog(null,  remove + " not deleted");
                        }
                    } catch (SQLException e) {
                        System.out.println("Person not deleted");
                    }
                }
            }
        });
    }

    private void updateTable () {
        this.removeAll();
        this.add(createPersonLabel);
        this.add(searchButton);
        this.add(searchpersonNameField);
        this.add(searchPersonLabel);
        this.add(choiceComboBox);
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

    private class searchButton implements ActionListener {
        public void actionPerformed(ActionEvent e) {

            searchKey = searchpersonNameField.getText();
            typeSearch = (String) choiceComboBox.getSelectedItem();
            search = true;
            searchpersonNameField.setText("");
            updateTable();
            createTable(); // updateChart table


        }
    }

}//end class