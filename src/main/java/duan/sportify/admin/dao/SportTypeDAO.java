package duan.sportify.admin.dao;

import duan.sportify.admin.models.SportType;
import duan.sportify.admin.utils.DBConnect;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SportTypeDAO {

    public List<SportType> getAll() {
        List<SportType> list = new ArrayList<>();
        String sql = "SELECT * FROM sporttype";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new SportType(rs.getString("sporttypeid"), rs.getString("categoryname")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<SportType> searchByName(String name) {
        List<SportType> list = new ArrayList<>();
        String sql = "SELECT * FROM sporttype WHERE categoryname LIKE ?";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + name + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new SportType(rs.getString("sporttypeid"), rs.getString("categoryname")));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean insert(SportType entity) {
        String sql = "INSERT INTO sporttype(sporttypeid, categoryname) VALUES(?, ?)";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, entity.getSportTypeId());
            ps.setString(2, entity.getCategoryName());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean update(SportType entity) {
        String sql = "UPDATE sporttype SET categoryname = ? WHERE sporttypeid = ?";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, entity.getCategoryName());
            ps.setString(2, entity.getSportTypeId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean delete(String id) {
        String sql = "DELETE FROM sporttype WHERE sporttypeid = ?";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
