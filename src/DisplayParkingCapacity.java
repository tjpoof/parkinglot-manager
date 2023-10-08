package src;
import javax.naming.directory.SearchControls;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DisplayParkingCapacity extends JPanel {
    private final ParkingDB DB;
    private final JTextField lotNameField;
    private final JButton searchLot;
    private final JLabel searchLotLabel;
    private final JTextPane display;
    private final JScrollPane jsp;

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
        display.setText("A");
        display.setEditable(false);

        this.add(searchLotLabel);
        this.add(lotNameField);
        this.add(searchLot);
        this.add(jsp);


    }

    private class searchButton implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e) {

        }
    }
}
