package src;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

public class DisplayParkingCapacity extends JPanel {
    private final ParkingDB DB;
    private final JTextField lotNameField;
    private final JButton searchLot;
    private final JLabel searchLotLabel;
    private final JTextPane display;
    private final JScrollPane jsp;
    private final JTextPane announcerDisplay;
    private final JScrollPane announcerJSP;

    public DisplayParkingCapacity(ParkingDB DB){
        this.DB = DB;
        this.setLayout(null);

        searchLotLabel = new JLabel("Enter Lot To Search Here");
        searchLotLabel.setBounds(10, 0, 300, 100);

        lotNameField = new JTextField();
        lotNameField.setBounds(10, 63, 180, 25);

        searchLot = new JButton("Search!");
        searchLot.addActionListener(new searchButton());
        searchLot.setBounds(10, 100, 180, 25);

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
        this.add(announcerJSP);
        this.add(jsp);


    }

    private class searchButton implements ActionListener{
        public void actionPerformed(ActionEvent e) {
            String lotName = lotNameField.getText();
            System.out.println(lotName);
            try {
                display.setText(DB.searchLotTable(lotName));
            } catch (SQLException ex) {
                System.out.println("Error!");
            }
        }
    }
}
