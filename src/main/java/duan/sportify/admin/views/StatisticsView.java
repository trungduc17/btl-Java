package duan.sportify.admin.views;

import duan.sportify.admin.dao.StatisticsDAO;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.axis.NumberAxis;
import org.jfree.data.category.DefaultCategoryDataset;

import javax.swing.*;
import java.awt.*;
import java.util.Map;

public class StatisticsView extends JPanel {

    private StatisticsDAO dao;

    private DefaultCategoryDataset dataset;
    private JLabel lblTotal;

    public StatisticsView() {
        dao = new StatisticsDAO();
        dataset = new DefaultCategoryDataset();
        setLayout(new BorderLayout());
        initUI();
        refreshData();
    }

    public void refreshData() {
        // Lấy dữ liệu
        Map<String, Double> data = dao.getRevenueByMonth();
        
        // Tính tổng doanh thu
        double totalRevenue = 0;
        for (Double val : data.values()) {
            totalRevenue += val;
        }

        // Tạo Dataset cho biểu đồ
        dataset.clear();
        for (Map.Entry<String, Double> entry : data.entrySet()) {
            dataset.addValue(entry.getValue(), "Doanh thu (VNĐ)", entry.getKey());
        }

        lblTotal.setText("Tổng doanh thu năm nay: " + String.format("%,.0f VNĐ", totalRevenue));
    }

    private void initUI() {

        // Tạo biểu đồ
        JFreeChart barChart = ChartFactory.createBarChart(
                "BIỂU ĐỒ DOANH THU THEO THÁNG (NĂM HIỆN TẠI)",
                "Tháng",
                "Doanh thu (VNĐ)",
                dataset,
                PlotOrientation.VERTICAL,
                true, true, false);

        // Fix Y-axis scaling for 0 values
        CategoryPlot plot = barChart.getCategoryPlot();
        NumberAxis rangeAxis = (NumberAxis) plot.getRangeAxis();
        rangeAxis.setStandardTickUnits(NumberAxis.createIntegerTickUnits());
        rangeAxis.setLowerBound(0.0);

        ChartPanel chartPanel = new ChartPanel(barChart);
        chartPanel.setPreferredSize(new Dimension(800, 500));
        add(chartPanel, BorderLayout.CENTER);

        // Hiển thị tổng doanh thu ở dưới
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        lblTotal = new JLabel("Tổng doanh thu năm nay: 0 VNĐ");
        lblTotal.setFont(new Font("Arial", Font.BOLD, 18));
        lblTotal.setForeground(Color.RED);
        bottomPanel.add(lblTotal);
        
        add(bottomPanel, BorderLayout.SOUTH);
    }
}
