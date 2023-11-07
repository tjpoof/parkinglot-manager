package src;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartFrame;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PiePlot;
import org.jfree.data.general.DefaultPieDataset;

import javax.swing.*;
import java.awt.*;

public class PieChart extends JPanel {
    public PieChart(LotDB DB){
        this.setLayout(new GridLayout());
        DefaultPieDataset pieDataset = new DefaultPieDataset();

        DB.getLotCapacityInfo();

        /**
        pieDataset.setValue("Lot K", new Integer(10) );
        pieDataset.setValue("Lot J", new Integer(20) );
        pieDataset.setValue("Lot H", new Integer(30) );
        pieDataset.setValue("Lot I", new Integer(10) );
        **/

        pieDataset.setValue("Total Capacity", new Integer(30) );
        JFreeChart chart = ChartFactory.createPieChart("", pieDataset, false,false, false);
        JFreeChart chart2 = ChartFactory.createPieChart3D("",pieDataset,true,false,false);
        ((PiePlot) chart2.getPlot()).setLabelGenerator(null);
        ChartPanel chartF = new ChartPanel(chart2);

        chartF.setSize(450,550);
        chartF.setVisible(true);

        this.add(chartF);
    }
}

