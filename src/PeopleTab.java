/**
 * @author James Donlon, Matthew Hobden, Tau Duelz, Sean Diep, TJ Harrison
 * @description Provides functionality to add a vehicle.
 */
package src;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import java.awt.event.MouseAdapter;

public class PeopleTab extends JPanel  {

    private final JLabel createLPersonLabel;
    private final JTextField personNameField;
    private final JButton saveButton;

   JScrollPane jsp;
   ResultSet rs;
    JTable table;
    private static PersonDB personDB;
    private static PermitDB permitDB;
    private static VehicleDB vehicleDB;
    int modifycol = 3; // modify column index
    int deleteCol =1; // delete column index
    String idNumber;
    static String personId;


    public PeopleTab(PermitDB permitDB, PersonDB personDB, VehicleDB vehicleDB)  {
        this.permitDB = permitDB;
        this.personDB = personDB;
        this.vehicleDB = vehicleDB;

        setLayout(null);

        createLPersonLabel = new JLabel("Add Person Here");
        createLPersonLabel.setBounds(700, 20, 300, 100);

        personNameField = new JTextField();
        personNameField.setBounds(700, 83, 180, 25);

        createTable();

        saveButton = new JButton("Add Person");
        saveButton.addActionListener(new saveButton());
        saveButton.setBounds(700, 167, 180, 25);


        this.add(createLPersonLabel);
        this.add(personNameField);
        this.add(saveButton);

        setVisible(true);


    }//end window


private void createTable(){
    Object rowData[][] = {{"Row1-Column1", "Row1-Column2", "Row1-Column3","Row1-Column4"}};
    // array to hold column names
    Object columnNames[] = {"Name", "Delete Person", "Permit Number","Modify Vehicles"};

    // create a table model and table based on it
    DefaultTableModel mTableModel = new DefaultTableModel(rowData, columnNames);

    mTableModel.removeRow(0);

    Object[] rows;
    try {
        rs = personDB.getPeople();

        while (rs.next()) {
            // add the values to the temporary row
            //String toss = rs.getString("licensePlate"); //throw away not used in this table
            rows = new Object[]{rs.getString("name"), "Delete" , rs.getString("idNumber" ), "Vehicles"};
            // add the temp row to the table
            mTableModel.addRow(rows);
        }
    }
    catch (SQLException ex) {System.out.print("table making Failed!");}
    table = new JTable(mTableModel);
    table.setAutoResizeMode( JTable.AUTO_RESIZE_OFF );

    jsp = new JScrollPane(table);
    jsp.setBounds(10, 60, 650, 300);
    int A = this.getWidth();
    int B = this.getHeight();
    table.setSize(A, B);

    table.getColumnModel().getColumn(0).setPreferredWidth(130);
    table.getColumnModel().getColumn(1).setPreferredWidth(130);
    table.getColumnModel().getColumn(2).setPreferredWidth(130);
    table.getColumnModel().getColumn(modifycol).setPreferredWidth(130);
    this.add(jsp);

    table.addMouseListener(new MouseAdapter() {
        public void mouseClicked(MouseEvent me) {
            int row = table.rowAtPoint(me.getPoint());
            int col = table.columnAtPoint(me.getPoint());
            if (row >= 0 && col >= 0) {
                System.out.println(row + "  " + col); // just shows where clicked in terminal good for debugging, remove later
            }
            if (col == modifycol) {

                personId = table.getModel().getValueAt(row, 2).toString() ;
                popup.modPopUp(personId);
                updateTable();
                createTable();
            }
            if (col == deleteCol) {

                String remove="";
                try {
                    remove = table.getModel().getValueAt(row, 2).toString();

                }catch ( NumberFormatException e){
                    System.out.println("Parse Error");}
                try {
                    vehicleDB.deleteAllVehiclesForPerson(remove);
                    personDB.deletePersonEntry(remove);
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
    this.add(createLPersonLabel);
    this.add(personNameField);
    this.add(saveButton);

}

    public static class popup{
        public static void modPopUp(String permitNum){

            // create a dialog Box
            JDialog d = new JDialog();

            d.add(new Vehicle(vehicleDB, permitNum));
            // setsize of dialog
            d.setSize(800, 600);
            d.setLocation(200, 200);
            // set visibility of dialog
            d.setVisible(true);

    }
}

    private class saveButton implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            try {
                String name = personNameField.getText();
                System.out.println("got ");
                int idNumberint = permitDB.getIdNumber();
                idNumber = Integer.toString(idNumberint);
                personDB.insertPerson(idNumber, null, name);
                //System.out.println("Person Adding Successful!"); //debug test
                personNameField.setText("");
                updateTable();
                createTable(); // update table
            } catch (SQLException ex) {
                System.out.print("Person Adding Failed!");

            }
        }
    }


}
//end class

