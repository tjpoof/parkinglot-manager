/**
 * @author James Donlon, Matthew Hobden, Tau Duelz, Sean Diep, TJ Harrison
 * @description Provides functionality to add a lot and other lot information.
 */
package src;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.*;

// no longer used Lot tabs have been combined

public class LotSettingsTab extends JPanel{
    /*
    private final JLabel lotSizeLabel;
    private final JLabel createLotLabel;
    private final JLabel deleteLotLabel;
    private final JLabel settingsTitleLabel;
    private final JLabel createLotStatus;
    private final JTextField lotStatusField;
    private JTextField lotSizeField;
    private JTextField lotNameField;
    private JTextField deleteLotNameField;
    private JButton saveButton;
    private JButton deleteButton;
    private JTextPane display;
    private JScrollPane jsp;
    private LotDB DB;
    private DefaultComboBoxModel list;
    JComboBox lotsSelector;
    String lotSelection;
    String lotNames;
*/

    public LotSettingsTab(LotDB LotDB) throws SQLException {
      /*
        this.DB = LotDB;
        this.setLayout(null);

        settingsTitleLabel = new JLabel("Change parking lot size and permits here "); // settings page
        settingsTitleLabel.setBounds(10, 11, 283, 14);

        createLotLabel = new JLabel("Create Lot Here");
        createLotLabel.setBounds(10, 20, 300, 100);

        lotNameField = new JTextField();
        lotNameField.setBounds(10, 83, 180, 25);

        lotSizeLabel = new JLabel("Enter Lot Size Here");
        lotSizeLabel.setBounds(200, 20, 300, 100);

        lotSizeField = new JTextField();
        lotSizeField.setBounds(200, 83, 180, 25);

        deleteLotLabel = new JLabel("Delete Lot Here");
        deleteLotLabel.setBounds(10, 220, 300, 100);


        createLotStatus = new JLabel("Set Lot Status Here");
        createLotStatus.setBounds(10, 94, 300, 100);

        lotStatusField = new JTextField();
        lotStatusField.setBounds(10, 157, 180, 25);


        saveButton = new JButton("Create New Lot");
        saveButton.addActionListener(new saveButton());
        saveButton.setBounds(10, 194, 180, 25);

        deleteButton = new JButton("Delete Lot");
        deleteButton.addActionListener(new deleteButton());
        deleteButton.setBounds(10, 320, 180, 25);

        display = new JTextPane();
        jsp = new JScrollPane(display);
        jsp.setBounds(450, 59, 229, 142);
        display.setText(DB.getTotalLotEntries());
        display.setEditable(false);

         list = new DefaultComboBoxModel();

         updateComboBox();// set up the list for the first time

        lotsSelector = new JComboBox(list);
        lotsSelector.setBounds(10, 283, 180, 25);
        lotsSelector.addActionListener(new lotsSelectorListener());


        this.add(settingsTitleLabel);
        this.add(createLotLabel);
        this.add(lotSizeField);
        this.add(lotSizeLabel);
        this.add(lotNameField);
        this.add(saveButton);
        this.add(deleteButton);
        this.add(deleteLotLabel);
        this.add(lotStatusField);
        this.add(createLotStatus);
        this.add(jsp);
        this.add(lotsSelector);

        setVisible(true);

 */
    }
/*
    private class saveButton implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            String name = lotNameField.getText();
            String capacity = lotSizeField.getText();
            String status = lotStatusField.getText();
            try {
                if (status.isEmpty()){
                    status = "Working";
                }
                DB.insertLot(name, capacity, status);
                System.out.println("Lot Creation Successful!");
                display.setText(DB.getTotalLotEntries());
                updateComboBox();//update list after adding a new lot
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, name + " already exists or input information is incorrect!");
                System.out.print("Lot Creation Failed!");
            }
            lotNameField.setText("");//empty the boxes
            lotSizeField.setText("");
            lotStatusField.setText("");
        }
    }

    private class deleteButton implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            try {
                String name = (String) lotsSelector.getSelectedItem();
                DB.deleteLotEntry(name);
                updateComboBox();//update list after deleting a lot
                System.out.println("Lot Deletion Successful!");
                display.setText(DB.getTotalLotEntries());
            } catch (SQLException ex) {
                System.out.print("Lot Deletion Failed!");
            }
        }
    }

    private class lotsSelectorListener implements ActionListener {
        public void actionPerformed(ActionEvent e)
        {
            lotSelection = (String) lotsSelector.getSelectedItem();
        }
    }

private void updateComboBox() {

    //update list after adding a new lot
    ResultSet rs = null;
            try {
        list.removeAllElements();

        rs = DB.getLotNames();
                list.addElement(" ");
        while(rs.next()) {
            lotNames = rs.getString("lotName");
            list.addElement(lotNames);
        }

    } catch (SQLException ex) {
        System.out.print("Lot name combo box Failed!");
    }

}//end update


 */
}