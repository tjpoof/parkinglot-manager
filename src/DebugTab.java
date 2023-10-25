/**
 * @author James Donlon, Matthew Hobden, Tau Duelz, Sean Diep, TJ Harrison/
 * @description Provides developers with a debugging tab!
 */
/*package src;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

import javax.swing.*;

public class DebugTab extends JPanel{
    JLabel label1;
    JButton debugButton;
    PermitDB DB;


    public DebugTab(PermitDB DB) {
        this.DB = DB;
        this.setLayout(null);

        label1 = new JLabel("");
        label1.setBounds(10, 60, 300, 100);

        debugButton = new JButton("Print all tables to console");
        debugButton.addActionListener(new debugLotButton());
        debugButton.setBounds(10, 10, 180, 25);

        this.add(label1);
        this.add(debugButton);

        setVisible(true);
    }

    private class debugLotButton implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            try {
                //DB.displayLotTable();
                DB.displayVehicleTable();
                DB.displayPersonTable();
                DB.displayPermitTable();
            } catch (SQLException ex) {
                System.out.print("Table Creation Failed!");
            }
        }
    }
}

 */