package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import model.CartItem;

public class CartDAO {
    public int getOrCreateCart(int userId) throws SQLException {
        String selectSql = "SELECT cart_id FROM cart WHERE user_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement select = con.prepareStatement(selectSql)) {
            select.setInt(1, userId);
            try (ResultSet rs = select.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
            try (PreparedStatement insert = con.prepareStatement(
                    "INSERT INTO cart (user_id) VALUES (?)", Statement.RETURN_GENERATED_KEYS)) {
                insert.setInt(1, userId);
                insert.executeUpdate();
                try (ResultSet keys = insert.getGeneratedKeys()) {
                    return keys.next() ? keys.getInt(1) : 0;
                }
            }
        }
    }

    public List<CartItem> getCartItems(int userId) throws SQLException {
        String sql = "SELECT ci.*, i.name, i.price AS current_price, i.stock_qty, i.condition_grade, "
                + "(SELECT image_url FROM item_images WHERE item_id=i.item_id AND is_primary=1 LIMIT 1) AS image_url "
                + "FROM cart c JOIN cart_items ci ON c.cart_id=ci.cart_id "
                + "JOIN items i ON ci.item_id=i.item_id WHERE c.user_id=? ORDER BY ci.cart_item_id DESC";
        List<CartItem> items = new ArrayList<CartItem>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    CartItem item = new CartItem();
                    item.setCartItemId(rs.getInt("cart_item_id"));
                    item.setCartId(rs.getInt("cart_id"));
                    item.setItemId(rs.getInt("item_id"));
                    item.setQuantity(rs.getInt("quantity"));
                    item.setPriceAtAdd(rs.getDouble("price_at_add"));
                    item.setItemName(rs.getString("name"));
                    item.setImageUrl(rs.getString("image_url"));
                    item.setCurrentPrice(rs.getDouble("current_price"));
                    item.setStockQty(rs.getInt("stock_qty"));
                    item.setConditionGrade(rs.getString("condition_grade"));
                    items.add(item);
                }
            }
        }
        return items;
    }

    public void addToCart(int cartId, int itemId, double price) throws SQLException {
        String sql = "INSERT INTO cart_items (cart_id,item_id,quantity,price_at_add) VALUES (?,?,1,?) "
                + "ON DUPLICATE KEY UPDATE quantity=quantity+1, price_at_add=VALUES(price_at_add)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, cartId);
            ps.setInt(2, itemId);
            ps.setDouble(3, price);
            ps.executeUpdate();
        }
    }

    public void updateQuantity(int cartId, int itemId, int quantity) throws SQLException {
        String sql = "UPDATE cart_items SET quantity=? WHERE cart_id=? AND item_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, quantity);
            ps.setInt(2, cartId);
            ps.setInt(3, itemId);
            ps.executeUpdate();
        }
    }

    public void removeFromCart(int cartId, int itemId) throws SQLException {
        String sql = "DELETE FROM cart_items WHERE cart_id=? AND item_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, cartId);
            ps.setInt(2, itemId);
            ps.executeUpdate();
        }
    }

    public void clearCart(int userId) throws SQLException {
        String sql = "DELETE ci FROM cart_items ci JOIN cart c ON ci.cart_id=c.cart_id WHERE c.user_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.executeUpdate();
        }
    }

    public int getCartItemCount(int userId) throws SQLException {
        String sql = "SELECT COALESCE(SUM(ci.quantity),0) FROM cart c JOIN cart_items ci ON c.cart_id=ci.cart_id WHERE c.user_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        }
    }

    public double getCartSubtotal(int userId) throws SQLException {
        String sql = "SELECT COALESCE(SUM(ci.quantity * ci.price_at_add),0) "
                + "FROM cart c JOIN cart_items ci ON c.cart_id=ci.cart_id WHERE c.user_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getDouble(1) : 0.0;
            }
        }
    }
}
