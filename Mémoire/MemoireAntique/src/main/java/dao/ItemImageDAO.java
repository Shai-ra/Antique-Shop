package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.ItemImage;

public class ItemImageDAO {
    public void insertImage(ItemImage image) throws SQLException {
        String sql = "INSERT INTO item_images (item_id,image_url,is_primary,display_order) VALUES (?,?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, image.getItemId());
            ps.setString(2, image.getImageUrl());
            ps.setBoolean(3, image.isPrimary());
            ps.setInt(4, image.getDisplayOrder());
            ps.executeUpdate();
        }
    }

    public List<ItemImage> getImagesByItem(int itemId) throws SQLException {
        String sql = "SELECT * FROM item_images WHERE item_id=? ORDER BY is_primary DESC, display_order, image_id";
        List<ItemImage> images = new ArrayList<ItemImage>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, itemId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    images.add(mapImage(rs));
                }
            }
        }
        return images;
    }

    public void deleteImage(int imageId) throws SQLException {
        String sql = "DELETE FROM item_images WHERE image_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, imageId);
            ps.executeUpdate();
        }
    }

    public void setPrimaryImage(int imageId, int itemId) throws SQLException {
        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);
            try (PreparedStatement clear = con.prepareStatement("UPDATE item_images SET is_primary=0 WHERE item_id=?");
                 PreparedStatement set = con.prepareStatement("UPDATE item_images SET is_primary=1 WHERE image_id=? AND item_id=?")) {
                clear.setInt(1, itemId);
                clear.executeUpdate();
                set.setInt(1, imageId);
                set.setInt(2, itemId);
                set.executeUpdate();
                con.commit();
            } catch (SQLException e) {
                con.rollback();
                throw e;
            } finally {
                con.setAutoCommit(true);
            }
        }
    }

    private ItemImage mapImage(ResultSet rs) throws SQLException {
        ItemImage image = new ItemImage();
        image.setImageId(rs.getInt("image_id"));
        image.setItemId(rs.getInt("item_id"));
        image.setImageUrl(rs.getString("image_url"));
        image.setPrimary(rs.getBoolean("is_primary"));
        image.setDisplayOrder(rs.getInt("display_order"));
        return image;
    }
}
