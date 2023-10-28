/**
 * @author James Donlon, Matthew Hobden, Tau Duelz, Sean Diep, TJ Harrison
 * @description Provides user with a welcome screen!
 */
package src;

import javax.swing.*;
import java.awt.*;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DashboardTab extends JPanel{

    JLabel homePanelTitleLabel;

    //my dumbass stuff
    JTextPane textPane;
    JButton addButton;
    JButton removeButton;
    JButton editButton;
    public DashboardTab(PermitDB DB) {
        setLayout(null);

        homePanelTitleLabel = new JLabel(
                "Welcome to the premium vehicle management software. Serving valued customers since 1993"); // ***home page***

        homePanelTitleLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        homePanelTitleLabel.setBounds(10, 11, 750, 42);

        this.add(homePanelTitleLabel);


        // Create a JTextPane for displaying violations
        textPane = new JTextPane();
        textPane.setEditable(false); // Make it non-editable
        textPane.setBounds(10, 60, 500, 300);

        // Create buttons for adding, removing, and editing violations
        addButton = new JButton("Add Violation");
        addButton.setBounds(520, 60, 120, 30);

        removeButton = new JButton("Remove Violation");
        removeButton.setBounds(520, 100, 120, 30);

        editButton = new JButton("Edit Violation");
        editButton.setBounds(520, 140, 120, 30);

        // Set the text for the JTextPane (you can load actual violation data here)
        String text = "List of Violations:\n- Violation 1\n- Violation 2\n- Violation 3";
        textPane.setText(text);

        // ActionListener for the add button
        addButton.addActionListener(new ActionListener() {
            @Override
        public void actionPerformed(ActionEvent e) {
            // Implement code to add a violation when the button is clicked
        }
    });

    // ActionListener for the remove button
        removeButton.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            // Implement code to remove a violation when the button is clicked
        }
    });

    // ActionListener for the edit button
        editButton.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            // Implement code to edit a violation when the button is clicked
        }
    });

    // Create a panel with a titled border for displaying "Violations"
    JPanel violationsPanel = new JPanel();
    //titledBorder = BorderFactory.createTitledBorder("Violations");
       // violationsPanel.setBorder(titledBorder);
        violationsPanel.setBounds(520, 190, 240, 170);

    // Add the components to the tab
        this.add(homePanelTitleLabel);
        this.add(textPane);
        this.add(addButton);
        this.add(removeButton);
        this.add(editButton);
        this.add(violationsPanel);
        setVisible(true);
    }
}