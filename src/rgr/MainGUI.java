package rgr;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.xy.XYSeries;
import org.jfree.data.xy.XYSeriesCollection;

import javax.swing.*;
import java.awt.*;

public class MainGUI extends JFrame {
    private JTextField paramField;
    private XYSeries funcSeries;
    private XYSeries derivSeries;

    public MainGUI() {
        setTitle("РГР №1 - Аналіз функцій (KI-21)");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Верхня панель з параметром
        JPanel topPanel = new JPanel();
        topPanel.add(new JLabel("Параметр 'a':"));
        paramField = new JTextField("1.0", 5);
        topPanel.add(paramField);

        JButton plotBtn = new JButton("Побудувати графіки");
        plotBtn.addActionListener(e -> updateCharts());
        topPanel.add(plotBtn);

        add(topPanel, BorderLayout.NORTH);

        // Графіки
        funcSeries = new XYSeries("f(x) = exp(-a*x^2)*sin(x)");
        derivSeries = new XYSeries("f'(x) - Чисельна похідна");

        XYSeriesCollection dataset = new XYSeriesCollection();
        dataset.addSeries(funcSeries);
        dataset.addSeries(derivSeries);

        JFreeChart chart = ChartFactory.createXYLineChart(
                "Аналітична функція та її похідна",
                "x", "y",
                dataset,
                PlotOrientation.VERTICAL,
                true, true, false
        );
        chart.getPlot().setBackgroundPaint(Color.WHITE);

        add(new ChartPanel(chart), BorderLayout.CENTER);
    }

    private void updateCharts() {
        funcSeries.clear();
        derivSeries.clear();

        try {
            double a = Double.parseDouble(paramField.getText());
            AnalyticalFunction func = new AnalyticalFunction(a);
            Derivative derivative = new Derivative(func, 1.0e-5);

            double start = 1.5;
            double end = 6.5;
            double step = 0.05;

            for (double x = start; x <= end; x += step) {
                funcSeries.add(x, func.evalf(x));
                derivSeries.add(x, derivative.evalf(x));
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Некоректне значення параметра 'a'", "Помилка", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainGUI window = new MainGUI();
            window.setLocationRelativeTo(null);
            window.setVisible(true);
        });
    }
}