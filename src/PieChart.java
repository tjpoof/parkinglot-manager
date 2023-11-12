package src;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PiePlot;
import org.jfree.data.general.DefaultPieDataset;

import javax.swing.*;
import java.awt.*;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PieChart extends JPanel {
    private ViolationDB DB;
    public PieChart(ViolationDB DB){
        this.DB = DB;
        createPieChart();
    }

    public void createPieChart(){
        this.removeAll();
        this.setLayout(new GridLayout());
        DefaultPieDataset pieDataset = new DefaultPieDataset();
        try{
            ResultSet rs = DB.getViolationCapacityInfo();
            while (rs.next() ) {
                String lotName = rs.getString( "lotOccured");
                System.out.print(lotName);
                //int lotTotal = DB.getViolationLotCount("LotK");
                pieDataset.setValue(
                        lotName,
                        10
                );
            }
        } catch (SQLException e){
            System.out.println("!");
        }

        //JFreeChart chart = ChartFactory.createPieChart("", pieDataset, false,false, false);
        JFreeChart chart2 = ChartFactory.createPieChart3D(null, pieDataset,true,true,false);
        ((PiePlot) chart2.getPlot()).setLabelGenerator(null);
        ChartPanel chartF = new ChartPanel(chart2);

        chartF.setSize(450,550);
        chartF.setVisible(true);

        this.add(chartF);
    }
}