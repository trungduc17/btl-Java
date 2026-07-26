package duan.sportify.admin.views;

import duan.sportify.admin.controllers.*;
import duan.sportify.admin.dao.*;
import javax.swing.*;
import java.awt.*;

public class MainDashboardView extends JFrame {

    private JPanel sidebarPanel;
    private JPanel contentPanel;
    private CardLayout cardLayout;

    private JButton btnDashboard;
    private JButton btnSportType;
    private JButton btnUser;
    private JButton btnField;
    private JButton btnBooking;
    private JButton btnStatistics;
    private JButton btnLogout;

    private DashboardController dashboardController;
    private FieldController fieldController;
    private BookingController bookingController;
    private StatisticsView statisticsView;

    public MainDashboardView() {
        setTitle("Sportify Admin Dashboard");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        initUI();
    }

    private void initUI() {
        // --- Sidebar ---
        sidebarPanel = new JPanel();
        sidebarPanel.setLayout(new GridLayout(7, 1, 10, 10));
        sidebarPanel.setPreferredSize(new Dimension(200, getHeight()));
        sidebarPanel.setBackground(new Color(44, 62, 80));
        sidebarPanel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        btnDashboard = createSidebarButton("Dashboard");
        btnSportType = createSidebarButton("QL Danh mục");
        btnUser = createSidebarButton("QL Người dùng");
        btnField = createSidebarButton("QL Sân bóng");
        btnBooking = createSidebarButton("QL Đặt sân");
        btnStatistics = createSidebarButton("Báo cáo Thống kê");
        btnLogout = createSidebarButton("Đăng xuất");

        sidebarPanel.add(btnDashboard);
        sidebarPanel.add(btnSportType);
        sidebarPanel.add(btnUser);
        sidebarPanel.add(btnField);
        sidebarPanel.add(btnBooking);
        sidebarPanel.add(btnStatistics);
        sidebarPanel.add(btnLogout);

        add(sidebarPanel, BorderLayout.WEST);

        // --- Main Content Area ---
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(Color.WHITE);

        // --- Khởi tạo Views ---
        DashboardView dashboardView = new DashboardView();
        SportTypeView sportTypeView = new SportTypeView();
        UserView userView = new UserView();
        FieldView fieldView = new FieldView();
        BookingView bookingView = new BookingView();
        statisticsView = new StatisticsView();

        // --- Khởi tạo DAOs ---
        DashboardDAO dashboardDAO = new DashboardDAO();
        SportTypeDAO sportTypeDAO = new SportTypeDAO();
        UserDAO userDAO = new UserDAO();
        FieldDAO fieldDAO = new FieldDAO();
        BookingDAO bookingDAO = new BookingDAO();
        BookingDetailDAO bookingDetailDAO = new BookingDetailDAO();

        // --- Khởi tạo Controllers (Kết nối View và DAO) ---
        dashboardController = new DashboardController(dashboardView, dashboardDAO);
        new SportTypeController(sportTypeView, sportTypeDAO);
        new UserController(userView, userDAO);
        fieldController = new FieldController(fieldView, fieldDAO, sportTypeDAO);
        bookingController = new BookingController(bookingView, bookingDAO, bookingDetailDAO, fieldDAO, sportTypeDAO);

        // --- Add panels ---
        contentPanel.add(dashboardView, "Dashboard");
        contentPanel.add(sportTypeView, "SportType");
        contentPanel.add(userView, "User");
        contentPanel.add(fieldView, "Field");
        contentPanel.add(bookingView, "Booking");
        contentPanel.add(statisticsView, "Statistics");

        add(contentPanel, BorderLayout.CENTER);

        // --- Event Listeners ---
        setupListeners();
    }

    private JButton createSidebarButton(String text) {
        JButton button = new JButton(text);
        button.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        button.setFocusPainted(false);
        button.setBackground(new Color(52, 73, 94));
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }

    private JPanel createDummyPanel(String text) {
        JPanel panel = new JPanel(new BorderLayout());
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 24));
        panel.add(label, BorderLayout.CENTER);
        return panel;
    }

    private void setupListeners() {
        btnDashboard.addActionListener(e -> {
            dashboardController.refreshData();
            cardLayout.show(contentPanel, "Dashboard");
        });
        btnSportType.addActionListener(e -> cardLayout.show(contentPanel, "SportType"));
        btnUser.addActionListener(e -> cardLayout.show(contentPanel, "User"));
        btnField.addActionListener(e -> {
            fieldController.refreshData();
            cardLayout.show(contentPanel, "Field");
        });
        btnBooking.addActionListener(e -> {
            bookingController.refreshData();
            cardLayout.show(contentPanel, "Booking");
        });
        btnStatistics.addActionListener(e -> {
            statisticsView.refreshData();
            cardLayout.show(contentPanel, "Statistics");
        });
        btnLogout.addActionListener(e -> System.exit(0));
    }

    public void addPanel(JPanel panel, String name) {
        contentPanel.add(panel, name);
    }
}
