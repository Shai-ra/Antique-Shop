package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Penalty;

public class PenaltyDAO {
    public void insertPenalty(Penalty penalty) throws SQLException {
        String sql = "INSERT INTO penalties (user_id,order_id,reason,amount,status) VALUES (?,?,?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, penalty.getUserId());
            if (penalty.getOrderId() == null) {
                ps.setNull(2, java.sql.Types.INTEGER);
            } else {
                ps.setInt(2, penalty.getOrderId());
            }
            ps.setString(3, penalty.getReason());
            ps.setDouble(4, penalty.getAmount());
            ps.setString(5, penalty.getStatus() == null ? "unpaid" : penalty.getStatus());
            ps.executeUpdate();
        }
    }

    public List<Penalty> getAllPenalties() throws SQLException {
        String sql = "SELECT p.*, u.full_name FROM penalties p JOIN users u ON p.user_id=u.user_id ORDER BY p.issued_at DESC";
        List<Penalty> penalties = new ArrayList<Penalty>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                penalties.add(mapPenalty(rs));
            }
        }
        return penalties;
    }

    public List<Penalty> getPenaltiesByUser(int userId) throws SQLException {
        String sql = "SELECT p.*, u.full_name FROM penalties p JOIN users u ON p.user_id=u.user_id WHERE p.user_id=? ORDER BY p.issued_at DESC";
        List<Penalty> penalties = new ArrayList<Penalty>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    penalties.add(mapPenalty(rs));
                }
            }
        }
        return penalties;
    }

    public void updateStatus(int penaltyId, String status) throws SQLException {
        String sql = "UPDATE penalties SET status=?, resolved_at=CASE WHEN ? IN ('paid','waived') THEN NOW() ELSE NULL END WHERE penalty_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setString(2, status);
            ps.setInt(3, penaltyId);
            ps.executeUpdate();
        }
    }

    public double getOutstandingTotal() throws SQLException {
        String sql = "SELECT COALESCE(SUM(amount),0) FROM penalties WHERE status='unpaid'";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            return rs.next() ? rs.getDouble(1) : 0.0;
        }
    }

    private Penalty mapPenalty(ResultSet rs) throws SQLException {
        Penalty penalty = new Penalty();
        penalty.setPenaltyId(rs.getInt("penalty_id"));
        penalty.setUserId(rs.getInt("user_id"));
        int orderId = rs.getInt("order_id");
        penalty.setOrderId(rs.wasNull() ? null : Integer.valueOf(orderId));
        penalty.setCustomerName(rs.getString("full_name"));
        penalty.setReason(rs.getString("reason"));
        penalty.setAmount(rs.getDouble("amount"));
        penalty.setStatus(rs.getString("status"));
        penalty.setIssuedAt(rs.getTimestamp("issued_at"));
        penalty.setResolvedAt(rs.getTimestamp("resolved_at"));
        return penalty;
    }
}
