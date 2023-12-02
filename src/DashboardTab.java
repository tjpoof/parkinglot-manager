/**
 * @author James Donlon, Matthew Hobden, Tau Duelz, Sean Diep, TJ Harrison
 * @description Provides user with a welcome screen!
 */
package src;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DashboardTab extends JPanel {

    private JLabel homePanelTitleLabel;
    private PermitDB permitDB;
    private PieChart p;
    private ResultSet resultSet;

    private JTextPane lotStatsPane;

    private ViolationDB violationDB;

    private JTable table;
    private JScrollPane tableScrollPane;

    private JScrollPane textInfoScroll;
    private JButton refreshButton;

    public DashboardTab(PermitDB permitDB, ViolationDB violationDB) {


        this.permitDB = permitDB;
        this.violationDB = violationDB;

        setLayout(null);
        p = new PieChart(violationDB);
        p.setBounds(10, 50, 300, 300);
        homePanelTitleLabel = new JLabel("Welcome to the premium vehicle management software. Serving valued customers since 1993"); // ***home page***
        homePanelTitleLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        this.add(p);
        homePanelTitleLabel.setBounds(10, 11, 750, 42);
        this.add(homePanelTitleLabel);

        lotStatsPane = new JTextPane();
        lotStatsPane.setEditable(false);
        String lotVioDisplay = PieChart.getPieString();
        lotStatsPane.setText(lotVioDisplay);

        textInfoScroll = new JScrollPane(lotStatsPane);
        textInfoScroll.setBounds(15,350, 293, 100);

        createTable();

        refreshButton = new JButton("refresh");
        refreshButton.setBounds(715, 400, 100, 20);
        refreshButton.addActionListener(new RefreshButton());

        // Add the components to the tab
        this.add(homePanelTitleLabel);
        this.add(textInfoScroll);
        setVisible(true);

    }

    public DashboardTab() {

        setLayout(null);
        p = new PieChart(violationDB);
        p.setBounds(10, 50, 300, 300);
        homePanelTitleLabel = new JLabel("Welcome to the premium vehicle management software. Serving valued customers since 1993"); // ***home page***
        homePanelTitleLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        this.add(p);
        homePanelTitleLabel.setBounds(10, 11, 750, 42);
        this.add(homePanelTitleLabel);

        lotStatsPane = new JTextPane();
        lotStatsPane.setEditable(false);
        String lotVioDisplay = PieChart.getPieString();
        lotStatsPane.setText(lotVioDisplay);

        textInfoScroll = new JScrollPane(lotStatsPane);
        textInfoScroll.setBounds(15,350, 293, 100);

        createTable();

        refreshButton = new JButton("refresh");
        refreshButton.setBounds(715, 400, 100, 20);
        refreshButton.addActionListener(new RefreshButton());

        // Add the components to the tab
        this.add(homePanelTitleLabel);
        this.add(textInfoScroll);
        setVisible(true);

    }

    private void createTable() {
        Object rowData[][] = {{"Row1-Column1", "Row1-Column2", "Row1-Column3","Row1-Column4"}};
        Object columnNames[] = {"id","License Plate", "Type", "Date"};
        String spacer = "               ";
        // create a table model and table based on it


        DefaultTableModel mTableModel = new DefaultTableModel(rowData, columnNames) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        mTableModel.removeRow(0);
        Object[] rows;


            try {
                resultSet = violationDB.getViolationsByRecency();
                while (resultSet.next()) {
                    // add the values to the temporary row
                    rows = new Object[]{resultSet.getString("id"), resultSet.getString("licensePlate"), resultSet.getString("description"), resultSet.getString("dateOccurred")};
                    // add the temp row to the table
                    mTableModel.addRow(rows);
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }

        table = new JTable(mTableModel);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        tableScrollPane = new JScrollPane(table);
        tableScrollPane.setBounds(480, 50, 469, 300);
        int A = this.getWidth();
        int B = this.getHeight();
        table.setSize(A, B);

        table.getColumnModel().getColumn(0).setPreferredWidth(130);
        table.getColumnModel().getColumn(1).setPreferredWidth(130);
        table.getColumnModel().getColumn(2).setPreferredWidth(130);
        this.add(tableScrollPane);

    }

    private class RefreshButton implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            createTable();
            String lotVioDisplay = PieChart.getPieString();
            lotStatsPane.setText(lotVioDisplay);
        }
    }

    public boolean updateTables() {
        this.remove(tableScrollPane);
        createTable();
        String lotVioDisplay = PieChart.getPieString();
        lotStatsPane.setText(lotVioDisplay);
        return true;
    }

    public boolean updateChart() {
        this.remove(p);
        p.createPieChart();
        this.add(p);
        return true;
    }
}