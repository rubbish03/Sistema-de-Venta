package Reportes;

import Modelo.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.general.DefaultPieDataset;

public class Grafico {

    public void Graficar(JPanel panel) {
        Connection con;
        Conexion cn = new Conexion();
        PreparedStatement ps;
        ResultSet rs;

        try {
            con = cn.getConnection();
            ps = con.prepareStatement("SELECT nombre, stock FROM productos"); 
            rs = ps.executeQuery();

            DefaultPieDataset dataset = new DefaultPieDataset();

            while (rs.next()) {
                dataset.setValue(rs.getString("nombre"), rs.getInt("stock"));
            }

            JFreeChart chart = ChartFactory.createPieChart(
                "Productos en Inventario",  // título
                dataset,                    // dataset
                true,                       // leyenda
                true,                       // tooltips
                false                       // URLs
            );

            ChartPanel chartPanel = new ChartPanel(chart);
            chartPanel.setMouseWheelEnabled(true);
            chartPanel.setPreferredSize(panel.getSize());

            panel.removeAll();
            panel.setLayout(new java.awt.BorderLayout());
            panel.add(chartPanel, java.awt.BorderLayout.CENTER);
            panel.validate();

        } catch (SQLException e) {
            System.out.println("Error al generar gráfico: " + e.toString());
        }
    }
}
