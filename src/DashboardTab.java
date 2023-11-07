/**
 * @author James Donlon, Matthew Hobden, Tau Duelz, Sean Diep, TJ Harrison
 * @description Provides user with a welcome screen!
 */
package src;

import java.awt.*;

import javax.swing.*;

public class DashboardTab extends JPanel{

    JLabel homePanelTitleLabel;

    public DashboardTab(PermitDB permitDB, LotDB lotDB) {
        setLayout(null);
        PieChart p = new PieChart(lotDB);
        homePanelTitleLabel = new JLabel("Welcome to the premium vehicle management software. Serving valued customers since 1993"); // ***home page***
        homePanelTitleLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        homePanelTitleLabel.setBounds(10, 11, 600, 42);



        p.setBounds(720, 11, 300, 300);


        this.add(p);
        this.add(homePanelTitleLabel);

        setVisible(true);
    }
}