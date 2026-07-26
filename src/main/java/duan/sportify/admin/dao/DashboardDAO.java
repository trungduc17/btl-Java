package duan.sportify.admin.dao;

import duan.sportify.admin.utils.DBConnect;

import java.sql.*;

public class DashboardDAO {

    public int getTodayBookingsCount() {
        String sql = "SELECT COUNT(*) FROM bookings WHERE DATE(bookingdate) = CURDATE()";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    public int getActiveFieldsCount() {
        String sql = "SELECT COUNT(*) FROM field WHERE status = 1";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    public double getTodayRevenue() {
        String sql = "SELECT SUM(bookingprice) FROM bookings WHERE DATE(bookingdate) = CURDATE() AND (bookingstatus = 'Hoàn thành' OR bookingstatus = 'Đã đặt cọc')";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) return rs.getDouble(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    public double getThisMonthRevenue() {
        String sql = "SELECT SUM(bookingprice) FROM bookings WHERE MONTH(bookingdate) = MONTH(CURDATE()) AND YEAR(bookingdate) = YEAR(CURDATE()) AND (bookingstatus = 'Hoàn thành' OR bookingstatus = 'Đã đặt cọc')";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) return rs.getDouble(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    public int getTodayStatusCount(String status) {
        String sql = "SELECT COUNT(*) FROM bookings WHERE DATE(bookingdate) = CURDATE() AND bookingstatus = ?";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
}
