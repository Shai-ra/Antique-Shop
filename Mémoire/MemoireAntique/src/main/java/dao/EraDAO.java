package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Era;

public class EraDAO {
    public List<Era> getAllEras() throws SQLException {
        String sql = "SELECT * FROM eras ORDER BY name";
        List<Era> eras = new ArrayList<Era>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                eras.add(mapEra(rs));
            }
        }
        return eras;
    }

    public Era getEraById(int id) throws SQLException {
        String sql = "SELECT * FROM eras WHERE era_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapEra(rs) : null;
            }
        }
    }

    public void insertEra(Era era) throws SQLException {
        String sql = "INSERT INTO eras (name,period,description) VALUES (?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, era.getName());
            ps.setString(2, era.getPeriod());
            ps.setString(3, era.getDescription());
            ps.executeUpdate();
        }
    }

    public void updateEra(Era era) throws SQLException {
        String sql = "UPDATE eras SET name=?, period=?, description=? WHERE era_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, era.getName());
            ps.setString(2, era.getPeriod());
            ps.setString(3, era.getDescription());
            ps.setInt(4, era.getEraId());
            ps.executeUpdate();
        }
    }

    public void deleteEra(int id) throws SQLException {
        String sql = "DELETE FROM eras WHERE era_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    private Era mapEra(ResultSet rs) throws SQLException {
        Era era = new Era();
        era.setEraId(rs.getInt("era_id"));
        era.setName(rs.getString("name"));
        era.setPeriod(rs.getString("period"));
        era.setDescription(rs.getString("description"));
        era.setCreatedAt(rs.getTimestamp("created_at"));
        return era;
    }
}
