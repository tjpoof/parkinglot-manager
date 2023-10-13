package src;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;


public class RemoveVehicle extends JPanel {
    private final JLabel removeVehicleTitleLabel, removePlateNumLabel, removeLabelSubTitleLabel;
    private final JTextField licensePlateNumberTextField;
    private final JButton removeButton, locateButton;
    JTextPane display;
    JScrollPane jsp;
    private final ParkingDB DB;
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

            try {
                String licensePlateNumber = (String) licensePlateNumberTextField.getText();
                display.setText(DB.searchVehicleTable(licensePlateNumber));
                removePlateID = DB.searchVehicleTable(licensePlateNumber);
            } catch (SQLException ex) {
                display.setText("Search Error");

            }

        }

    }// end locate button

    private class RemoveButtonListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {

        if (removePlateID == "Vehicle not found!"){
            display.setText("You must locate the vehicle first you wish to Delete\nPlease search above");
        } else {
            try {
                String licensePlateNumber = (String) licensePlateNumberTextField.getText();
                int result = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete vehicle " + licensePlateNumber + "?");
                if (result == JOptionPane.YES_NO_OPTION) {
                    DB.deleteVehicleEntry(licensePlateNumber);
                    System.out.println("Vehicle Deletion Successful!");
                    display.setText(DB.getAllPersonsEntries());
                    licensePlateNumberTextField.setText("");
                    JOptionPane.showMessageDialog(null, "Vehicle " + licensePlateNumber +
                            " has been deleted!");
                    display.setText("");
                } else {
                    JOptionPane.showMessageDialog(null, "Vehicle " + licensePlateNumber +
                            " deletion has been aborted!");
                }

            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, "Vehicle NOT deleted from database: (Error)");
            }
        }

        }

    }// end remove button


}//end class
