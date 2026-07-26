package duan.sportify.admin.dao;

import duan.sportify.admin.models.Field;
import duan.sportify.admin.utils.DBConnect;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FieldDAO {

    public List<Field> getAll() {
        List<Field> list = new ArrayList<>();
        String sql = "SELECT * FROM field";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(extractField(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<Field> searchByName(String name) {
        return filter(name, "Tất cả", null);
    }

    public List<Field> filter(String keyword, String sportTypeId, Boolean status) {
        List<Field> list = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT * FROM field WHERE namefield LIKE ? ");
        
        if (!"Tất cả".equals(sportTypeId) && sportTypeId != null && !sportTypeId.isEmpty()) {
            sql.append(" AND sporttypeid = ? ");
        }
        if (status != null) {
            sql.append(" AND status = ? ");
        }

        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {
             
            int index = 1;
            ps.setString(index++, "%" + keyword + "%");
            
            if (!"Tất cả".equals(sportTypeId) && sportTypeId != null && !sportTypeId.isEmpty()) {
                ps.setString(index++, sportTypeId);
            }
            if (status != null) {
                ps.setBoolean(index++, status);
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(extractField(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean insert(Field entity) {
        String sql = "INSERT INTO field(sporttypeid, namefield, descriptionfield, price, image, address, status) VALUES(?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            setParams(ps, entity);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean update(Field entity) {
        String sql = "UPDATE field SET sporttypeid=?, namefield=?, descriptionfield=?, price=?, image=?, address=?, status=? WHERE fieldid=?";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            setParams(ps, entity);
            ps.setInt(8, entity.getFieldId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM field WHERE fieldid = ?";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    private Field extractField(ResultSet rs) throws SQLException {
        return new Field(
                rs.getInt("fieldid"),
                rs.getString("sporttypeid"),
                rs.getString("namefield"),
                rs.getString("descriptionfield"),
                rs.getDouble("price"),
                rs.getString("image"),
                rs.getString("address"),
                rs.getBoolean("status")
        );
    }
    
    private void setParams(PreparedStatement ps, Field entity) throws SQLException {
        ps.setString(1, entity.getSportTypeId());
        ps.setString(2, entity.getNameField());
        ps.setString(3, entity.getDescriptionField());
        ps.setDouble(4, entity.getPrice());
        ps.setString(5, entity.getImage());
        ps.setString(6, entity.getAddress());
        ps.setBoolean(7, entity.isStatus());
    }
}
