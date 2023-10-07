package src;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import static java.lang.Integer.parseInt;

public class RemoveVehicle extends JPanel {
    private final JLabel removeVehicleTitleLabel, removePlateNumLabel, removeLabelSubTitleLabel;
    private final JTextField licensePlateNumberTextField;

    private final JButton removeButton, locateButton;
    JTextPane display;
    JScrollPane jsp;
    private final ParkingDB DB;

    String  make, model;
    String removePlateID ;


    public RemoveVehicle(ParkingDB DB){
        this.DB = DB;
        setLayout(null);

        removeVehicleTitleLabel = new JLabel("Locate and remove a Vehicle here");
        removeVehicleTitleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        removeVehicleTitleLabel.setBounds(10, 11, 304, 34);

        removePlateNumLabel = new JLabel("Enter license plate number"); // keep as string because plate numbers are
        removePlateNumLabel.setBounds(20, 56, 168, 14);

        licensePlateNumberTextField = new JTextField();
        licensePlateNumberTextField.setBounds(20, 81, 136, 25);
        licensePlateNumberTextField.setColumns(10);

        locateButton = new JButton("Search");
        locateButton.addActionListener(new RemoveVehicle.LocateButtonListener()); // button adds car to data base
        locateButton.setBounds(40, 120, 89, 23);

        removeLabelSubTitleLabel = new JLabel("Press the remove button to delete the located vehicle from the database.");
        removeLabelSubTitleLabel.setBounds(10, 255, 460, 14);

        removeButton = new JButton("Remove");
        removeButton.addActionListener(new RemoveVehicle.RemoveButtonListener()); // button adds car to data base
        removeButton.setBounds(40, 300, 89, 23);


        display = new JTextPane();
        jsp = new JScrollPane(display);
        jsp.setBounds(10, 160, 229, 80);
        display.setEditable(false);


        this.add(removeVehicleTitleLabel);
        this.add(removePlateNumLabel);
        this.add(licensePlateNumberTextField);
        this.add(locateButton);
        this.add(removeButton);
        this.add(jsp);
        this.add(removeLabelSubTitleLabel);

        setVisible(true);
    }//end window

    private class LocateButtonListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {

            removePlateID = "notFound";
            String licensePlateNumber = (String) licensePlateNumberTextField.getText();
            String makeSearch;
            String modelSearch;
            String AssignedLot;
            String licensePlateNumberSearch;

            try {

                String search = "" + "SELECT * FROM VehicleInfo WHERE liscencePlate = '" +licensePlateNumber + "'";
                Statement stmt = DB.conn.createStatement();
                ResultSet rs = stmt.executeQuery(search);
                //while(rs.next()) {

                    AssignedLot = rs.getString("lotPermitted");
                    licensePlateNumberSearch =rs.getString("liscencePlate");
                    makeSearch = rs.getString("make");
                    modelSearch = rs.getString("model");
                if (licensePlateNumberSearch == null){
                    display.setText("Vehicle NOT found in Database\nPlease enter a different license plate");
                }
                else {
                    String removePlateID = licensePlateNumberSearch;
                    display.setText("Vehicle Found\nLicense Plate: " + licensePlateNumberSearch + "\nMake: " + makeSearch + "\n Model: " + modelSearch + "\nLot Assigned to: " + AssignedLot);
                }
                stmt.close();
                //}


            } catch (SQLException ex) {
                display.setText("Search Error");

            }


        }

    }// end locate button

    private class RemoveButtonListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {

            String lotSelection = "unassigned";
            String licensePlateNumber = (String) licensePlateNumberTextField.getText();
        if (removePlateID == "notFound"){
            display.setText("You must locate the vehicle first you wish to Delete\nPlease search above");
        }
        else {
            try {
                String deleteVehicle = "" + "DELETE FROM VehicleInfo WHERE liscencePlate = '" + removePlateID + "'";
                Statement stmt = DB.conn.createStatement();
                stmt.execute(deleteVehicle);
                stmt.close();
                display.setText("Vehicle Removed from Database");

            } catch (SQLException ex) {
                display.setText("Vehicle NOT Deleted from Database (Error)");
            }
        }

        }

    }// end remove button


}//end class
