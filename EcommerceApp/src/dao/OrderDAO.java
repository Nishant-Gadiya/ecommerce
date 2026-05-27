package dao;

import db.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import model.CurrentUser;

public class OrderDAO {

    public boolean placeOrder() {

        boolean success = false;
        Connection conn = null;

        try {

            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);

            String cartSql = "SELECT * FROM mycart WHERE user_email=?";

            PreparedStatement cartPst = conn.prepareStatement(cartSql);
            cartPst.setString(1, CurrentUser.userEmail);

            ResultSet rs = cartPst.executeQuery();

            ProductDAO productDAO = new ProductDAO();

            while (rs.next()) {

                String productName = rs.getString("product_name");
                double price = rs.getDouble("price");
                int quantity = rs.getInt("quantity");

                // Use the SAME connection for stock reduction (atomic transaction)
                for (int i = 0; i < quantity; i++) {
                    boolean stockUpdated = productDAO.reduceStock(conn, productName);

                    if (!stockUpdated) {
                        conn.rollback();

                        javax.swing.JOptionPane.showMessageDialog(
                            null,
                            productName + " Out Of Stock"
                        );

                        return false;
                    }
                }

                String orderSql = "INSERT INTO orders(product_name,price) VALUES(?,?)";

                PreparedStatement orderPst = conn.prepareStatement(orderSql);
                orderPst.setString(1, productName);
                orderPst.setDouble(2, price);
                orderPst.executeUpdate();
            }

            String deleteSql = "DELETE FROM mycart WHERE user_email=?";

            PreparedStatement deletePst = conn.prepareStatement(deleteSql);
            deletePst.setString(1, CurrentUser.userEmail);
            deletePst.executeUpdate();

            conn.commit();
            success = true;

        } catch (Exception e) {
            // Rollback on the SAME connection, not a new one
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
            e.printStackTrace();
        } finally {
            // Restore auto-commit and close connection
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        }

        return success;
    }
}