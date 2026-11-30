package com.app.services;

import com.app.database.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StockService {

    public boolean updateStock(int shoeId, int quantityChange) {
        String sql = "UPDATE shoes SET stock = stock + ? WHERE id = ?";
        Connection conn = DBConnection.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
             
            stmt.setInt(1, quantityChange);
            stmt.setInt(2, shoeId);
            return stmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // A method to apply global override discounts if needed
    public boolean applyDiscountToAll(double discountPercentage) {
        if (discountPercentage < 0 || discountPercentage > 100) return false;
        
        double multiplier = 1.0 - (discountPercentage / 100.0);
        String sql = "UPDATE shoes SET price = price * ?";
        Connection conn = DBConnection.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
             
            stmt.setDouble(1, multiplier);
            return stmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Method to set threshold
    public boolean setThreshold(int shoeId, int minStock) {
        String countSql = "SELECT COUNT(*) FROM thresholds WHERE item_id = ?";
        String updateSql = "UPDATE thresholds SET min_stock = ? WHERE item_id = ?";
        String insertSql = "INSERT INTO thresholds (item_id, min_stock) VALUES (?, ?)";
        
        Connection conn = DBConnection.getConnection();
        try {
            boolean exists = false;
            try (PreparedStatement checkStmt = conn.prepareStatement(countSql)) {
                checkStmt.setInt(1, shoeId);
                try (ResultSet rs = checkStmt.executeQuery()) {
                    if (rs.next()) {
                        exists = rs.getInt(1) > 0;
                    }
                }
            }
            
            if (exists) {
                try (PreparedStatement updateStmt = conn.prepareStatement(updateSql)) {
                    updateStmt.setInt(1, minStock);
                    updateStmt.setInt(2, shoeId);
                    return updateStmt.executeUpdate() > 0;
                }
            } else {
                try (PreparedStatement insertStmt = conn.prepareStatement(insertSql)) {
                    insertStmt.setInt(1, shoeId);
                    insertStmt.setInt(2, minStock);
                    return insertStmt.executeUpdate() > 0;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
