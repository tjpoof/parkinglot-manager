package src;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

public class ParkingDriver {
    public static void main(String[] args) throws SQLException {

        ParkingDB DB = new ParkingDB();
        DB.run();

        // Create the main frame
        JFrame frame = new JFrame("Parking Management Software"); // Set the title here
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setBounds(100, 100, 975, 580);
        frame.setResizable(false);

        JLabel titleLabel = new JLabel("Parking Management Software");
        titleLabel.setBounds(0, 10, 500, 43);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18)); // Adjust font and size if needed
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);


        JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
        tabbedPane.setBounds(10, 50, 935, 478);
        JPanel tab1 = new DashboardTab(DB);
        JPanel tab2 = new PermitManagement(DB);
        JPanel tab3 = new AddVehicleTab(DB);
        JPanel tab4 = new RemoveVehicle(DB);
        JPanel tab5 = new DisplayParkingCapacity(DB);
        JPanel tab6 = new SettingsTab(DB);
        JPanel tab7 = new PersonsTab(DB);
        JPanel tab8 = new DebugTab(DB);
        JPanel tab9 = new ViolationManagement(DB);


        tabbedPane.addTab("Dashboard", tab1);
        tabbedPane.addTab("Permit Management", tab2);
        tabbedPane.addTab("Add Vehicle", tab3);
        tabbedPane.addTab("Remove Vehicle", tab4);
        tabbedPane.addTab("Display Parking Capacity", tab5);
        tabbedPane.addTab("Settings", tab6);
        tabbedPane.addTab("People", tab7);
        tabbedPane.addTab("Debug", tab8);
        tabbedPane.addTab("Violation Management", tab9);


        JPanel mainPanel = new JPanel(null);
        mainPanel.add(titleLabel, BorderLayout.NORTH);
        mainPanel.add(tabbedPane, BorderLayout.SOUTH);

        frame.add(mainPanel);

        frame.setVisible(true);
    }
}
