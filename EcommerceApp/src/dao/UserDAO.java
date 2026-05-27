package dao;

import db.DBConnection;
import model.User;
import java.sql.ResultSet;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class UserDAO {

    public boolean registerUser(User user) {

        boolean success = false;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement("INSERT INTO users(name,email,password) VALUES(?,?,?)")) {

            pst.setString(1, user.getName());
            pst.setString(2, user.getEmail());
            pst.setString(3, user.getPassword());

            int rows = pst.executeUpdate();

            if (rows > 0) {
                success = true;
            }

        } catch (Exception e) {
            System.out.println(e);
        }

        return success;
    }
    
    public boolean loginUser(String email, String password) {

    boolean success = false;

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pst = conn.prepareStatement("SELECT * FROM users WHERE email=? AND password=?")) {

        pst.setString(1, email);
        pst.setString(2, password);

        try (ResultSet rs = pst.executeQuery()) {
            if(rs.next()){
                success = true;
            }
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return success;
}
    
    public boolean updatePassword(
        String email,
        String newPassword
){

    boolean success = false;

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pst = conn.prepareStatement("UPDATE users SET password=? WHERE email=?")) {

        pst.setString(1,newPassword);

        pst.setString(2,email);

        int rows = pst.executeUpdate();

        if(rows > 0){
            success = true;
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return success;
}
}