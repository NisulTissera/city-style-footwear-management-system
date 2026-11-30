package com.app.services;

import com.app.database.DBConnection;
import com.app.models.ShoeItem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ShoeService {

    public boolean addShoe(ShoeItem shoe) {
        String sql = "INSERT INTO shoes (model, brand, category_id, size, color, price, stock, supplier_id) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        Connection conn = DBConnection.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
             
            stmt.setString(1, shoe.getModel());
            stmt.setString(2, shoe.getBrand());
            stmt.setInt(3, shoe.getCategoryId());
            stmt.setString(4, shoe.getSize());
            stmt.setString(5, shoe.getColor());
            stmt.setDouble(6, shoe.getPrice());
            stmt.setInt(7, shoe.getStock());
            stmt.setInt(8, shoe.getSupplierId());
            return stmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<ShoeItem> getAllShoes() {
        return searchShoes(null, null, null, null, null);
    }
    
    // Simple search via parameters
    public List<ShoeItem> searchShoes(String categoryStr, String brand, String size, String color, String priceMax) {
        List<ShoeItem> shoes = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT s.*, c.name as category_name FROM shoes s LEFT JOIN categories c ON s.category_id = c.id WHERE 1=1");
        
        List<Object> params = new ArrayList<>();
        
        if (categoryStr != null && !categoryStr.trim().isEmpty()) {
            sql.append(" AND c.name LIKE ?");
            params.add("%" + categoryStr.trim() + "%");
        }
        if (brand != null && !brand.trim().isEmpty()) {
            sql.append(" AND s.brand LIKE ?");
            params.add("%" + brand.trim() + "%");
        }
        if (size != null && !size.trim().isEmpty()) {
            sql.append(" AND s.size = ?");
            params.add(size.trim());
        }
        if (color != null && !color.trim().isEmpty()) {
            sql.append(" AND s.color LIKE ?");
            params.add("%" + color.trim() + "%");
        }
        if (priceMax != null && !priceMax.trim().isEmpty()) {
            try {
                double max = Double.parseDouble(priceMax.trim());
                sql.append(" AND s.price <= ?");
                params.add(max);
            } catch (NumberFormatException ignored) {}
        }
        
        Connection conn = DBConnection.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql.toString())) {
             
            for (int i = 0; i < params.size(); i++) {
                stmt.setObject(i + 1, params.get(i));
            }
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    shoes.add(new ShoeItem(
                        rs.getInt("id"),
                        rs.getString("model"),
                        rs.getString("brand"),
                        rs.getInt("category_id"),
                        rs.getString("size"),
                        rs.getString("color"),
                        rs.getDouble("price"),
                        rs.getInt("stock"),
                        rs.getInt("supplier_id")
                    ));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return shoes;
    }
}
