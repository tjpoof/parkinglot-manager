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
    private LotDB DB;
    public PieChart(LotDB DB){
        this.DB = DB;
        createPieChart();
    }

    public void createPieChart(){
        this.removeAll();
        this.setLayout(new GridLayout());
        DefaultPieDataset pieDataset = new DefaultPieDataset();

        try{
            ResultSet rs = DB.getLotCapacityInfo();
            while (rs.next() ) {
                pieDataset.setValue(
                        rs.getString( "lotName"),
                        rs.getInt( "totalCapacity")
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

