package org.socialApp.dao;

import org.socialApp.config.SqlConn;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LoginHistoryDao {

    public void saveLogin(long userId, String ip, String device) {
        try {
            Connection conn = SqlConn.getConnection();
            PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO login_history(user_id, ip_address, device_info) VALUES (?, ?, ?)"
            );
            ps.setLong(1, userId);
            ps.setString(2, ip);
            ps.setString(3, device);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<String> getHistory(long userId) {
        List<String> list = new ArrayList<>();
        try {
            Connection conn = SqlConn.getConnection();
            PreparedStatement ps = conn.prepareStatement(
                    "SELECT login_time, ip_address, device_info FROM login_history WHERE user_id=?"
            );
            ps.setLong(1, userId);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String row = rs.getString("login_time") + " | " +
                        rs.getString("ip_address") + " | " +
                        rs.getString("device_info");
                list.add(row);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
