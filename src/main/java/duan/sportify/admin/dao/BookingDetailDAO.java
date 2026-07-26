package duan.sportify.admin.dao;

import duan.sportify.admin.models.BookingDetail;
import duan.sportify.admin.utils.DBConnect;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookingDetailDAO {

    public List<BookingDetail> getByBookingId(int bookingId) {
        List<BookingDetail> list = new ArrayList<>();
        String sql = "SELECT * FROM bookingdetails WHERE bookingid = ?";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, bookingId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(extractBookingDetail(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean checkConflict(int fieldId, java.util.Date playDate, String timeSlot, int excludeBookingId) {
        String sql = "SELECT COUNT(*) FROM bookingdetails bd JOIN bookings b ON bd.bookingid = b.bookingid " +
                     "WHERE bd.fieldid = ? AND DATE(bd.playdate) = DATE(?) AND bd.timeslot = ? " +
                     "AND b.bookingstatus != 'Hủy đặt' AND bd.bookingid != ?";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, fieldId);
            ps.setDate(2, new java.sql.Date(playDate.getTime()));
            ps.setString(3, timeSlot);
            ps.setInt(4, excludeBookingId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean insert(BookingDetail entity) {
        String sql = "INSERT INTO bookingdetails(bookingid, playdate, fieldid, timeslot, price) VALUES(?, ?, ?, ?, ?)";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, entity.getBookingId());
            ps.setDate(2, new java.sql.Date(entity.getPlayDate().getTime()));
            ps.setInt(3, entity.getFieldId());
            ps.setString(4, entity.getTimeSlot());
            ps.setDouble(5, entity.getPrice());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean updateByBookingId(BookingDetail entity) {
        String sql = "UPDATE bookingdetails SET playdate=?, fieldid=?, timeslot=?, price=? WHERE bookingid=?";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDate(1, new java.sql.Date(entity.getPlayDate().getTime()));
            ps.setInt(2, entity.getFieldId());
            ps.setString(3, entity.getTimeSlot());
            ps.setDouble(4, entity.getPrice());
            ps.setInt(5, entity.getBookingId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean deleteByBookingId(int bookingId) {
        String sql = "DELETE FROM bookingdetails WHERE bookingid = ?";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, bookingId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    private BookingDetail extractBookingDetail(ResultSet rs) throws SQLException {
        return new BookingDetail(
                rs.getInt("bookingdetailid"),
                rs.getInt("bookingid"),
                rs.getString("timeslot"),
                rs.getDate("playdate"),
                rs.getInt("fieldid"),
                rs.getDouble("price")
        );
    }
}
