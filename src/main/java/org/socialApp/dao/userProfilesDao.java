package org.socialApp.dao;

import org.socialApp.config.SqlConn;
import org.socialApp.model.userProfile;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class userProfilesDao {
    public boolean userData(userProfile user1) {
        try {
            Connection conn = SqlConn.getConnection();
            PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO user_profiles(user_id,bio,location,date_of_birth,profile_picture_url) VALUES (?, ?, ?,?,?)"
            );
            ps.setString(1,user1.getUserId());
            ps.setString(2,user1.getBio());
            ps.setString(3,user1.getLocation());
            ps.setString(4,user1.getDob());
            ps.setString(5,user1.getProfilePicture());
            int rows=ps.executeUpdate();
            return rows>0;
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    public boolean profileExists(String userId) {
        try {
            Connection conn = SqlConn.getConnection();
            PreparedStatement ps = conn.prepareStatement(
                    "SELECT profile_id FROM user_profiles WHERE user_id=?"
            );
            ps.setString(1, userId);

            ResultSet rs = ps.executeQuery();
            return rs.next(); // true = profile exists
        }
        catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    public String getProfile(long userId) {
        try {
            Connection conn = SqlConn.getConnection();
            PreparedStatement ps = conn.prepareStatement(
                    "SELECT u.username, u.full_name, u.email, " +
                            "p.bio, p.location, p.date_of_birth, p.profile_picture_url " +
                            "FROM users u JOIN user_profiles p ON u.id = p.user_id " +
                            "WHERE u.id = ?"
            );
            ps.setLong(1, userId);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {

                return  "Username: " + rs.getString("username") + "\n" +
                        "Full Name: " + rs.getString("full_name") + "\n" +
                        "Email: " + rs.getString("email") + "\n" +
                        "Bio: " + rs.getString("bio") + "\n" +
                        "Location: " + rs.getString("location") + "\n" +
                        "DOB: " + rs.getString("date_of_birth") + "\n" +
                        "Profile Picture: " + rs.getString("profile_picture_url");
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return "Profile not found!";
    }


}
