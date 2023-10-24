/**
 * @author James Donlon, Matthew Hobden, Tau Duelz, Sean Diep, TJ Harrison
 * @description Provides user with a welcome screen!
 */
package src;

import java.awt.*;

import javax.swing.*;
import javax.swing.border.Border;

public class DashboardTab extends JPanel{

    JLabel homePanelTitleLabel;

    public DashboardTab(ParkingDB DB) {
        setLayout(null);

        homePanelTitleLabel = new JLabel(
                "Welcome to the premium vehicle management software. \r\nServing valued customers since 1993"); // ***home page***

        homePanelTitleLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        homePanelTitleLabel.setBounds(10, 11, 700, 42);

        this.add(homePanelTitleLabel);

        setVisible(true);
    }
}