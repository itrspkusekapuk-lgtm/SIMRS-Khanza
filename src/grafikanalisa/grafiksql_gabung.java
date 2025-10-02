/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package grafikanalisa;

/**
 *
 * @author Via
 */
/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */


import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;

import javax.swing.JPanel;
import java.awt.Dimension;
import java.awt.Toolkit;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.ImageIcon;
import javax.swing.JDialog;
import static javax.swing.WindowConstants.DISPOSE_ON_CLOSE;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.axis.CategoryAxis;
import org.jfree.chart.axis.CategoryLabelPositions;
import org.jfree.chart.axis.NumberAxis;
import org.jfree.chart.labels.StandardCategoryToolTipGenerator;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.CombinedDomainCategoryPlot;
import org.jfree.chart.renderer.category.BarRenderer;
import org.jfree.chart.renderer.category.LineAndShapeRenderer;
import org.jfree.data.category.CategoryDataset;
import org.jfree.data.category.DefaultCategoryDataset;


/**
 *
 * @author Via
 */
public class grafiksql_gabung extends JDialog {
      sekuel Sequel = new sekuel();
      validasi Valid = new validasi();
      public grafiksql_gabung(String title,String query1,String query2,String Kolom1, String Kolom2) {
        // super(title);
         setTitle(title);
         JPanel chartPanel = createDemoPanel(query1,query2,Kolom1,Kolom2);
         
         chartPanel.setSize(screen.width,screen.height);
         setContentPane(chartPanel);       
         
         //setSize(screen.width,screen.height);
         setModal(true);
         //setUndecorated(true);
         //setIconImage(new ImageIcon(super.getClass().getResource(pp"/picture/addressbook-edit24.png")).getImage());
         pack();
         setDefaultCloseOperation(DISPOSE_ON_CLOSE);
      }
      Dimension screen=Toolkit.getDefaultToolkit().getScreenSize();
        /**
           * Creates a dataset.
           *
           * @return A dataset.
           */

    public static CategoryDataset createDataset1(String query1,String kolom1) { //data grafik nilai K dan D

          DefaultCategoryDataset result = new DefaultCategoryDataset();
          String series1 = kolom1;
         

            try {
                Statement stat = koneksiDB.condb().createStatement();
                ResultSet rs = stat.executeQuery(query1);
                while (rs.next()) {
                    String tksbr=rs.getString(2)+" - "+rs.getString(3);
                    double field1=rs.getDouble(4);
                    double field2=rs.getDouble(4);

                    //result.addValue(field1, series1,tksbr);
                    result.addValue(field1, series1,tksbr);
                }
            } catch (SQLException e) {
                System.out.println("Notifikasi : " + e);
            }
            return result;
    }
     
    public static CategoryDataset createDataset2(String query2,String kolom2,String kolom1) { //data grafik nilai K dan D

          DefaultCategoryDataset result = new DefaultCategoryDataset();
          String series2 = kolom2;
          String series1 = kolom1;
            try {
                Statement stat = koneksiDB.condb().createStatement();

                ResultSet rs2 = stat.executeQuery(query2);
                while (rs2.next()) {
                   String tksbr=rs2.getString(2)+" - "+rs2.getString(3);
                    double field1=rs2.getDouble(4);
                    double field2=rs2.getDouble(4);

                    //result.addValue(field1, series1,tksbr);
                    result.addValue(field2, series1,tksbr);
                }
            } catch (SQLException e) {
                System.out.println("Notifikasi : " + e);
            }
            return result;
    }

       /**
          * Creates a dataset.
          *
          * @return A dataset.
          */

         /**
          * Creates a chart.
          *
          * @return A chart.
          */
         private static JFreeChart createChart(String query1,String query2,String kolom1,String kolom2) {

             CategoryDataset dataset1 = createDataset1(query1,kolom1);
             NumberAxis rangeAxis1 = new NumberAxis("Nilai Nadi");
             rangeAxis1.setRangeWithMargins(35,180);
             LineAndShapeRenderer renderer1 = new LineAndShapeRenderer();
             //renderer1.setSeriesToolTipGenerator(0,new ());
             
             renderer1.setSeriesPaint(0, Color.RED);
             renderer1.setSeriesStroke(0, new BasicStroke(2.0f));
             CategoryPlot subplot1 = new CategoryPlot(dataset1, null, rangeAxis1,renderer1);
             subplot1.setDomainGridlinesVisible(true);
             
             
             CategoryDataset dataset2 = createDataset2(query2,kolom2,kolom1);
             NumberAxis rangeAxis2 = new NumberAxis("Nilai Suhu");
             rangeAxis2.setRangeWithMargins(35,42);
             LineAndShapeRenderer renderer2 = new LineAndShapeRenderer();
             renderer2.setBaseToolTipGenerator(new StandardCategoryToolTipGenerator());
             
             renderer2.setSeriesPaint(0, Color.BLUE);
             renderer2.setSeriesStroke(0, new BasicStroke(2.0f));
             CategoryPlot subplot2 = new CategoryPlot(dataset2, null, rangeAxis2,renderer2);
             subplot2.setDomainGridlinesVisible(true);
             
             CategoryAxis domainAxis = new CategoryAxis("");
             domainAxis.setCategoryLabelPositions(CategoryLabelPositions.UP_45);
             CombinedDomainCategoryPlot plot = new CombinedDomainCategoryPlot(domainAxis);
             
             plot.add(subplot1,2 );
             plot.add(subplot2,1 );
             


             JFreeChart result = new JFreeChart(
                     "",
                     new Font("SansSerif", Font.PLAIN,3 ), plot, true);
             return result;

         }

         /**
          * Creates a panel for the demo (used by SuperDemo.java).
          *
          * @return A panel.
          */

         public static JPanel createDemoPanel(String query1,String query2,String kolom1,String kolom2) {
             JFreeChart chart = createChart(query1,query2,kolom1,kolom2);
             return new ChartPanel(chart);
         }

         /**
          * Starting point for the demonstration application.
          *
          * @param args  ignored.
          */

//        public static void main(String args[]){
//            //        String title = "test Combined Category Plot Demo 1";
//        cocografik demo = new cocografik("aali");
//        JFrame v = new JFrame(title);
//        v.add(demo);
//        v.setBackground(Color.BLUE);
//        v.setSize(new Dimension(1200, 700));
//        v.setDefaultCloseOperation(v.EXIT_ON_CLOSE);
//        v.setVisible(true);
//        }
//           public static void main(String[] args) {
//             String title = "Combined Category Plot Demo ";
//             CombinedCategoryPlotDemo1 demo = new CombinedCategoryPlotDemo1(title);
//             demo.pack();
////             RefineryUtilities.centerFrameOnScreen(demo);
//             demo.setVisible(true);
//
//         }
}

