/**
 * @author James Donlon, Matthew Hobden, Tau Duelz, Sean Diep, TJ Harrison
 * @description Provides user with a welcome screen!
 */
package src;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

public class DashboardTab extends JPanel {

    JLabel homePanelTitleLabel;
    PermitDB permitDB;
    PieChart p;
    JTextPane textPane;
    JButton addButton;
    JButton removeButton;
    JButton editButton;
    JTextField searchField;  // Add the search field
    JButton searchButton;    // Add the search button
    JTextArea searchResults; // Add the area for search result

    public DashboardTab(PermitDB permitDB, LotDB lotDB) {
        //my dumbass stuff
        this.permitDB = permitDB;
        setLayout(null);
        p = new PieChart(lotDB);
        p.setBounds(720, 11, 300, 300);
        homePanelTitleLabel = new JLabel("Welcome to the premium vehicle management software. Serving valued customers since 1993"); // ***home page***
        homePanelTitleLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        //homePanelTitleLabel.setBounds(10, 11, 600, 42);
        this.add(p);
        homePanelTitleLabel.setBounds(10, 11, 750, 42);
        this.add(homePanelTitleLabel);

        // Create a JTextField for entering the search query
        searchField = new JTextField();
        searchField.setBounds(10, 370, 170, 30);
        this.add(searchField);

        // Create a JButton for performing the search
        searchButton = new JButton("Search");
        searchButton.setBounds(187, 370, 80, 30);
        this.add(searchButton);

        // Create a JTextArea to display the search results
        searchResults = new JTextArea();
        searchResults.setEditable(false);
        searchResults.setBounds(10, 410, 250, 200);
        this.add(searchResults);

        // Create a JTextPane for displaying violations
        textPane = new JTextPane();
        textPane.setEditable(false);
        textPane.setBounds(10, 60, 250, 300);

        // Create buttons for adding, removing, and editing violations
        addButton = new JButton("Add Violation");
        addButton.setBounds(270, 60, 120, 30);

        removeButton = new JButton("Remove Violation");
        removeButton.setBounds(270, 100, 120, 30);

        editButton = new JButton("Edit Violation");
        editButton.setBounds(270, 140, 120, 30);

        // Set the text for the JTextPane (you can load actual violation data here)
        String text = "Tester";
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

        // ActionListener for the search button
        searchButton.addActionListener(new SearchVehicleButton());
    }

    private class SearchVehicleButton implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                String plate = searchField.getText();
                String vehicleInfo = permitDB.searchPermitTable(plate);
                System.out.println(vehicleInfo);
                searchResults.setText(vehicleInfo);
                searchField.setText("");
            } catch (SQLException ex) {
                System.out.print("Vehicle Search Failed!");
            }
        }
    }


    public void update() {
        this.remove(p);
        p.createPieChart();
        this.add(p);
    }
}

