package dao;

import db.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ProductDAO {

    // Get all products
    public ResultSet getAllProducts(){

        ResultSet rs = null;

        try {

            Connection conn =
                    DBConnection.getConnection();

            String sql =
                    "SELECT * FROM products";

            PreparedStatement pst =
                    conn.prepareStatement(sql);

            rs = pst.executeQuery();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return rs;
    }

    // Search products
    public ResultSet searchProducts(String keyword){

        ResultSet rs = null;

        try {

            Connection conn =
                    DBConnection.getConnection();

            String sql =
            "SELECT * FROM products WHERE name LIKE ?";

            PreparedStatement pst =
                    conn.prepareStatement(sql);

            pst.setString(1, "%" + keyword + "%");

            rs = pst.executeQuery();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return rs;
    }

    // Add product
    public boolean addProduct(
            String name,
            double price,
            int stock,
            String category,
            String imagePath
    ){

        boolean success = false;

        try {

            Connection conn =
                    DBConnection.getConnection();

            String sql =
            "INSERT INTO products(name,price,stock,category,image_path) VALUES(?,?,?,?,?)";

            PreparedStatement pst =
                    conn.prepareStatement(sql);

            pst.setString(1, name);
            pst.setDouble(2, price);
            pst.setInt(3, stock);
            pst.setString(4, category);
            pst.setString(5, imagePath);

            int rows = pst.executeUpdate();

            if(rows > 0){
                success = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return success;
    }
    
   public boolean reduceStock(String productName){

    boolean success = false;

    try {

        Connection conn =
                DBConnection.getConnection();

        String sql =
        "UPDATE products SET stock = stock - 1 WHERE name=? AND stock > 0";

        PreparedStatement pst =
                conn.prepareStatement(sql);

        pst.setString(1, productName);

        int rows = pst.executeUpdate();

        if(rows > 0){

            success = true;
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return success;
}

    // Overloaded version that reuses an existing transaction connection
    public boolean reduceStock(Connection conn, String productName) {
        boolean success = false;
        try {
            String sql = "UPDATE products SET stock = stock - 1 WHERE name=? AND stock > 0";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, productName);
            int rows = pst.executeUpdate();
            if (rows > 0) {
                success = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return success;
    }
}