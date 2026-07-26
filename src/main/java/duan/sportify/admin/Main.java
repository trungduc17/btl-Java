package duan.sportify.admin;

import duan.sportify.admin.views.MainDashboardView;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Auto update DB schema for phase 7 if not already done
        try (java.sql.Connection conn = duan.sportify.admin.utils.DBConnect.getConnection();
             java.sql.Statement stmt = conn.createStatement()) {
            try { stmt.executeUpdate("ALTER TABLE bookingdetails DROP COLUMN shiftid"); } catch(Exception ex) {}
            try { stmt.executeUpdate("ALTER TABLE bookingdetails ADD COLUMN timeslot VARCHAR(20) NOT NULL AFTER fieldid"); } catch(Exception ex) {}
        } catch (Exception e) {}
        
        try {
            // Set System L&F
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } 
        catch (UnsupportedLookAndFeelException | ClassNotFoundException | InstantiationException | IllegalAccessException e) {
            // handle exception
        }

        SwingUtilities.invokeLater(() -> {
            MainDashboardView dashboard = new MainDashboardView();
            dashboard.setVisible(true);
        });
    }
}
