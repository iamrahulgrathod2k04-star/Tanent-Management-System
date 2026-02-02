package dao;

import util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AdminLoginDAOImpl implements AdminLoginDAO {

    @Override
    public boolean validateAdmin(String username, String password) {

    	String sql = "SELECT admin_id FROM admin_login WHERE username=? AND password=?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            System.out.println("DEBUG: Checking admin login for: " + username);
            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();
            boolean exists = rs.next();
            System.out.println("DEBUG: Login success? " + exists);
            return exists; // true if admin exists

        } catch (Exception e) {
            System.out.println("DEBUG: Login ERROR: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }
}
