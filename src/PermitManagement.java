/**
 * @author James Donlon, Matthew Hobden, Tau Duelz, Sean Diep, TJ Harrison
 * @description Provides functionality to add permits and manage them.
 */
package src;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.Calendar;

public class PermitManagement extends JPanel {
    private final JLabel addLicenseLabel;
    private final JLabel deleteLicenseLabel;
    private final JLabel renewLicenseLabel;
    private final JTextField addLicenseField;
    private final JTextField renewLicenseField;
    private final JTextField deleteLicenseField;

    private final JLabel idNumberLabel;
    private final JLabel lotNameLabel;

    private final JTextField idNumberField;
    private final JTextField lotNameField;

    private final JLabel searchVehicleLabel;

    private final JTextField searchVehicleField;

    private final JButton addPermitButton;
    private final JButton deletePermitButton;
    private final JButton renewPermitButton;

    private final JButton searchVehicleButton;
    private final JTextPane display;
    private final JScrollPane jsp;
    private final PermitDB permitDB;
    private final VehicleDB vehicleDB;
    private final PersonDB personDB;

    private final JTextPane announcerDisplay;
    private final JScrollPane announcerJSP;
    private int permitID = 4000;

    public PermitManagement(PermitDB permitDB, PersonDB personDB, VehicleDB vehicleDB) throws SQLException {
        this.permitDB = permitDB;
        this.vehicleDB = vehicleDB;
        this.personDB = personDB;
        this.setLayout(null);

        addLicenseLabel = new JLabel("Add License Plate Number");
        addLicenseLabel.setBounds(10, 20, 300, 100);

        addLicenseField = new JTextField();
        addLicenseField.setBounds(10, 83, 180, 25);

        idNumberLabel = new JLabel("Add User ID Number");
        idNumberLabel.setBounds(200, 20, 300, 100);

        idNumberField = new JTextField();
        idNumberField.setBounds(200, 83, 180, 25);

        lotNameLabel = new JLabel("Add Lot Permitted");
        lotNameLabel.setBounds(10, 75, 300, 100);

        lotNameField = new JTextField();
        lotNameField.setBounds(10, 135, 180, 25);

        renewLicenseLabel = new JLabel("Renew Permit by Plate Number");
        renewLicenseLabel.setBounds(200, 180, 300, 100);

        renewLicenseField = new JTextField();
        renewLicenseField.setBounds(200, 243, 180, 25);

        deleteLicenseLabel = new JLabel("Remove Permit by Plate Number");
        deleteLicenseLabel.setBounds(10, 180, 300, 100);

        deleteLicenseField = new JTextField();
        deleteLicenseField.setBounds(10, 243, 180, 25);

        searchVehicleLabel = new JLabel("Search Permit by Plate");
        searchVehicleLabel.setBounds(10, 280, 300, 100);

        searchVehicleField = new JTextField();
        searchVehicleField.setBounds(10, 343, 180, 25);

        addPermitButton = new JButton("Add Permit");
        addPermitButton.addActionListener(new addPermitButton());
        addPermitButton.setBounds(10, 167, 180, 25);

        deletePermitButton = new JButton("Remove Permit");
        deletePermitButton.addActionListener(new removePermitButton());
        deletePermitButton.setBounds(10, 275, 180, 25);

        renewPermitButton = new JButton("Renew Permit");
        renewPermitButton.addActionListener(new renewPermitButton());
        renewPermitButton.setBounds(200, 275, 180, 25);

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

        this.add(addLicenseLabel);
        this.add(renewLicenseLabel);
        this.add(renewLicenseField);
        this.add(addLicenseField);
        this.add(idNumberLabel);
        this.add(idNumberField);
        this.add(lotNameLabel);
        this.add(lotNameField);
        this.add(addPermitButton);
        this.add(deletePermitButton);
        this.add(renewPermitButton);
        this.add(searchVehicleButton);
        this.add(deleteLicenseLabel);
        this.add(deleteLicenseField);
        this.add(searchVehicleLabel);
        this.add(searchVehicleField);
        this.add(jsp);
        this.add(announcerJSP);

        setVisible(true);
    }
    private class addPermitButton implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            String plate = addLicenseField.getText();
            String idNumber = idNumberField.getText();
            String lotName = lotNameField.getText();

            int permitDuration = 30; // In days

            Calendar cal = Calendar.getInstance();
            int day = cal.get(Calendar.DAY_OF_MONTH);
            int month = cal.get(Calendar.MONTH) + 1; // 0-indexed
            int year = cal.get(Calendar.YEAR);
            String date = day + "/" + month + "/" + year;

            try {
                System.out.println(lotName + ' ' + plate + ' ' + idNumber + ' ' + permitID + ' ' + permitDuration + ' ' + date);
                permitDB.insertPermitTable(lotName, plate, idNumber, permitID, permitDuration, date);
                System.out.println("Permit Adding Successful!");
                addLicenseField.setText("");
                renewLicenseField.setText("");
                display.setText(permitDB.searchPermitTable(plate));
                announcerDisplay.setText("Permit Adding Successful!");
                permitID++;
            } catch (SQLException ex) {
                System.out.print("Permit Adding Failed!");
                announcerDisplay.setText("Permit Adding Failed!");
            }
        }
    }

    private class renewPermitButton implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            try {
                String plate = renewLicenseField.getText();
                permitDB.renewPermit(plate);
                System.out.println("Permit Renewal Successful!");
                renewLicenseField.setText("");
                display.setText(permitDB.searchPermitTable(plate));
                announcerDisplay.setText("Permit Renewal Successful!");


            } catch (SQLException ex) {
                System.out.print("Permit Renewing Failed!");
                announcerDisplay.setText("Permit Renewal Failed!");
            }
        }
    }

    private class removePermitButton implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            try {
                String plate = deleteLicenseField.getText();
                int result = JOptionPane.showConfirmDialog(null, "Are you sure you want to remove permit for plate " + plate + "?");
                if (result == JOptionPane.YES_NO_OPTION) {
                    permitDB.removePermitFromTable(plate);
                    System.out.println("Permit Deletion Successful!");
                    display.setText("Permit Deleted!");
                    deleteLicenseField.setText("");
                }
            } catch (SQLException ex) {
                System.out.println("Permit Deletion Failed!");
            }
        }
    }

    private class searchVehicleButton implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            try {
                String plate = searchVehicleField.getText();
                String vehicleInfo = permitDB.searchPermitTable(plate);
                System.out.println(vehicleInfo);
                display.setText(vehicleInfo);
                searchVehicleField.setText("");
            } catch (SQLException ex) {
                System.out.print("Vehicle Search Failed!");
            }
        }
    }
}
