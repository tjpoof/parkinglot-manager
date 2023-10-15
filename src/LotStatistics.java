/**
 * @author James Donlon, Matthew Hobden, Tau Duelz, Sean Diep, TJ Harrison
 * @description Provides functionality to see lot statistics
 */
package src;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

/**
 * The class Display parking capacity extends J panel
 */
public class LotStatistics extends JPanel {
    private final ParkingDB DB;
    private final JTextField lotNameField;
    private final JButton searchAllLotsButton;
    private final JButton searchLotButton;
    private final JLabel searchLotLabel;
    private final JTextPane display;
    private final JScrollPane jsp;
    private final JTextPane announcerDisplay;
    private final JScrollPane announcerJSP;


    /**
     *
     * Display parking capacity
     *
     */
    public LotStatistics(ParkingDB DB){


        this.DB = DB;
        this.setLayout(null);

        searchLotLabel = new JLabel("Enter Lot To Search Here");
        searchLotLabel.setBounds(10, 0, 300, 100);

        lotNameField = new JTextField();
        lotNameField.setBounds(10, 63, 180, 25);

        searchLotButton = new JButton("Search Lot!");
        searchLotButton.addActionListener(new searchButton());
        searchLotButton.setBounds(10, 100, 180, 25);

        searchAllLotsButton = new JButton("Search All Lots!");
        searchAllLotsButton.addActionListener(new searchAllButton());
        searchAllLotsButton.setBounds(10, 135, 180, 25);

        display = new JTextPane();
        jsp = new JScrollPane(display);
        jsp.setBounds(350, 63, 229, 250);
        display.setEditable(false);

        announcerDisplay = new JTextPane();
        announcerJSP = new JScrollPane(announcerDisplay);
        announcerJSP.setBounds(350, 31, 229, 30);
        announcerDisplay.setEditable(false);

        this.add(searchLotLabel);
        this.add(lotNameField);
        this.add(searchLotButton);
        this.add(searchAllLotsButton);
        this.add(announcerJSP);
        this.add(jsp);


    }

    private class searchButton implements ActionListener{
        public void actionPerformed(ActionEvent e) {

            String lotName = lotNameField.getText();
            try {
                display.setText(DB.searchLotTable(lotName));
                lotNameField.setText("");
                announcerDisplay.setText(lotName + " found!");
            } catch (SQLException ex) {
                System.out.println("Error!");
            }
        }
    }

    private class searchAllButton implements ActionListener{
        public void actionPerformed(ActionEvent e) {
            try {
                display.setText(DB.displayLotTable());
                lotNameField.setText("");
                announcerDisplay.setText("All lots being shown!");
            } catch (SQLException ex) {
                System.out.println("Error!");
            }
        }
    }
}
