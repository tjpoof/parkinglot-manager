/**
 * @author James Donlon, Matthew Hobden, Tau Duelz, Sean Diep, TJ Harrison
 * @description Provides functionality to add a vehicle.
 */
package src;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;


public class AddVehicleTab extends JPanel {
    private final JLabel addVehicleTitleLabel;
    private final JLabel  addPlateNumLabel;
    private final JTextField licensePlateNumberTextField;
    private final JTextField makeTextField;
    private final JTextField modelTextField;
    private final JLabel makeLabel;
    private final JLabel modelLabel;
    private final JButton addButton;
    private final JLabel addIDLabel;
    private final JTextField IDTextField;
    JTextPane display;
    JScrollPane jsp;
    private final ParkingDB DB;

    String  make, model;


    public AddVehicleTab(ParkingDB DB){
        this.DB = DB;
        setLayout(null);

        addVehicleTitleLabel = new JLabel("Add a New Vehicle here");
        addVehicleTitleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        addVehicleTitleLabel.setBounds(10, 11, 304, 34);

        addPlateNumLabel = new JLabel("Enter license plate number"); // keep as string because plate numbers are
        addPlateNumLabel.setBounds(10, 56, 168, 14);

        licensePlateNumberTextField = new JTextField();
        licensePlateNumberTextField.setBounds(10, 81, 136, 25);
        licensePlateNumberTextField.setColumns(10);

        addIDLabel = new JLabel("Enter ID Number:");
        addIDLabel.setBounds(187, 56, 168, 14);

        IDTextField = new JTextField();
        IDTextField.setBounds(187, 81, 136, 25);
        IDTextField.setColumns(10);


        makeTextField = new JTextField();
        makeTextField.setBounds(10, 137, 136, 25);
        makeTextField.setColumns(10);

        makeLabel = new JLabel("Make");
        makeLabel.setBounds(10, 112, 136, 14);

        modelLabel = new JLabel("Model");
        modelLabel.setBounds(187, 112, 98, 14);

        modelTextField = new JTextField();
        modelTextField.setBounds(187, 137, 136, 25);
        modelTextField.setColumns(10);

        addButton = new JButton("Add");
        addButton.addActionListener(new AddButtonListener()); // button adds car to data base
        addButton.setBounds(110, 379, 89, 23);

        display = new JTextPane();
        jsp = new JScrollPane(display);
        jsp.setBounds(450, 59, 229, 30);
        display.setEditable(false);


        this.add(addVehicleTitleLabel);
        this.add(addPlateNumLabel);
        this.add(licensePlateNumberTextField);
        this.add(addButton);
        this.add(makeLabel);
        this.add(makeTextField);
        this.add(modelLabel);
        this.add(modelTextField);
        this.add(addIDLabel);
        this.add(IDTextField);
        this.add(jsp);

        setVisible(true);
    }//end window

    private class AddButtonListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            String licensePlateNumber = (String) licensePlateNumberTextField.getText();
            String model = (String) modelTextField.getText();
            String make = (String) makeTextField.getText();
            String idNumber = (String) IDTextField.getText();

            try {
                DB.insertVehicle(licensePlateNumber,make, model, idNumber);
                display.setText("Vehicle Added to Database");
                licensePlateNumberTextField.setText("");
                modelTextField.setText("");
                makeTextField.setText("");
                IDTextField.setText("");
            } catch (SQLException ex) {
                display.setText("Vehicle NOT Added to Database (Error)");
            }
        }

    }// end add car button





}//end class