package src;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;


/**
 * The class Display parking capacity extends J panel
 */
public class DisplayParkingCapacity extends JPanel {
    private final ParkingDB DB;
    private final JTextField lotNameField;
    private final JButton searchLot, searchAllLots;
    private final JLabel searchLotLabel;
    private final JTextPane display;
    private final JScrollPane jsp;
    private final JTextPane announcerDisplay;
    private final JScrollPane announcerJSP;


    /**
     *
     * Display parking capacity
     *
     * @param DB  the  DB.
     * @return public
     */
    public DisplayParkingCapacity(ParkingDB DB){

        this.DB = DB;
        this.setLayout(null);

        searchLotLabel = new JLabel("Enter Lot To Search Here");
        searchLotLabel.setBounds(10, 0, 300, 100);

        lotNameField = new JTextField();
        lotNameField.setBounds(10, 63, 180, 25);

        searchLot = new JButton("Search Lot!");
        searchLot.addActionListener(new searchButton());
        searchLot.setBounds(10, 100, 180, 25);

        searchAllLots = new JButton("Search All Lots!");
        searchAllLots.addActionListener(new searchAllButton());
        searchAllLots.setBounds(10, 135, 180, 25);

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
        this.add(searchLot);
        this.add(searchAllLots);
        this.add(announcerJSP);
        this.add(jsp);


    }

    private class searchButton implements ActionListener{

        /**
         *
         * Action performed
         *
         * @param e  the e.
         */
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

        /**
         *
         * Action performed
         *
         * @param e  the e.
         */
        public void actionPerformed(ActionEvent e) {

            String lotName = lotNameField.getText();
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
