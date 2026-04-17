package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Wishlist;

public class WishlistDAO {
    public void addToWishlist(int userId, int itemId) throws SQLException {
        String sql = "INSERT IGNORE INTO wishlist (user_id,item_id) VALUES (?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setInt(2, itemId);
            ps.executeUpdate();
        }
    }

    public void removeFromWishlist(int userId, int itemId) throws SQLException {
        String sql = "DELETE FROM wishlist WHERE user_id=? AND item_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setInt(2, itemId);
            ps.executeUpdate();
        }
    }

    public boolean isInWishlist(int userId, int itemId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM wishlist WHERE user_id=? AND item_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setInt(2, itemId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        }
    }

    public int getWishlistCount(int userId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM wishlist WHERE user_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        }
    }

    public List<Wishlist> getWishlistByUser(int userId) throws SQLException {
        String sql = "SELECT w.*, i.name, i.price, i.stock_qty, "
                + "(SELECT image_url FROM item_images WHERE item_id=i.item_id AND is_primary=1 LIMIT 1) AS image_url "
                + "FROM wishlist w JOIN items i ON w.item_id=i.item_id WHERE w.user_id=? ORDER BY w.added_at DESC";
        List<Wishlist> list = new ArrayList<Wishlist>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Wishlist wish = new Wishlist();
                    wish.setWishlistId(rs.getInt("wishlist_id"));
                    wish.setUserId(rs.getInt("user_id"));
                    wish.setItemId(rs.getInt("item_id"));
                    wish.setAddedAt(rs.getTimestamp("added_at"));
                    wish.setItemName(rs.getString("name"));
                    wish.setPrice(rs.getDouble("price"));
                    wish.setImageUrl(rs.getString("image_url"));
                    wish.setInStock(rs.getInt("stock_qty") > 0);
                    list.add(wish);
                }
            }
        }
        return list;
    }
}
