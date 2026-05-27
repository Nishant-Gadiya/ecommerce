package dao;

import db.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import model.CurrentUser;
public class CartDAO {

    public boolean addToCart(
            String name,
            double price
    ){

        boolean success = false;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement checkPst = conn.prepareStatement("SELECT * FROM mycart WHERE product_name=? AND user_email=?")) {

            checkPst.setString(1,name);
checkPst.setString(
        2,
        CurrentUser.userEmail
);
            ResultSet rs =
                    checkPst.executeQuery();

            if(rs.next()){

                String updateSql =
                "UPDATE mycart SET quantity = quantity + 1 WHERE product_name=?";

                PreparedStatement updatePst =
                        conn.prepareStatement(updateSql);

                updatePst.setString(1,name);

                updatePst.executeUpdate();

            } else {

               String insertSql =
"INSERT INTO mycart(product_name,price,quantity,user_email) VALUES(?,?,1,?)";

                PreparedStatement insertPst =
                        conn.prepareStatement(insertSql);

                insertPst.setString(1,name);

                insertPst.setDouble(2,price);
                insertPst.setString(
        3,
        CurrentUser.userEmail
);

                insertPst.executeUpdate();
            }

            success = true;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return success;
    }

    public ResultSet getCartItems(){

        ResultSet rs = null;

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement pst = conn.prepareStatement("SELECT * FROM mycart WHERE user_email=?");
            
            pst.setString(
        1,
        CurrentUser.userEmail
);

            rs = pst.executeQuery();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return rs;
    }

    public boolean deleteItem(int id) {
        boolean success = false;
        String sql = "DELETE FROM mycart WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            
            pst.setInt(1, id);
            int rowsAffected = pst.executeUpdate();
            if (rowsAffected > 0) {
                success = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return success;
    }
}