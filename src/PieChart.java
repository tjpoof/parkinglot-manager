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
import java.util.ArrayList;
import java.util.List;

public class PieChart extends JPanel {
    private ViolationDB DB;
    private static String pieString;
    public PieChart(ViolationDB DB){
        this.DB = DB;
        createPieChart();
    }

    public void createPieChart(){
        this.removeAll();
        this.setLayout(new GridLayout());
        DefaultPieDataset pieDataset = new DefaultPieDataset();
        List<String> lotNames ;
        pieString ="";
        try{

           lotNames = DB.getLotNamesForVio();

                for (int i =0 ; i< lotNames.size(); i++) {

                    String name = lotNames.get(i);

                int lotTotal = DB.getViolationLotCountRemak(name);
                    pieString = pieString + name + ": " + lotTotal + " Violations\n"; //displays below the pie chart

                            pieDataset.setValue(
                        name,
                        lotTotal
                );
            }
        } catch (SQLException e){
            System.out.println("issue in pie chart!");
        }

        //JFreeChart chart = ChartFactory.createPieChart("", pieDataset, false,false, false);
        JFreeChart chart2 = ChartFactory.createPieChart3D(null, pieDataset,true,true,false);
        ((PiePlot) chart2.getPlot()).setLabelGenerator(null);
        ChartPanel chartF = new ChartPanel(chart2);

        chartF.setSize(450,550);
        chartF.setVisible(true);

        this.add(chartF);
    }
    public static String getPieString(){

        return pieString;
    }
}