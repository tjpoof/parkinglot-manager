/**
 * @author James Donlon, Matthew Hobden, Tau Duelz, Sean Diep, TJ Harrison
 * @description Provides functionality to add people and their information.
 */
package src;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

//this file is not currently used

public class PersonsTab extends JPanel{
    /*
    private final JLabel addIDLabel;
    private final JLabel createLPersonLabel;
    private final JLabel addLicenseLabel;
    private final JLabel deletePersonLabel;
    private final JTextField licenseField;
    private final JTextField personNameField;
    private final JTextField idNumberField;
    private final JTextField deletePersonNameField;
    private final JButton saveButton;
    private final JButton deleteButton;
    private final JTextPane display;
    private final JScrollPane jsp;
    private final ParkingDB DB;
    private final JTextPane announcerDisplay;
    private final JScrollPane announcerJSP;


    public PersonsTab(ParkingDB DB) throws SQLException {

        this.DB = DB;
        this.setLayout(null);

        createLPersonLabel = new JLabel("Add Person Here");
        createLPersonLabel.setBounds(10, 20, 300, 100);

        addLicenseLabel = new JLabel("Add Plate Number Here");
        addLicenseLabel.setBounds(200, 20, 300, 100);

        personNameField = new JTextField();
        personNameField.setBounds(10, 83, 180, 25);

        addIDLabel = new JLabel("Type Person Identifier Here");
        addIDLabel.setBounds(10, 75, 300, 100);

        idNumberField = new JTextField();
        idNumberField.setBounds(10, 135, 180, 25);

        licenseField = new JTextField();
        licenseField.setBounds(200, 83, 180, 25);

        deletePersonLabel = new JLabel("Enter ID of User to Be Removed");
        deletePersonLabel.setBounds(10, 220, 300, 100);

        deletePersonNameField = new JTextField();
        deletePersonNameField.setBounds(10, 283, 180, 25);

        saveButton = new JButton("Add Person");
        saveButton.addActionListener(new saveButton());
        saveButton.setBounds(10, 167, 180, 25);

        deleteButton = new JButton("Remove Person");
        deleteButton.addActionListener(new deleteButton());
        deleteButton.setBounds(10, 320, 180, 25);

        display = new JTextPane();
        jsp = new JScrollPane(display);
        jsp.setBounds(450, 60, 229, 250);
        display.setText(DB.getAllPersonsEntries());
        display.setEditable(false);

        announcerDisplay = new JTextPane();
        announcerJSP = new JScrollPane(announcerDisplay);
        announcerJSP.setBounds(450, 28, 229, 30);
        announcerDisplay.setEditable(false);

        this.add(createLPersonLabel);
        this.add(addLicenseLabel);
        this.add(personNameField);
        this.add(addIDLabel);
        this.add(idNumberField);
        this.add(licenseField);
        this.add(saveButton);
        this.add(deleteButton);
        this.add(deletePersonLabel);
        this.add(deletePersonNameField);
        this.add(jsp);
        this.add(announcerJSP);

        setVisible(true);
    }

    private class saveButton implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            try {
                String name = personNameField.getText();
                String lisence = licenseField.getText();
                String idNumber = idNumberField.getText();
                DB.insertPerson(idNumber, lisence, name);
                System.out.println("Person Adding Successful!");
                personNameField.setText("");
                licenseField.setText("");
                idNumberField.setText("");
                display.setText(DB.getAllPersonsEntries());
                announcerDisplay.setText("Person Adding Successful!");
            } catch (SQLException ex) {
                System.out.print("Person Adding Failed!");
                announcerDisplay.setText("Person Adding Failed!");
            }
        }
    }

    private class deleteButton implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            try {
                String name = deletePersonNameField.getText();
                int result = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete user " + name + "?");
                if (result == JOptionPane.YES_NO_OPTION) {
                    DB.deletePersonEntry(name);
                    System.out.println("Person Deletion Successful!");
                    display.setText(DB.getAllPersonsEntries());
                    deletePersonNameField.setText("");
                }
            } catch (SQLException ex) {
                System.out.print("Person Deletion Failed!");
            }
        }
    }*/
}

