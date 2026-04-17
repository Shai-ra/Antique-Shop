package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Category;

public class CategoryDAO {
    public List<Category> getAllCategories() throws SQLException {
        String sql = "SELECT c.*, COUNT(i.item_id) AS item_count "
                + "FROM categories c LEFT JOIN items i ON c.category_id=i.category_id AND i.is_active=1 "
                + "GROUP BY c.category_id ORDER BY c.display_order, c.name";
        List<Category> categories = new ArrayList<Category>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                categories.add(mapCategory(rs));
            }
        }
        return categories;
    }

    public Category getCategoryById(int id) throws SQLException {
        String sql = "SELECT c.*, COUNT(i.item_id) AS item_count "
                + "FROM categories c LEFT JOIN items i ON c.category_id=i.category_id AND i.is_active=1 "
                + "WHERE c.category_id=? GROUP BY c.category_id";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapCategory(rs) : null;
            }
        }
    }

    public void insertCategory(Category category) throws SQLException {
        String sql = "INSERT INTO categories (name,description,image_url,display_order) VALUES (?,?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, category.getName());
            ps.setString(2, category.getDescription());
            ps.setString(3, category.getImageUrl());
            ps.setInt(4, category.getDisplayOrder());
            ps.executeUpdate();
        }
    }

    public void updateCategory(Category category) throws SQLException {
        String sql = "UPDATE categories SET name=?, description=?, image_url=?, display_order=? WHERE category_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, category.getName());
            ps.setString(2, category.getDescription());
            ps.setString(3, category.getImageUrl());
            ps.setInt(4, category.getDisplayOrder());
            ps.setInt(5, category.getCategoryId());
            ps.executeUpdate();
        }
    }

    public void deleteCategory(int id) throws SQLException {
        String sql = "DELETE FROM categories WHERE category_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public int getItemCountByCategory(int categoryId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM items WHERE category_id=? AND is_active=1";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, categoryId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        }
    }

    private Category mapCategory(ResultSet rs) throws SQLException {
        Category category = new Category();
        category.setCategoryId(rs.getInt("category_id"));
        category.setName(rs.getString("name"));
        category.setDescription(rs.getString("description"));
        category.setImageUrl(rs.getString("image_url"));
        category.setDisplayOrder(rs.getInt("display_order"));
        category.setCreatedAt(rs.getTimestamp("created_at"));
        try {
            category.setItemCount(rs.getInt("item_count"));
        } catch (SQLException ignored) {
            category.setItemCount(0);
        }
        return category;
    }
}
