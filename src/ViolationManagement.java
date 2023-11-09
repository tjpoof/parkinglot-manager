package src;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

public class ViolationManagement extends JPanel {
    private final JLabel plateNumberLabel, violationLabel;
    private final JTextField plateNumberField;
    private final JComboBox<String> violationComboBox;
    private JComboBox lotsComboBox;
    private final JButton addViolationButton, deleteViolationButton, renewViolationButton, searchVehicleButton;
    private final JTextPane display;
    private final JScrollPane jsp;
    private final VehicleDB vehicleDB;
    private final ViolationDB violationDB;
    private final JTextPane announcerDisplay;
    private final JScrollPane announcerJSP;

    public ViolationManagement(VehicleDB vehicleDB, ViolationDB violationDB, LotDB lotDB) {
        this.vehicleDB = vehicleDB;
        this.violationDB = violationDB;
        this.setLayout(null);

        plateNumberLabel = new JLabel("Enter Plate Number");
        plateNumberLabel.setBounds(10, 20, 300, 100);

        plateNumberField = new JTextField();
        plateNumberField.setBounds(10, 83, 180, 25);

        violationLabel = new JLabel("Select Violation Type");
        violationLabel.setBounds(200, 20, 300, 100);

        String[] violationTypes = {" ", "Handicap", "Illegal Parking", "Expired Parking"};
        violationComboBox = new JComboBox<>(violationTypes);
        violationComboBox.setBounds(200, 83, 180, 25);

        String[] lotsBox = {" ", "Handicap", "Illegal Parking", "Expired Parking"};
        lotsComboBox = new JComboBox<>(lotsBox);
        lotsComboBox.setBounds(200, 83, 180, 25);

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

        setVisible(true);
    }

    private class AddViolationButton implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            try {
                String plate = plateNumberField.getText();
                String violationType = (String) violationComboBox.getSelectedItem();
                String description = "Add your description here"; // You can customize this
                String date = "2023-11-08"; // You can customize the date

                violationDB.addViolation(plate, description, date);
                System.out.println("Violation Adding Successful!");
                plateNumberField.setText("");
                display.setText(vehicleDB.searchVehicleTable(plate));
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
                    // Remove violation from the ViolationDB
                    // You need to implement the logic to find and delete the violation based on plate
                    System.out.println("Violation Removal Failed!");
                    plateNumberField.setText("");
                    display.setText(vehicleDB.searchVehicleTable(plate));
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
                display.setText(vehicleDB.searchVehicleTable(plate));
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
                String vehicleInfo = vehicleDB.searchVehicleTable(plate);

                System.out.println(vehicleInfo);
                display.setText(vehicleInfo);

                plateNumberField.setText("");
            } catch (SQLException ex) {
                System.out.print("Vehicle Search Failed!");
            }
        }
    }
}

/*package src;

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
    private final VehicleDB DB;
    private final JTextPane announcerDisplay;
    private final JScrollPane announcerJSP;
    //private final JTextField searchVehicleField;

    public ViolationManagement(VehicleDB DB, ViolationDB violationDB) throws SQLException {
        this.DB = DB;
        this.setLayout(null);

        plateNumberLabel = new JLabel("Enter Plate Number");
        plateNumberLabel.setBounds(10, 20, 300, 100);

        plateNumberField = new JTextField();
        plateNumberField.setBounds(10, 83, 180, 25);

        violationLabel = new JLabel("Select Violation Type");
        violationLabel.setBounds(200, 20, 300, 100);

        String[] violationTypes = {" ", "Handicap", "Illegal Parking", "Expired Parking"};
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
                    System.out.println("Violation Removal Failed!");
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


                plateNumberField.setText("");
            } catch (SQLException ex) {
                System.out.print("Vehicle Search Failed!");
            }
        }
    }
}// pop up menu with combo box
*/