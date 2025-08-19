import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.SpiderWebPlot;
import org.jfree.data.category.DefaultCategoryDataset;

import javax.swing.JFrame;

public class RadarChartExample extends JFrame {

    public RadarChartExample() {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        // Simulando nota de um aluno em diferentes critérios
        dataset.addValue(7, "Aluno", "Clareza");
        dataset.addValue(8.5, "Aluno", "Coerência");
        dataset.addValue(6, "Aluno", "Ortografia");
        dataset.addValue(9, "Aluno", "Argumentação");
        dataset.addValue(7.5, "Aluno", "Originalidade");

        SpiderWebPlot plot = new SpiderWebPlot(dataset);
        JFreeChart chart = new JFreeChart("Desempenho por Critério", JFreeChart.DEFAULT_TITLE_FONT, plot, true);

        ChartPanel chartPanel = new ChartPanel(chart);
        setContentPane(chartPanel);
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        new RadarChartExample().setVisible(true);
    }
}
