package src;

import javax.swing.*;
import java.awt.*;

public class AddVehicleTab extends JPanel {
    private final JTextField firstNameTextField;
    private final JLabel addVehicleTitleLabel, addPlateNumLabel;

    private final JTextField licensePlateNumber;
    private final JTextField lastNameTextField;
    private final JLabel firstNameLabel;
    private final JLabel lastNameLabel;

    public AddVehicleTab(ParkingDB DB){
        setLayout(null);

        addVehicleTitleLabel = new JLabel("Add a New Vehicle here");
        addVehicleTitleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        addVehicleTitleLabel.setBounds(10, 11, 304, 34);

        addPlateNumLabel = new JLabel("Enter license plate number"); // keep as string because plate numbers are
        addPlateNumLabel.setBounds(10, 56, 168, 14);

        licensePlateNumber = new JTextField();
        licensePlateNumber.setBounds(10, 81, 136, 25);
        licensePlateNumber.setColumns(10);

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

        this.add(addVehicleTitleLabel);
        this.add(addPlateNumLabel);
        this.add(licensePlateNumber);
        this.add(firstNameLabel);
        this.add(firstNameTextField);
        this.add(lastNameLabel);
        this.add(lastNameTextField);

        setVisible(true);
    }
}
