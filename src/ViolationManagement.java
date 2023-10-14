/*
package src;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

public class ViolationManagement extends JPanel {
    private final JLabel addViolationLabel, deleteViolationLabel, editViolationLabel;

    private final JTextField addViolationField, deleteViolationField, editViolationField;

    private final JLabel idNumberLabel, lotNameLabel;

    private final JTextField idNumberField, lotNameField;

    private final JLabel searchVehicleLabel;

    private final JTextField searchVehicleField;

   // private final JButton addPermitButton, deletePermitButton, renewPermitButton;
    private final JButton addViolationButton;
    private final JButton deleteViolationButton;
    private JButton renewViolationButton;
    private final JButton searchVehicleButton;

  //  private final JButton searchVehicleButton;

    private final JTextPane display;

    private final JScrollPane jsp;

    private final ParkingDB DB;

    private final JTextPane announcerDisplay;

    private final JScrollPane announcerJSP;

    public ViolationManagement(ParkingDB DB) throws SQLException {
        this.DB = DB;
        this.setLayout(null);

        addViolationLabel = new JLabel("Add Plate Number Here");
        addViolationLabel.setBounds(10, 20, 300, 100);

        addViolationField = new JTextField();
        addViolationField.setBounds(10, 83, 180, 25);

        idNumberLabel = new JLabel("Add ID Number Here");
        idNumberLabel.setBounds(200, 20, 300, 100);

        idNumberField = new JTextField();
        idNumberField.setBounds(200, 83, 180, 25);

        lotNameLabel = new JLabel("Add Lot Name Here");
        lotNameLabel.setBounds(10, 75, 300, 100);

        lotNameField = new JTextField();
        lotNameField.setBounds(10, 135, 180, 25);


        editViolationLabel = new JLabel("Renew Plate Number Here");
        editViolationLabel.setBounds(200, 180, 300, 100);

        deleteViolationField = new JTextField();
        deleteViolationField.setBounds(200, 243, 180, 25);


        deleteViolationLabel = new JLabel("Remove Plate Number Here");
        deleteViolationLabel.setBounds(10, 180, 300, 100);

        editViolationField = new JTextField();
        editViolationField.setBounds(10, 243, 180, 25);


        searchVehicleLabel = new JLabel("Search by Plate Here");
        searchVehicleLabel.setBounds(10, 280, 300, 100);

        searchVehicleField = new JTextField();
        searchVehicleField.setBounds(10, 343, 180, 25);


        addViolationButton = new JButton("Add Violation");
        addViolationButton.addActionListener(new addViolationButton());
        addViolationButton.setBounds(10, 167, 180, 25);

        deleteViolationButton = new JButton("Remove Violation");
        deleteViolationButton.addActionListener(new removePermitButton());
        deleteViolationButton.setBounds(10, 275, 180, 25);

        renewViolationButton = new JButton("Renew Violation");
        renewViolationButton.addActionListener(new renewViolationButton());
        renewViolationButton.setBounds(200, 275, 180, 25);

        searchVehicleButton = new JButton("Search for Vehicle");
        searchVehicleButton.addActionListener(new searchVehicleButton());
        searchVehicleButton.setBounds(10, 375, 180, 25);





        display = new JTextPane();
        jsp = new JScrollPane(display);
        jsp.setBounds(450, 60, 229, 250);
        display.setEditable(false);

        announcerDisplay = new JTextPane();
        announcerJSP = new JScrollPane(announcerDisplay);
        announcerJSP.setBounds(450, 28, 229, 30);
        announcerDisplay.setEditable(false);


        this.add(addViolationLabel);
        this.add(editViolationLabel);
        this.add(deleteViolationField);
        this.add(addViolationField);
        this.add(idNumberLabel);
        this.add(idNumberField);
        this.add(lotNameLabel);
        this.add(lotNameField);
        this.add(addViolationButton);
        this.add(deleteViolationButton);
        this.add(renewViolationButton);
        this.add(searchVehicleButton);
        this.add(deleteViolationLabel);
        this.add(editViolationField);
        this.add(searchVehicleLabel);
        this.add(searchVehicleField);
        this.add(jsp);
        this.add(announcerJSP);
        this.add(addViolationButton);
        setVisible(true);
    }
    private class addViolationButton implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            try {
                String plate = addViolationField.getText();
                String idNumber = idNumberField.getText();
                String lotName = lotNameField.getText();
                // add violation to vehicle based on plate/id/lot name
                System.out.println("Violation Adding Successful!");
                addViolationField.setText("");
                deleteViolationField.setText("");
                display.setText(DB.searchVehicleTable(plate));
                announcerDisplay.setText("Violation Adding Successful!");
            } catch (SQLException ex) {
                System.out.print("Violation Adding Failed!");
                announcerDisplay.setText("Violation Adding Failed!");
            }
        }
    }

    private class renewViolationButton implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            try {
                String plate = deleteViolationField.getText();
                // renew permit for vehicle based on plate
                System.out.println("Violation Renewal Successful!");
                deleteViolationField.setText("");
                display.setText(DB.searchVehicleTable(plate));
                announcerDisplay.setText("Violation Renewal Successful!");
            } catch (SQLException ex) {
                System.out.print("Violation Adding Failed!");
                announcerDisplay.setText("Violation Renewal Failed!");
            }
        }
    }

    private class removePermitButton implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            try {
                String plate = editViolationField.getText();
                int result = JOptionPane.showConfirmDialog(null, "Are you sure you want to remove the violation for this plate " + plate + "?");
                if (result == JOptionPane.YES_NO_OPTION) {
                    // remove permit from vehicle
                    System.out.println("Violation Deletion Successful!");
                    display.setText(DB.searchVehicleTable(plate));
                    editViolationField.setText("");
                }
            } catch (SQLException ex) {
                System.out.print("Violation Deletion Failed!");
            }
        }
    }

    private class searchVehicleButton implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            try {
                String plate = searchVehicleField.getText();
                String vehicleInfo = DB.searchVehicleTable(plate);
                System.out.println(vehicleInfo);
                display.setText(vehicleInfo);
                searchVehicleField.setText("");
            } catch (SQLException ex) {
                System.out.print("Vehicle Search Failed!");
            }
        }
    }


}

*/







package src;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

public class ViolationManagement extends JPanel {
    private final JLabel plateNumberLabel, violationLabel;
    private final JTextField plateNumberField;
    private JTextField violationField;
    private final JComboBox<String> violationComboBox;
    private final JButton addViolationButton, deleteViolationButton, renewViolationButton, searchVehicleButton;
    private final JTextPane display;
    private final JScrollPane jsp;
    private final ParkingDB DB;
    private final JTextPane announcerDisplay;
    private final JScrollPane announcerJSP;
    //private final JTextField searchVehicleField;

    public ViolationManagement(ParkingDB DB) throws SQLException {
        this.DB = DB;
        this.setLayout(null);

        plateNumberLabel = new JLabel("Enter Plate Number");
        plateNumberLabel.setBounds(10, 20, 300, 100);

        plateNumberField = new JTextField();
        plateNumberField.setBounds(10, 83, 180, 25);

        violationLabel = new JLabel("Select Violation Type");
        violationLabel.setBounds(200, 20, 300, 100);

        String[] violationTypes = {"Handicap", "Illegal Parking", "Expired Parking"};
        violationComboBox = new JComboBox<>(violationTypes);
        violationComboBox.setBounds(200, 83, 180, 25);

        addViolationButton = new JButton("Add Violation");
        addViolationButton.addActionListener(new AddViolationButton());
        addViolationButton.setBounds(10, 110, 180, 25);

        deleteViolationButton = new JButton("Remove Violation");
        deleteViolationButton.addActionListener(new RemoveViolationButton());
        deleteViolationButton.setBounds(10, 138, 180, 25);

        renewViolationButton = new JButton("Renew Violation");
        renewViolationButton.addActionListener(new RenewViolationButton());
        renewViolationButton.setBounds(10, 166, 180, 25);

        searchVehicleButton = new JButton("Search for Vehicle");
        searchVehicleButton.addActionListener(new SearchVehicleButton());
        searchVehicleButton.setBounds(10, 375, 180, 25);

        //searchVehicleField = new JTextField();
        //searchVehicleField.setBounds(10, 343, 180, 25);

        display = new JTextPane();
        jsp = new JScrollPane(display);
        jsp.setBounds(450, 60, 229, 250);
        display.setEditable(false);

        announcerDisplay = new JTextPane();
        announcerJSP = new JScrollPane(announcerDisplay);
        announcerJSP.setBounds(450, 28, 229, 30);
        announcerDisplay.setEditable(false);

        this.add(plateNumberLabel);
        this.add(violationLabel);
        this.add(plateNumberField);
        this.add(violationComboBox);
        this.add(addViolationButton);
        this.add(deleteViolationButton);
        this.add(renewViolationButton);
        this.add(searchVehicleButton);
        this.add(jsp);
        this.add(announcerJSP);
        //this.add(searchVehicleField);

        setVisible(true);
    }

    private class AddViolationButton implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            try {
                String plate = plateNumberField.getText();
                String violationType = (String) violationComboBox.getSelectedItem();
                // You can add code to handle different violation types here
                System.out.println("Violation Adding Successful!");
                plateNumberField.setText("");
                display.setText(DB.searchVehicleTable(plate));
                announcerDisplay.setText("Violation Adding Successful!");
            } catch (SQLException ex) {
                System.out.print("Violation Adding Failed!");
                announcerDisplay.setText("Violation Adding Failed!");
            }
        }
    }
    private class RemoveViolationButton implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            try {
                String plate = plateNumberField.getText();
                int result = JOptionPane.showConfirmDialog(null, "Are you sure you want to remove the violation for this plate " + plate + "?");
                if (result == JOptionPane.YES_OPTION) {
                    // Remove violation from the vehicle
                    System.out.println("Violation Removal Penis!");
                    plateNumberField.setText("");
                    display.setText(DB.searchVehicleTable(plate));
                    announcerDisplay.setText("Violation Removal Successful!");
                    display.setText("");
                    plateNumberField.setText("");
                }
            } catch (SQLException ex) {
                System.out.print("Violation Removal Failed!");
                announcerDisplay.setText("Violation Removal Failed!");
            }
        }
    }
    private class RenewViolationButton implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            try {
                String plate = plateNumberField.getText();
                // Renew violation for the vehicle based on plate
                System.out.println("Violation Renewal Successful!");
                plateNumberField.setText("");
                display.setText(DB.searchVehicleTable(plate));
                announcerDisplay.setText("Violation Renewal Successful!");
            } catch (SQLException ex) {
                System.out.print("Violation Renewal Failed!");
                announcerDisplay.setText("Violation Renewal Failed!");
            }
        }
    }




    private class SearchVehicleButton implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            try {
                String plate = plateNumberField.getText();
                String vehicleInfo = DB.searchVehicleTable(plate);

                System.out.println(vehicleInfo);
                display.setText(vehicleInfo);

                plateNumberField.setText("");
              //  searchVehicleField.setText("");

                plateNumberField.setText("");
            } catch (SQLException ex) {
                System.out.print("Vehicle Search Failed!");
            }
        }
    }
}




/*

 */
 /*private class SearchVehicleButton implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            try {
                String plate = plateNumberField.getText();
                String vehicleInfo = DB.searchVehicleTable(plate);
                System.out.println(vehicleInfo);
                display.setText(vehicleInfo);
                plateNumberField.setText("");
            } catch (SQLException ex) {
                System.out.print("Vehicle Search Failed!");
            }
        }
    }*/