package com.mycompany.app.services;

import org.mindrot.jbcrypt.BCrypt;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


public class UserService {
    public static void addUser(String username, String password) {
        String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "INSERT INTO users (username, password) VALUES (?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, username);
            stmt.setString(2, hashedPassword);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static boolean authenticateUser(String username, String password) {
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "SELECT password FROM users WHERE username = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                String hashedPassword = rs.getString("password");
                return BCrypt.checkpw(password, hashedPassword);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    public static boolean resetPassword(String email, String newPassword) {
    	String hashedPassword = BCrypt.hashpw(newPassword, BCrypt.gensalt());
    	try (Connection conn = DatabaseConnection.getConnection()) {
    		String sql = "UPDATE users SET password = ? WHERE username = ?"; 
    		PreparedStatement stmt = conn.prepareStatement(sql); 
    		stmt.setString(1, hashedPassword); stmt.setString(2, email); 
    		int rowsUpdated = stmt.executeUpdate(); 
    		return rowsUpdated > 0; 
    		} 
    	catch (SQLException e) 
    	{ e.printStackTrace(); } 
    	return false; 
    	}
    
}
