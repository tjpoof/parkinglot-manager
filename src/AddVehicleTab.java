package src;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Calendar;

public class AddVehicleTab extends JPanel {
    private final JTextField firstNameTextField, lastNameTextField;
    private final JLabel addVehicleTitleLabel, addPlateNumLabel;
    private final JTextField licensePlateNumberTextField, lotAssignedTextField;
    private final JTextField makeTextField, modelTextField;
    private final JLabel firstNameLabel, lastNameLabel;
    private final JLabel makeLabel, modelLabel;
    private final JLabel whenExpireLabel, lotAssignedLabel;
    private final JButton addButton;
    JComboBox expireComboBox;
    SimpleDateFormat sdformat = new SimpleDateFormat("yyyy-MM-dd");
    int daysTillExpire =1; // default to 1 day visitors pass
    String dateString, make, model;


    public AddVehicleTab(ParkingDB DB){
        setLayout(null);

        addVehicleTitleLabel = new JLabel("Add a New Vehicle here");
        addVehicleTitleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        addVehicleTitleLabel.setBounds(10, 11, 304, 34);

        addPlateNumLabel = new JLabel("Enter license plate number"); // keep as string because plate numbers are
        addPlateNumLabel.setBounds(10, 56, 168, 14);

        licensePlateNumberTextField = new JTextField();
        licensePlateNumberTextField.setBounds(10, 81, 136, 25);
        licensePlateNumberTextField.setColumns(10);

        firstNameTextField = new JTextField();
        firstNameTextField.setBounds(10, 137, 136, 25);
        firstNameTextField.setColumns(10);

        firstNameLabel = new JLabel("First Name");
        firstNameLabel.setBounds(10, 112, 136, 14);

        lastNameLabel = new JLabel("Last Name");
        lastNameLabel.setBounds(187, 112, 98, 14);

        lastNameTextField = new JTextField();
        lastNameTextField.setBounds(187, 137, 136, 25);
        lastNameTextField.setColumns(10);

        lotAssignedLabel = new JLabel("Enter lot Assignment");
        lotAssignedLabel.setBounds(10, 170, 120, 14);

        lotAssignedTextField = new JTextField();
        lotAssignedTextField.setBounds(10, 190, 136, 25);
        lotAssignedTextField.setColumns(10);

        makeTextField = new JTextField();
        makeTextField.setBounds(10, 245, 136, 25);
        makeTextField.setColumns(10);

        makeLabel = new JLabel("Make");
        makeLabel.setBounds(10, 225, 136, 14);

        modelLabel = new JLabel("Model");
        modelLabel.setBounds(187, 225, 98, 14);

        modelTextField = new JTextField();
        modelTextField.setBounds(187, 245, 136, 25);
        modelTextField.setColumns(10);

        whenExpireLabel = new JLabel("When will the pass expire");
        whenExpireLabel.setBounds(83, 280, 293, 14);

        expireComboBox = new JComboBox();
        expireComboBox.setModel(new DefaultComboBoxModel(new String[] { "1 day", "1 week", "1 Month", "6 Month", "12 Month" }));
        expireComboBox.setBounds(110, 300, 98, 22);
        expireComboBox.addActionListener(new expireComboBoxListener());

        addButton = new JButton("Add");
        addButton.addActionListener(new AddButtonListener()); // button adds car to data base
        addButton.setBounds(110, 379, 89, 23);





        this.add(addVehicleTitleLabel);
        this.add(addPlateNumLabel);
        this.add(licensePlateNumberTextField);
        this.add(firstNameLabel);
        this.add(firstNameTextField);
        this.add(lastNameLabel);
        this.add(lastNameTextField);
        this.add(whenExpireLabel);
        this.add(lotAssignedLabel);
        this.add(lotAssignedTextField);
        this.add(addButton);
        this.add(expireComboBox);
        this.add(makeLabel);
        this.add(makeTextField);
        this.add(modelLabel);
        this.add(modelTextField);

        setVisible(true);
    }//end window

    private class AddButtonListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {

            String lotSelection = (String) lotAssignedTextField.getText();
            String firstName = (String) firstNameTextField.getText();
            String lastName = (String) lastNameTextField.getText();
            String licensePlateNumber = (String) licensePlateNumberTextField.getText();
            String model = (String) modelTextField.getText();
            String make = (String) makeTextField.getText();

            Calendar cal = Calendar.getInstance();
            cal.add(Calendar.DAY_OF_MONTH, daysTillExpire);
            String dateString = sdformat.format(cal.getTime());// parses a calendar object to a string to be saved in database

            //add database interactions here using above data
        }

    }// end add car button

    private class expireComboBoxListener implements ActionListener {
        public void actionPerformed(ActionEvent e)// ----------------------------------select length of pass
        {// "1 day", "1 week", "1 Month", "6 Month", "12 Month"

            String selection = (String) expireComboBox.getSelectedItem();
            if (selection.equals("1 day")) {
                daysTillExpire = 1;
            }
            if (selection.equals("1 week")) {
                daysTillExpire = 7;
            }
            if (selection.equals("1 Month")) {
                daysTillExpire = 30;
            }
            if (selection.equals("6 Month")) {
                daysTillExpire = 180;
            }
            if (selection.equals("12 Month")) {
                daysTillExpire = 365;
            }

        }
    }// end combo box listener



}//end class
