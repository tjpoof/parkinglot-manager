package src;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.ResultSet;
import java.sql.SQLException;
public class Permit extends JPanel {
    private final JLabel titleLabel;
    private static PermitDB permitDB;
    private final JLabel permitTypeLabel;
    private final JComboBox permitTypeComboBox;
    private final JLabel permitExpirationLabel;
    private final JComboBox permitExpirationMonthComboBox;
    private final JComboBox permitExpirationDayComboBox;
    private final JComboBox permitExpirationYearComboBox;
    private final JButton saveChangesButton;
    private final JButton cancelChangesButton;
    private String permitID;
    private String name;
    public Permit(PermitDB permitDB, String permitID, String name) {
        this.permitDB = permitDB;
        this.permitID = permitID;
        this.name = name;
        setLayout(null);

        titleLabel = new JLabel("Modify Permit Here");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setBounds(200,11,304,34);

        permitTypeLabel = new JLabel("Set Permit Type: ");
        permitTypeLabel.setBounds(100, 100, 168, 14);

        permitTypeComboBox = new JComboBox();
        permitTypeComboBox.setBounds(100,120,100,20);
        permitTypeComboBox.addItem("");
        permitTypeComboBox.addItem("Student");
        permitTypeComboBox.addItem("Employee");
        permitTypeComboBox.addItem("Reserved");


        permitExpirationLabel = new JLabel("Set Permit Expiration (Month, Day, Year): ");
        permitExpirationLabel.setBounds(250,100,250,14);

        String[] months = {"","January","February","March","April","May","June","July","August","September","October","November","December"};
        permitExpirationMonthComboBox = new JComboBox(months);
        permitExpirationMonthComboBox.setBounds(250,120,100,20);

        String[] days = {"","1","2","3","4","5","6","7","8","9","10","11","12","13","14","15","16","17","18","19","20","21","22","23","24","25","26","27","28","29","30","31"};
        permitExpirationDayComboBox = new JComboBox(days);
        permitExpirationDayComboBox.setBounds(360,120,50,20);

        String[] years = {"","2023","2024","2025","2026","2027","2028","2029","2030"};
        permitExpirationYearComboBox = new JComboBox(years);
        permitExpirationYearComboBox.setBounds(420,120,70,20);

        saveChangesButton = new JButton("Save & Exit");
        saveChangesButton.addActionListener(new saveChangesButton());
        saveChangesButton.setBounds(170,200,120,20);


        cancelChangesButton = new JButton("Cancel");
        cancelChangesButton.addActionListener(new cancelChangesButton());
        cancelChangesButton.setBounds(310,200,100,20);

        this.add(titleLabel);
        this.add(permitTypeLabel);
        this.add(permitTypeComboBox);
        this.add(permitExpirationLabel);
        this.add(permitExpirationMonthComboBox);
        this.add(permitExpirationDayComboBox);
        this.add(permitExpirationYearComboBox);
        this.add(saveChangesButton);
        this.add(cancelChangesButton);
    }

    private class saveChangesButton implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            String newPermitType = permitTypeComboBox.getSelectedItem().toString();
            if (newPermitType != "") {
                try {
                    char startLetter = newPermitType.charAt(0);
                    permitDB.setPermitType(permitID, newPermitType);
                    int newIDNumber = permitDB.getIdNumber();
                    String newPermitID = String.valueOf(startLetter) + String.valueOf(newIDNumber);
                    permitDB.setPermitID(name, permitID, newPermitID);
                } catch (SQLException ex) {
                    System.out.println("Could not set permit type.");
                }
            }
            String expirationMonth = permitExpirationMonthComboBox.getSelectedItem().toString();
            String expirationDay = permitExpirationDayComboBox.getSelectedItem().toString();
            String expirationYear = permitExpirationYearComboBox.getSelectedItem().toString();
            String formattedDate = ""; // MM/DD/YYYY format
            if ((expirationMonth != "") && (expirationDay != "") && (expirationYear != "")) {
                switch (expirationMonth) {
                    case "January":
                        formattedDate += "01/";
                        break;
                    case "February":
                        formattedDate += "02/";
                        break;
                    case "March":
                        formattedDate += "03/";
                        break;
                    case "April":
                        formattedDate += "04/";
                        break;
                    case "May":
                        formattedDate += "05/";
                        break;
                    case "June":
                        formattedDate += "06/";
                        break;
                    case "July":
                        formattedDate += "07/";
                        break;
                    case "August":
                        formattedDate += "08/";
                        break;
                    case "September":
                        formattedDate += "09/";
                        break;
                    case "October":
                        formattedDate += "10/";
                        break;
                    case "November":
                        formattedDate += "11/";
                        break;
                    case "December":
                        formattedDate += "12/";
                        break;
                }
                if (Integer.valueOf(expirationDay) < 10) {
                    formattedDate += ("0" + expirationDay + "/");
                } else {
                    formattedDate += (expirationDay + "/");
                }

                formattedDate += expirationYear;
                try {
                    permitDB.setPermitExpiration(permitID, formattedDate);
                } catch (SQLException ex) {
                    System.out.println("Could not set permit expiration.");
                }
            }
            JComponent component = (JComponent) e.getSource();
            Window window = SwingUtilities.getWindowAncestor(component);
            window.dispose();
        }
    }

    private class cancelChangesButton implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            // just closes the window, doesn't apply any changes to DB
            JComponent component = (JComponent) e.getSource();
            Window window = SwingUtilities.getWindowAncestor(component);
            window.dispose();
        }
    }

} // end class
