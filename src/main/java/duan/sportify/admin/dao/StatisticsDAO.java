package duan.sportify.admin.dao;

import duan.sportify.admin.utils.DBConnect;

import java.sql.*;
import java.util.LinkedHashMap;
import java.util.Map;

public class StatisticsDAO {

    public Map<String, Double> getRevenueByMonth() {
        Map<String, Double> data = new LinkedHashMap<>();
        // Khởi tạo 12 tháng với giá trị 0
        for (int i = 1; i <= 12; i++) {
            data.put("Tháng " + i, 0.0);
        }

        String sql = "SELECT MONTH(bookingdate) as month, SUM(bookingprice) as revenue " +
                     "FROM bookings " +
                     "WHERE bookingstatus = 'Hoàn thành' " +
                     "AND YEAR(bookingdate) = YEAR(CURRENT_DATE) " +
                     "GROUP BY MONTH(bookingdate)";
                     
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                int month = rs.getInt("month");
                double revenue = rs.getDouble("revenue");
                data.put("Tháng " + month, revenue);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return data;
    }
}
