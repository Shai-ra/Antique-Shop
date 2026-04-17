package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Discount;

public class DiscountDAO {
    public Discount getDiscountByCode(String code) throws SQLException {
        String sql = "SELECT * FROM discounts WHERE code=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, code);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapDiscount(rs) : null;
            }
        }
    }

    public List<Discount> getAllDiscounts() throws SQLException {
        String sql = "SELECT * FROM discounts ORDER BY created_at DESC";
        List<Discount> discounts = new ArrayList<Discount>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                discounts.add(mapDiscount(rs));
            }
        }
        return discounts;
    }

    public void insertDiscount(Discount discount) throws SQLException {
        String sql = "INSERT INTO discounts (code,discount_type,discount_value,min_order_amount,max_uses,expires_at,is_active) "
                + "VALUES (?,?,?,?,?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            bindDiscount(ps, discount, false);
            ps.executeUpdate();
        }
    }

    public void updateDiscount(Discount discount) throws SQLException {
        String sql = "UPDATE discounts SET code=?, discount_type=?, discount_value=?, min_order_amount=?, "
                + "max_uses=?, expires_at=?, is_active=? WHERE discount_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            bindDiscount(ps, discount, true);
            ps.executeUpdate();
        }
    }

    private void bindDiscount(PreparedStatement ps, Discount discount, boolean update) throws SQLException {
        ps.setString(1, discount.getCode());
        ps.setString(2, discount.getDiscountType());
        ps.setDouble(3, discount.getDiscountValue());
        ps.setDouble(4, discount.getMinOrderAmount());
        if (discount.getMaxUses() == null) {
            ps.setNull(5, java.sql.Types.INTEGER);
        } else {
            ps.setInt(5, discount.getMaxUses());
        }
        ps.setTimestamp(6, discount.getExpiresAt());
        ps.setBoolean(7, discount.isActive());
        if (update) {
            ps.setInt(8, discount.getDiscountId());
        }
    }

    public void deleteDiscount(int id) throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("DELETE FROM discounts WHERE discount_id=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public void incrementUsesCount(int discountId) throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("UPDATE discounts SET uses_count=uses_count+1 WHERE discount_id=?")) {
            ps.setInt(1, discountId);
            ps.executeUpdate();
        }
    }

    private Discount mapDiscount(ResultSet rs) throws SQLException {
        Discount discount = new Discount();
        discount.setDiscountId(rs.getInt("discount_id"));
        discount.setCode(rs.getString("code"));
        discount.setDiscountType(rs.getString("discount_type"));
        discount.setDiscountValue(rs.getDouble("discount_value"));
        discount.setMinOrderAmount(rs.getDouble("min_order_amount"));
        int maxUses = rs.getInt("max_uses");
        discount.setMaxUses(rs.wasNull() ? null : Integer.valueOf(maxUses));
        discount.setUsesCount(rs.getInt("uses_count"));
        discount.setExpiresAt(rs.getTimestamp("expires_at"));
        discount.setActive(rs.getBoolean("is_active"));
        discount.setCreatedAt(rs.getTimestamp("created_at"));
        return discount;
    }
}
