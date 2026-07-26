package duan.sportify.admin.views;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.text.DecimalFormat;

public class DashboardView extends JPanel {

    private JLabel lblTodayBookings, lblActiveFields, lblTotalBookingsStats, lblTodayRevenue, lblMonthRevenue;
    private JLabel lblCompleted, lblDeposited, lblCanceled;

    private DecimalFormat currencyFormat = new DecimalFormat("###,###,### VNĐ");

    public DashboardView() {
        setLayout(new BorderLayout(20, 20));
        setBorder(new EmptyBorder(20, 20, 20, 20));
        setBackground(new Color(245, 245, 245));
        initUI();
    }

    private void initUI() {
        // --- TOP CARDS PANEL ---
        JPanel topCardsPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        topCardsPanel.setBackground(new Color(245, 245, 245));

        // Card 1
        JPanel card1 = createCard("Phiếu đặt sân trong ngày", new Color(76, 175, 80));
        lblTodayBookings = new JLabel("0", SwingConstants.CENTER);
        lblTodayBookings.setFont(new Font("Arial", Font.BOLD, 36));
        card1.add(lblTodayBookings, BorderLayout.CENTER);
        topCardsPanel.add(card1);

        // Card 2
        JPanel card2 = createCard("Sân đang hoạt động", new Color(33, 150, 243));
        lblActiveFields = new JLabel("0", SwingConstants.CENTER);
        lblActiveFields.setFont(new Font("Arial", Font.BOLD, 36));
        card2.add(lblActiveFields, BorderLayout.CENTER);
        topCardsPanel.add(card2);

        add(topCardsPanel, BorderLayout.NORTH);

        // --- BOTTOM CONTENT PANEL ---
        JPanel bottomContentPanel = new JPanel(new BorderLayout());
        bottomContentPanel.setBackground(new Color(245, 245, 245));

        // Left Section: Stats
        JPanel statsPanel = new JPanel(new BorderLayout(0, 15));
        statsPanel.setBackground(Color.WHITE);
        statsPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220)),
                new EmptyBorder(15, 15, 15, 15)));

        JLabel lblTitleStats = new JLabel("Thống kê lịch đặt sân trong ngày");
        lblTitleStats.setFont(new Font("Arial", Font.BOLD, 16));
        statsPanel.add(lblTitleStats, BorderLayout.NORTH);

        JPanel statsGrid = new JPanel(new GridLayout(1, 3, 10, 0));
        statsGrid.setBackground(Color.WHITE);
        
        JPanel pnlTotal = createStatBox("Tổng số lịch đặt sân", lblTotalBookingsStats = new JLabel("0", SwingConstants.CENTER));
        JPanel pnlRevToday = createStatBox("Doanh thu hôm nay", lblTodayRevenue = new JLabel("0 VNĐ", SwingConstants.CENTER));
        JPanel pnlRevMonth = createStatBox("Doanh thu tháng này", lblMonthRevenue = new JLabel("0 VNĐ", SwingConstants.CENTER));
        
        statsGrid.add(pnlTotal);
        statsGrid.add(pnlRevToday);
        statsGrid.add(pnlRevMonth);

        JPanel centerStats = new JPanel(new BorderLayout(0, 30));
        centerStats.setBackground(Color.WHITE);
        centerStats.add(statsGrid, BorderLayout.NORTH);

        JPanel statusList = new JPanel(new GridLayout(3, 1, 0, 20));
        statusList.setBackground(Color.WHITE);
        
        lblCompleted = new JLabel("Hoàn thành: 0");
        lblDeposited = new JLabel("Đã đặt cọc: 0");
        lblCanceled = new JLabel("Hủy đặt: 0");
        
        Font statusFont = new Font("Arial", Font.BOLD, 24);
        lblCompleted.setFont(statusFont);
        lblDeposited.setFont(statusFont);
        lblCanceled.setFont(statusFont);
        
        lblCompleted.setIcon(createDotIcon(new Color(76, 175, 80)));
        lblDeposited.setIcon(createDotIcon(new Color(255, 193, 7)));
        lblCanceled.setIcon(createDotIcon(new Color(244, 67, 54)));
        
        statusList.add(lblCompleted);
        statusList.add(lblDeposited);
        statusList.add(lblCanceled);

        centerStats.add(statusList, BorderLayout.CENTER);
        statsPanel.add(centerStats, BorderLayout.CENTER);
        
        bottomContentPanel.add(statsPanel, BorderLayout.CENTER);
        add(bottomContentPanel, BorderLayout.CENTER);
    }

    private JPanel createCard(String title, Color iconColor) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220)),
                new EmptyBorder(20, 20, 20, 20)));

        JPanel iconPanel = new JPanel();
        iconPanel.setBackground(iconColor);
        iconPanel.setPreferredSize(new Dimension(50, 50));
        iconPanel.setBorder(new EmptyBorder(10, 10, 10, 10)); // simple circle mockup in swing is hard, use rect
        
        JLabel lblIcon = new JLabel("★", SwingConstants.CENTER);
        lblIcon.setForeground(Color.WHITE);
        lblIcon.setFont(new Font("Arial", Font.BOLD, 24));
        iconPanel.add(lblIcon);

        card.add(iconPanel, BorderLayout.WEST);
        
        JLabel lblTitle = new JLabel(title, SwingConstants.CENTER);
        lblTitle.setForeground(Color.GRAY);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
        card.add(lblTitle, BorderLayout.SOUTH);

        return card;
    }

    private JPanel createStatBox(String title, JLabel valueLabel) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(250, 250, 250));
        panel.setBorder(BorderFactory.createLineBorder(new Color(230, 230, 230)));
        
        JLabel lblTitle = new JLabel(title, SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.PLAIN, 11));
        lblTitle.setForeground(Color.GRAY);
        panel.add(lblTitle, BorderLayout.NORTH);
        
        valueLabel.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(valueLabel, BorderLayout.CENTER);
        
        return panel;
    }

    private Icon createDotIcon(Color color) {
        return new Icon() {
            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(color);
                g2.fillOval(x, y + 2, 10, 10);
                g2.dispose();
            }
            @Override
            public int getIconWidth() { return 25; }
            @Override
            public int getIconHeight() { return 25; }
        };
    }

    public void updateData(int todayBookings, int activeFields, double todayRev, double monthRev, int completed, int deposited, int canceled) {
        lblTodayBookings.setText(String.valueOf(todayBookings));
        lblActiveFields.setText(String.valueOf(activeFields));
        lblTotalBookingsStats.setText(String.valueOf(todayBookings));
        lblTodayRevenue.setText(currencyFormat.format(todayRev));
        lblMonthRevenue.setText(currencyFormat.format(monthRev));

        lblCompleted.setText("Hoàn thành: " + completed);
        lblDeposited.setText("Đã đặt cọc: " + deposited);
        lblCanceled.setText("Hủy đặt: " + canceled);
    }
}
