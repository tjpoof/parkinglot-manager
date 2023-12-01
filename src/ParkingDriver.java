/**
 * @author James Donlon, Matthew Hobden, Tau Duelz, Sean Diep, TJ Harrison
 * @description Provides functionality to the entire app!
 */
package src;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

public class ParkingDriver {
    public static void main(String[] args) throws SQLException {
        ViolationDB ViolationDB = new ViolationDB();

        PersonDB PersonDB = new PersonDB();
        PermitDB PermitDB = new PermitDB(PersonDB);
        LotDB LotDB = new LotDB();
        VehicleDB VehicleDB = new VehicleDB();

        JFrame frame = new JFrame("Parking Management Software"); // Set the title here
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setBounds(100, 100, 1075, 580);
        frame.setResizable(false);

        JLabel titleLabel = new JLabel("Parking Management Software");
        titleLabel.setBounds(0, 10, 600, 43);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18)); // Adjust font and size if needed
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);


        JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
        tabbedPane.setBounds(10, 50, 1040, 478);
        DashboardTab tab1 = new DashboardTab(PermitDB, ViolationDB);
        PermitManagement tab2 = new PermitManagement(PermitDB, PersonDB, VehicleDB);
        PeopleTab tab3 = new PeopleTab(PermitDB, PersonDB, VehicleDB, tab2);
        JPanel tab4 = new LotStatistics(LotDB, tab1);
        JPanel tab5 = new ViolationManagement(VehicleDB, ViolationDB, LotDB, tab1);
        JPanel tab6 = new SearchTab(PermitDB, PersonDB, VehicleDB, tab2, tab3);

        tabbedPane.addTab("Dashboard", tab1);
        tabbedPane.addTab("Permit Management", tab2);
        tabbedPane.addTab("People", tab3);
        tabbedPane.addTab("Lots", tab4);
        tabbedPane.addTab("Violations", tab5);
        tabbedPane.addTab("Search", tab6);


        JPanel mainPanel = new JPanel(null);
        mainPanel.add(titleLabel, BorderLayout.NORTH);
        mainPanel.add(tabbedPane, BorderLayout.SOUTH);

        frame.add(mainPanel);

        frame.setVisible(true);
    }
}