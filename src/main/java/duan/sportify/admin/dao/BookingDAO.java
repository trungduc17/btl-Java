package duan.sportify.admin.dao;

import duan.sportify.admin.models.Booking;
import duan.sportify.admin.utils.DBConnect;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookingDAO {

    public List<Booking> getAll() {
        List<Booking> list = new ArrayList<>();
        String sql = "SELECT * FROM bookings ORDER BY bookingdate DESC";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(extractBooking(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<Booking> searchByUsernameOrPhone(String keyword) {
        return filter(keyword, "Tất cả", "");
    }

    public List<Booking> filter(String keyword, String status, String date) {
        List<Booking> list = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT * FROM bookings WHERE (username LIKE ? OR phone LIKE ?) ");
        
        if (!"Tất cả".equals(status) && status != null && !status.isEmpty()) {
            sql.append(" AND bookingstatus = ? ");
        }
        if (date != null && !date.trim().isEmpty()) {
            sql.append(" AND DATE_FORMAT(bookingdate, '%d/%m/%Y') = ? ");
        }
        sql.append(" ORDER BY bookingdate DESC");

        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {
             
            int index = 1;
            ps.setString(index++, "%" + keyword + "%");
            ps.setString(index++, "%" + keyword + "%");
            
            if (!"Tất cả".equals(status) && status != null && !status.isEmpty()) {
                ps.setString(index++, status);
            }
            if (date != null && !date.trim().isEmpty()) {
                ps.setString(index++, date.trim());
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(extractBooking(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean updateStatus(int bookingId, String status) {
        String sql = "UPDATE bookings SET bookingstatus = ? WHERE bookingid = ?";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, bookingId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean delete(int bookingId) {
        String sql = "DELETE FROM bookings WHERE bookingid = ?";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, bookingId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public int insert(Booking entity) {
        String sql = "INSERT INTO bookings(username, bookingdate, bookingprice, phone, note, bookingstatus) VALUES(?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, entity.getUsername());
            ps.setTimestamp(2, new Timestamp(entity.getBookingDate().getTime()));
            ps.setDouble(3, entity.getBookingPrice());
            ps.setString(4, entity.getPhone());
            ps.setString(5, entity.getNote());
            ps.setString(6, entity.getBookingStatus());
            
            if (ps.executeUpdate() > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        return rs.getInt(1);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    public boolean update(Booking entity) {
        String sql = "UPDATE bookings SET username=?, bookingdate=?, bookingprice=?, phone=?, note=?, bookingstatus=? WHERE bookingid=?";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, entity.getUsername());
            ps.setTimestamp(2, new Timestamp(entity.getBookingDate().getTime()));
            ps.setDouble(3, entity.getBookingPrice());
            ps.setString(4, entity.getPhone());
            ps.setString(5, entity.getNote());
            ps.setString(6, entity.getBookingStatus());
            ps.setInt(7, entity.getBookingId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    private Booking extractBooking(ResultSet rs) throws SQLException {
        return new Booking(
                rs.getInt("bookingid"),
                rs.getString("username"),
                rs.getTimestamp("bookingdate"),
                rs.getDouble("bookingprice"),
                rs.getString("phone"),
                rs.getString("note"),
                rs.getString("bookingstatus")
        );
    }
}
