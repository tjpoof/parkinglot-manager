/**
 * @author James Donlon, Matthew Hobden, Tau Duelz, Sean Diep, TJ Harrison
 * @description Provides functionality to Add and remove a vehicles.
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

public class Vehicle extends JPanel {

    private final JLabel removeVehicleTitleLabel;
    private static VehicleDB DB;
    private static JScrollPane jsp;
    private final JButton addButton;
    private final JLabel  addPlateNumLabel;
    private final JTextField licensePlateNumberTextField;
    private final JTextField makeTextField;
    private final JTextField modelTextField;
    private final JLabel makeLabel;
    private final JLabel modelLabel;
    private ResultSet rs;
    private JTable table;
    int deleteCol =3;
    private String idNumber;


    public Vehicle(VehicleDB vehicleDB, String idNumberIn){
        this.DB = vehicleDB;
        setLayout(null);

        idNumber = idNumberIn;

        removeVehicleTitleLabel = new JLabel("Modify Vehicles here");
        removeVehicleTitleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        removeVehicleTitleLabel.setBounds(200, 11, 304, 34);

        addPlateNumLabel = new JLabel("Enter license plate number"); // keep as string because plate numbers are
        addPlateNumLabel.setBounds(10, 200, 168, 14);

        licensePlateNumberTextField = new JTextField();
        licensePlateNumberTextField.setBounds(10, 230, 136, 25);
        licensePlateNumberTextField.setColumns(10);

        makeTextField = new JTextField();
        makeTextField.setBounds(200, 230, 136, 25);
        makeTextField.setColumns(10);

        makeLabel = new JLabel("Make");
        makeLabel.setBounds(220, 200, 136, 14);

        modelLabel = new JLabel("Model");
        modelLabel.setBounds(420, 200, 98, 14);

        modelTextField = new JTextField();
        modelTextField.setBounds(400, 230, 136, 25);
        modelTextField.setColumns(10);

        createTable();

        addButton = new JButton("Add Vehicle");
        addButton.addActionListener(new addButton());
        addButton.setBounds(200, 290, 180, 25);


        this.add(removeVehicleTitleLabel);
        this.add(addPlateNumLabel);
        this.add(licensePlateNumberTextField);
        this.add(addButton);
        this.add(makeLabel);
        this.add(makeTextField);
        this.add(modelLabel);
        this.add(modelTextField);

    }//end window

    private void createTable(){
        Object rowData[][] = {{"Row1-Column1", "Row1-Column2", "Row1-Column3","Row1-Column4"}};
        // array to hold column names
        Object columnNames[] = {"Make", "Model", "license Plate","Delete"};

        // create a table model and table based on it
        DefaultTableModel mTableModel = new DefaultTableModel(rowData, columnNames);

        mTableModel.removeRow(0);

        Object[] rows;
        try {
            rs = DB.searchVehicleTableById(idNumber);

            while (rs.next()) {
                // add the values to the temporary row
                String toss = rs.getString("idNumber"); // not used in this table
                String toss2 = rs.getString("lotPermitted"); // not used in this table
                rows = new Object[]{rs.getString("make"), rs.getString("model"), rs.getString("licensePlate" ), "               [X]"};
                // add the temp row to the table
                mTableModel.addRow(rows);
            }
        }
        catch (SQLException ex) {System.out.print("Person Adding Failed!");}

        table = new JTable(mTableModel);
        table.setAutoResizeMode( JTable.AUTO_RESIZE_OFF );
        jsp = new JScrollPane(table);
        jsp.setBounds(10, 60, 550, 120);
        int A = this.getWidth();
        int B = this.getHeight();
        table.setSize(A, B);

        table.getColumnModel().getColumn(0).setPreferredWidth(130);
        table.getColumnModel().getColumn(1).setPreferredWidth(130);
        table.getColumnModel().getColumn(2).setPreferredWidth(130);
        table.getColumnModel().getColumn(3).setPreferredWidth(130);
        this.add(jsp);
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent me) {
                int row = table.rowAtPoint(me.getPoint());
                int col = table.columnAtPoint(me.getPoint());
                if (row >= 0 && col >= 0) {
                    System.out.println(row + "  " + col);
                }

                if (col == deleteCol) {

                    int result = 1;
                  String remove =  table.getModel().getValueAt(row, 2).toString();
                  String make = table.getModel().getValueAt(row, 0).toString();
                  String model = table.getModel().getValueAt(row, 1).toString();
                  if (remove == null){remove ="";
                      System.out.println("null");}
                      System.out.println(remove );
                    try {
                        result = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete " + make + " " + model + " with plate number " + remove + "?");
                        if (result == JOptionPane.YES_OPTION) {
                            DB.deleteVehicleEntry(remove);
                            updateTable();
                            createTable();
                        } else if (result == JOptionPane.NO_OPTION) {
                            JOptionPane.showMessageDialog(null, "Vehicle with plate number " + remove + " not deleted");
                        }
                    } catch (SQLException e) {
                        System.out.println("Vehicle not deleted");
                    }
                }
            }
        });
    }

    private void updateTable() {
        this.removeAll();
        this.add(removeVehicleTitleLabel);
        this.add(addPlateNumLabel);
        this.add(licensePlateNumberTextField);
        this.add(addButton);
        this.add(makeLabel);
        this.add(makeTextField);
        this.add(modelLabel);
        this.add(modelTextField);

    }


    private class addButton implements ActionListener {

        public void actionPerformed(ActionEvent e) {

            String licensePlateNumber = (String) licensePlateNumberTextField.getText();
            String model = (String) modelTextField.getText();
            String make = (String) makeTextField.getText();

            try {
                DB.insertVehicle(licensePlateNumber,make, model, idNumber);

                licensePlateNumberTextField.setText("");
                modelTextField.setText("");
                makeTextField.setText("");
                updateTable();
                createTable();
            } catch (SQLException ex) {
                System.out.println("Vehicle NOT Added to Database (Error)");
            }
        }

    }// end add car button

}//end class