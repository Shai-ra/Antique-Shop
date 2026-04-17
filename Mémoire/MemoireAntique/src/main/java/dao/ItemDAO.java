package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import model.Item;

public class ItemDAO {
    private static final String SELECT_JOIN = "SELECT i.*, c.name AS category_name, e.name AS era_name, "
            + "(SELECT image_url FROM item_images WHERE item_id=i.item_id AND is_primary=1 LIMIT 1) AS primary_image "
            + "FROM items i JOIN categories c ON i.category_id=c.category_id "
            + "LEFT JOIN eras e ON i.era_id=e.era_id ";

    public int insertItem(Item item) throws SQLException {
        String sql = "INSERT INTO items (category_id,era_id,name,description,provenance,condition_grade,condition_notes,"
                + "price,original_price,stock_qty,sku,origin_country,approximate_year,dimensions,weight_kg,material,"
                + "is_featured,is_active,added_by) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            bindItem(ps, item, false);
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        }
    }

    public void updateItem(Item item) throws SQLException {
        String sql = "UPDATE items SET category_id=?, era_id=?, name=?, description=?, provenance=?, condition_grade=?, "
                + "condition_notes=?, price=?, original_price=?, stock_qty=?, sku=?, origin_country=?, approximate_year=?, "
                + "dimensions=?, weight_kg=?, material=?, is_featured=?, is_active=? WHERE item_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            bindItem(ps, item, true);
            ps.executeUpdate();
        }
    }

    private void bindItem(PreparedStatement ps, Item item, boolean update) throws SQLException {
        ps.setInt(1, item.getCategoryId());
        if (item.getEraId() == null) {
            ps.setNull(2, java.sql.Types.INTEGER);
        } else {
            ps.setInt(2, item.getEraId());
        }
        ps.setString(3, item.getName());
        ps.setString(4, item.getDescription());
        ps.setString(5, item.getProvenance());
        ps.setString(6, item.getConditionGrade());
        ps.setString(7, item.getConditionNotes());
        ps.setDouble(8, item.getPrice());
        if (item.getOriginalPrice() == null) {
            ps.setNull(9, java.sql.Types.DECIMAL);
        } else {
            ps.setDouble(9, item.getOriginalPrice());
        }
        ps.setInt(10, item.getStockQty());
        ps.setString(11, item.getSku());
        ps.setString(12, item.getOriginCountry());
        ps.setString(13, item.getApproximateYear());
        ps.setString(14, item.getDimensions());
        ps.setDouble(15, item.getWeightKg());
        ps.setString(16, item.getMaterial());
        ps.setBoolean(17, item.isFeatured());
        ps.setBoolean(18, item.isActive());
        if (update) {
            ps.setInt(19, item.getItemId());
        } else {
            ps.setInt(19, item.getAddedBy());
        }
    }

    public Item getItemById(int id) throws SQLException {
        String sql = SELECT_JOIN + "WHERE i.item_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }
                Item item = mapItem(rs);
                item.setImages(new ItemImageDAO().getImagesByItem(id));
                return item;
            }
        }
    }

    public List<Item> getFeaturedItems(int limit) throws SQLException {
        String sql = SELECT_JOIN + "WHERE i.is_active=1 AND i.is_featured=1 ORDER BY i.created_at DESC LIMIT ?";
        return listByLimit(sql, limit);
    }

    public List<Item> getRecentItems(int limit) throws SQLException {
        String sql = SELECT_JOIN + "WHERE i.is_active=1 ORDER BY i.created_at DESC LIMIT ?";
        return listByLimit(sql, limit);
    }

    public List<Item> getAllItems(int limit, int offset) throws SQLException {
        String sql = SELECT_JOIN + "ORDER BY i.created_at DESC LIMIT ? OFFSET ?";
        List<Item> items = new ArrayList<Item>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, limit);
            ps.setInt(2, offset);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    items.add(mapItem(rs));
                }
            }
        }
        return items;
    }

    public List<Item> getLowStockItems(int threshold) throws SQLException {
        String sql = SELECT_JOIN + "WHERE i.is_active=1 AND i.stock_qty<=? ORDER BY i.stock_qty ASC";
        List<Item> items = new ArrayList<Item>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, threshold);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    items.add(mapItem(rs));
                }
            }
        }
        return items;
    }

    public List<Item> searchItems(String keyword, int limit, int offset) throws SQLException {
        String sql = SELECT_JOIN + "WHERE i.is_active=1 AND (i.name LIKE ? OR i.description LIKE ? OR i.sku LIKE ? "
                + "OR c.name LIKE ? OR e.name LIKE ?) ORDER BY i.created_at DESC LIMIT ? OFFSET ?";
        List<Item> items = new ArrayList<Item>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            String like = "%" + keyword + "%";
            for (int i = 1; i <= 5; i++) {
                ps.setString(i, like);
            }
            ps.setInt(6, limit);
            ps.setInt(7, offset);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    items.add(mapItem(rs));
                }
            }
        }
        return items;
    }

    public List<Item> getItemsByCategory(int categoryId, int limit) throws SQLException {
        String sql = SELECT_JOIN + "WHERE i.is_active=1 AND i.category_id=? ORDER BY i.created_at DESC LIMIT ?";
        List<Item> items = new ArrayList<Item>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, categoryId);
            ps.setInt(2, limit);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    items.add(mapItem(rs));
                }
            }
        }
        return items;
    }

    public List<Item> getFilteredItems(Integer categoryId, Integer eraId, String condition,
                                       double minPrice, double maxPrice, String sortBy,
                                       int limit, int offset) throws SQLException {
        StringBuilder sql = new StringBuilder(SELECT_JOIN);
        sql.append("WHERE i.is_active=1 ");
        List<Object> params = new ArrayList<Object>();
        appendFilters(sql, params, categoryId, eraId, condition, minPrice, maxPrice);
        sql.append(orderClause(sortBy));
        sql.append(" LIMIT ? OFFSET ?");
        params.add(limit);
        params.add(offset);

        List<Item> items = new ArrayList<Item>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql.toString())) {
            bindParams(ps, params);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    items.add(mapItem(rs));
                }
            }
        }
        return items;
    }

    public int getFilteredItemCount(Integer categoryId, Integer eraId, String condition,
                                    double minPrice, double maxPrice) throws SQLException {
        StringBuilder sql = new StringBuilder("SELECT COUNT(*) FROM items i WHERE i.is_active=1 ");
        List<Object> params = new ArrayList<Object>();
        appendFilters(sql, params, categoryId, eraId, condition, minPrice, maxPrice);
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql.toString())) {
            bindParams(ps, params);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        }
    }

    public int getTotalActiveItemCount() throws SQLException {
        String sql = "SELECT COUNT(*) FROM items WHERE is_active=1";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            return rs.next() ? rs.getInt(1) : 0;
        }
    }

    public void updateStock(int itemId, int newQty) throws SQLException {
        String sql = "UPDATE items SET stock_qty=? WHERE item_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, newQty);
            ps.setInt(2, itemId);
            ps.executeUpdate();
        }
    }

    public void decrementStock(int itemId, int quantity) throws SQLException {
        String sql = "UPDATE items SET stock_qty=stock_qty-? WHERE item_id=? AND stock_qty>=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, quantity);
            ps.setInt(2, itemId);
            ps.setInt(3, quantity);
            ps.executeUpdate();
        }
    }

    public void deleteItem(int itemId) throws SQLException {
        String sql = "UPDATE items SET is_active=0 WHERE item_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, itemId);
            ps.executeUpdate();
        }
    }

    private List<Item> listByLimit(String sql, int limit) throws SQLException {
        List<Item> items = new ArrayList<Item>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, limit);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    items.add(mapItem(rs));
                }
            }
        }
        return items;
    }

    private void appendFilters(StringBuilder sql, List<Object> params, Integer categoryId, Integer eraId,
                               String condition, double minPrice, double maxPrice) {
        if (categoryId != null && categoryId > 0) {
            sql.append("AND i.category_id=? ");
            params.add(categoryId);
        }
        if (eraId != null && eraId > 0) {
            sql.append("AND i.era_id=? ");
            params.add(eraId);
        }
        if (condition != null && !condition.trim().isEmpty()) {
            sql.append("AND i.condition_grade=? ");
            params.add(condition);
        }
        if (minPrice > 0) {
            sql.append("AND i.price>=? ");
            params.add(minPrice);
        }
        if (maxPrice > 0) {
            sql.append("AND i.price<=? ");
            params.add(maxPrice);
        }
    }

    private String orderClause(String sortBy) {
        if ("price_asc".equals(sortBy)) {
            return "ORDER BY i.price ASC";
        }
        if ("price_desc".equals(sortBy)) {
            return "ORDER BY i.price DESC";
        }
        if ("oldest".equals(sortBy)) {
            return "ORDER BY i.approximate_year ASC";
        }
        return "ORDER BY i.created_at DESC";
    }

    private void bindParams(PreparedStatement ps, List<Object> params) throws SQLException {
        for (int i = 0; i < params.size(); i++) {
            ps.setObject(i + 1, params.get(i));
        }
    }

    public Item mapItem(ResultSet rs) throws SQLException {
        Item item = new Item();
        item.setItemId(rs.getInt("item_id"));
        item.setCategoryId(rs.getInt("category_id"));
        int era = rs.getInt("era_id");
        item.setEraId(rs.wasNull() ? null : Integer.valueOf(era));
        item.setName(rs.getString("name"));
        item.setDescription(rs.getString("description"));
        item.setProvenance(rs.getString("provenance"));
        item.setConditionGrade(rs.getString("condition_grade"));
        item.setConditionNotes(rs.getString("condition_notes"));
        item.setPrice(rs.getDouble("price"));
        double original = rs.getDouble("original_price");
        item.setOriginalPrice(rs.wasNull() ? null : Double.valueOf(original));
        item.setStockQty(rs.getInt("stock_qty"));
        item.setSku(rs.getString("sku"));
        item.setOriginCountry(rs.getString("origin_country"));
        item.setApproximateYear(rs.getString("approximate_year"));
        item.setDimensions(rs.getString("dimensions"));
        item.setWeightKg(rs.getDouble("weight_kg"));
        item.setMaterial(rs.getString("material"));
        item.setFeatured(rs.getBoolean("is_featured"));
        item.setActive(rs.getBoolean("is_active"));
        item.setAddedBy(rs.getInt("added_by"));
        item.setCreatedAt(rs.getTimestamp("created_at"));
        item.setUpdatedAt(rs.getTimestamp("updated_at"));
        item.setCategoryName(rs.getString("category_name"));
        item.setEraName(rs.getString("era_name"));
        item.setPrimaryImageUrl(rs.getString("primary_image"));
        return item;
    }
}
