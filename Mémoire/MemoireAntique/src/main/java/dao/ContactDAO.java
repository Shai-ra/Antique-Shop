package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.ContactMessage;

public class ContactDAO {
    public void insertMessage(ContactMessage message) throws SQLException {
        String sql = "INSERT INTO contact_messages (name,email,subject,message) VALUES (?,?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, message.getName());
            ps.setString(2, message.getEmail());
            ps.setString(3, message.getSubject());
            ps.setString(4, message.getMessage());
            ps.executeUpdate();
        }
    }

    public List<ContactMessage> getAllMessages(boolean unreadOnly) throws SQLException {
        String sql = "SELECT * FROM contact_messages " + (unreadOnly ? "WHERE is_read=0 " : "") + "ORDER BY created_at DESC";
        List<ContactMessage> messages = new ArrayList<ContactMessage>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                messages.add(mapMessage(rs));
            }
        }
        return messages;
    }

    public void markAsRead(int messageId) throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("UPDATE contact_messages SET is_read=1 WHERE message_id=?")) {
            ps.setInt(1, messageId);
            ps.executeUpdate();
        }
    }

    public int getUnreadCount() throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT COUNT(*) FROM contact_messages WHERE is_read=0");
             ResultSet rs = ps.executeQuery()) {
            return rs.next() ? rs.getInt(1) : 0;
        }
    }

    private ContactMessage mapMessage(ResultSet rs) throws SQLException {
        ContactMessage message = new ContactMessage();
        message.setMessageId(rs.getInt("message_id"));
        message.setName(rs.getString("name"));
        message.setEmail(rs.getString("email"));
        message.setSubject(rs.getString("subject"));
        message.setMessage(rs.getString("message"));
        message.setRead(rs.getBoolean("is_read"));
        message.setCreatedAt(rs.getTimestamp("created_at"));
        return message;
    }
}
