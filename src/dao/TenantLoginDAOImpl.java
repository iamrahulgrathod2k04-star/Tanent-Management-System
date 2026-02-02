package dao;

import util.DBUtil;
import java.sql.*;

public class TenantLoginDAOImpl implements TenantLoginDAO {

    @Override
    public int validateTenant(String username, String password) {

        String sql = "SELECT tenant_id FROM tenant_login WHERE username=? AND password=?";
        int tenantId = -1;

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                tenantId = rs.getInt("tenant_id");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return tenantId;
    }
    @Override
    public boolean createLogin(int tenantId, String username, String password) {
        String sql = "INSERT INTO tenant_login (tenant_id, username, password) VALUES (?, ?, ?)";
        
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, tenantId);
            ps.setString(2, username);
            ps.setString(3, password);
            
            return ps.executeUpdate() > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}