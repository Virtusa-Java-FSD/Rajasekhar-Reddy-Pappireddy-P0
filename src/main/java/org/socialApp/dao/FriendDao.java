package org.socialApp.dao;

import org.socialApp.config.SqlConn;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FriendDao {

    public boolean addFriend(long userId, long friendId) {
        try {
            Connection conn = SqlConn.getConnection();
            PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO friends (user_id, friend_user_id, status) VALUES (?, ?, 'ADDED')"
            );
            ps.setLong(1, userId);
            ps.setLong(2, friendId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<String> getFriends(long userId) {
        List<String> list = new ArrayList<>();
        try {
            Connection conn = SqlConn.getConnection();
            PreparedStatement ps = conn.prepareStatement(
                    "SELECT u.full_name AS friend_name " +
                            "FROM friends f " +
                            "JOIN users u ON f.friend_user_id = u.id " +
                            "WHERE f.user_id = ?"
            );
            ps.setLong(1, userId);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(rs.getString("friend_name"));
            }

        }
        catch (Exception e) {
            e.printStackTrace();

        }
        return list;
    }
}
