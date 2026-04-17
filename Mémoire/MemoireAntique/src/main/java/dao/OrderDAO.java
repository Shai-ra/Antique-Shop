package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import model.CartItem;
import model.Order;
import model.OrderItem;

public class OrderDAO {
    public int insertOrder(Order order) throws SQLException {
        String sql = "INSERT INTO orders (user_id,discount_id,full_name,email,phone,shipping_address,subtotal,"
                + "discount_amount,shipping_fee,total_amount,payment_method,payment_status,order_status,notes) "
                + "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, order.getUserId());
            if (order.getDiscountId() == null) {
                ps.setNull(2, java.sql.Types.INTEGER);
            } else {
                ps.setInt(2, order.getDiscountId());
            }
            ps.setString(3, order.getFullName());
            ps.setString(4, order.getEmail());
            ps.setString(5, order.getPhone());
            ps.setString(6, order.getShippingAddress());
            ps.setDouble(7, order.getSubtotal());
            ps.setDouble(8, order.getDiscountAmount());
            ps.setDouble(9, order.getShippingFee());
            ps.setDouble(10, order.getTotalAmount());
            ps.setString(11, order.getPaymentMethod());
            ps.setString(12, order.getPaymentStatus());
            ps.setString(13, order.getOrderStatus());
            ps.setString(14, order.getNotes());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        }
    }

    public void insertOrderItems(int orderId, List<CartItem> items) throws SQLException {
        String sql = "INSERT INTO order_items (order_id,item_id,quantity,price_at_order,item_name) VALUES (?,?,?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            for (CartItem item : items) {
                ps.setInt(1, orderId);
                ps.setInt(2, item.getItemId());
                ps.setInt(3, item.getQuantity());
                ps.setDouble(4, item.getPriceAtAdd());
                ps.setString(5, item.getItemName());
                ps.addBatch();
            }
            ps.executeBatch();
        }
    }

    public Order getOrderById(int orderId) throws SQLException {
        String sql = "SELECT o.*, COALESCE(SUM(oi.quantity),0) AS item_count "
                + "FROM orders o LEFT JOIN order_items oi ON o.order_id=oi.order_id "
                + "WHERE o.order_id=? GROUP BY o.order_id";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, orderId);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }
                Order order = mapOrder(rs);
                order.setItems(getOrderItems(orderId));
                return order;
            }
        }
    }

    public List<Order> getOrdersByUser(int userId) throws SQLException {
        String sql = "SELECT o.*, COALESCE(SUM(oi.quantity),0) AS item_count "
                + "FROM orders o LEFT JOIN order_items oi ON o.order_id=oi.order_id "
                + "WHERE o.user_id=? GROUP BY o.order_id ORDER BY o.placed_at DESC";
        List<Order> orders = new ArrayList<Order>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    orders.add(mapOrder(rs));
                }
            }
        }
        return orders;
    }

    public List<Order> getAllOrders(String statusFilter, int limit, int offset) throws SQLException {
        StringBuilder sql = new StringBuilder("SELECT o.*, COALESCE(SUM(oi.quantity),0) AS item_count "
                + "FROM orders o LEFT JOIN order_items oi ON o.order_id=oi.order_id ");
        List<Object> params = new ArrayList<Object>();
        if (statusFilter != null && !statusFilter.trim().isEmpty()) {
            sql.append("WHERE o.order_status=? ");
            params.add(statusFilter);
        }
        sql.append("GROUP BY o.order_id ORDER BY o.placed_at DESC LIMIT ? OFFSET ?");
        params.add(limit);
        params.add(offset);

        List<Order> orders = new ArrayList<Order>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    orders.add(mapOrder(rs));
                }
            }
        }
        return orders;
    }

    public List<Order> getRecentOrders(int limit) throws SQLException {
        return getAllOrders(null, limit, 0);
    }

    public void updateOrderStatus(int orderId, String status) throws SQLException {
        String sql = "UPDATE orders SET order_status=? WHERE order_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, orderId);
            ps.executeUpdate();
        }
    }

    public void updatePaymentStatus(int orderId, String status) throws SQLException {
        String sql = "UPDATE orders SET payment_status=? WHERE order_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, orderId);
            ps.executeUpdate();
        }
    }

    public void updateTrackingNumber(int orderId, String tracking) throws SQLException {
        String sql = "UPDATE orders SET tracking_number=? WHERE order_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, tracking);
            ps.setInt(2, orderId);
            ps.executeUpdate();
        }
    }

    public List<OrderItem> getOrderItems(int orderId) throws SQLException {
        String sql = "SELECT oi.*, (SELECT image_url FROM item_images WHERE item_id=oi.item_id AND is_primary=1 LIMIT 1) AS image_url "
                + "FROM order_items oi WHERE oi.order_id=?";
        List<OrderItem> items = new ArrayList<OrderItem>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, orderId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    OrderItem item = new OrderItem();
                    item.setOrderItemId(rs.getInt("order_item_id"));
                    item.setOrderId(rs.getInt("order_id"));
                    item.setItemId(rs.getInt("item_id"));
                    item.setQuantity(rs.getInt("quantity"));
                    item.setPriceAtOrder(rs.getDouble("price_at_order"));
                    item.setItemName(rs.getString("item_name"));
                    item.setImageUrl(rs.getString("image_url"));
                    items.add(item);
                }
            }
        }
        return items;
    }

    public double getTotalRevenue() throws SQLException {
        String sql = "SELECT COALESCE(SUM(total_amount),0) FROM orders WHERE order_status <> 'cancelled'";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            return rs.next() ? rs.getDouble(1) : 0.0;
        }
    }

    public int getTotalOrderCount() throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT COUNT(*) FROM orders");
             ResultSet rs = ps.executeQuery()) {
            return rs.next() ? rs.getInt(1) : 0;
        }
    }

    public Map<String, Integer> getOrderCountByStatus() throws SQLException {
        String sql = "SELECT order_status, COUNT(*) AS total FROM orders GROUP BY order_status";
        Map<String, Integer> counts = new LinkedHashMap<String, Integer>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                counts.put(rs.getString("order_status"), rs.getInt("total"));
            }
        }
        return counts;
    }

    private Order mapOrder(ResultSet rs) throws SQLException {
        Order order = new Order();
        order.setOrderId(rs.getInt("order_id"));
        order.setUserId(rs.getInt("user_id"));
        int discountId = rs.getInt("discount_id");
        order.setDiscountId(rs.wasNull() ? null : Integer.valueOf(discountId));
        order.setFullName(rs.getString("full_name"));
        order.setEmail(rs.getString("email"));
        order.setPhone(rs.getString("phone"));
        order.setShippingAddress(rs.getString("shipping_address"));
        order.setSubtotal(rs.getDouble("subtotal"));
        order.setDiscountAmount(rs.getDouble("discount_amount"));
        order.setShippingFee(rs.getDouble("shipping_fee"));
        order.setTotalAmount(rs.getDouble("total_amount"));
        order.setPaymentMethod(rs.getString("payment_method"));
        order.setPaymentStatus(rs.getString("payment_status"));
        order.setOrderStatus(rs.getString("order_status"));
        order.setNotes(rs.getString("notes"));
        order.setTrackingNumber(rs.getString("tracking_number"));
        order.setPlacedAt(rs.getTimestamp("placed_at"));
        order.setUpdatedAt(rs.getTimestamp("updated_at"));
        try {
            order.setItemCount(rs.getInt("item_count"));
        } catch (SQLException ignored) {
            order.setItemCount(0);
        }
        return order;
    }
}
