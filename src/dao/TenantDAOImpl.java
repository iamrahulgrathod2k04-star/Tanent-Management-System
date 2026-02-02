package dao;

import model.Tenant;
import util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TenantDAOImpl implements TenantDAO {

    @Override
    public int addTenant(Tenant tenant) {
        String sql = "INSERT INTO tenants(name,email,phone,room_number,rent,status) VALUES (?,?,?,?,?,?)";
        int generatedId = -1;

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, tenant.getName());
            ps.setString(2, tenant.getEmail());
            ps.setString(3, tenant.getPhone());
            ps.setInt(4, tenant.getRoomNumber());
            ps.setDouble(5, tenant.getRent());
            ps.setString(6, tenant.getStatus());

            int rows = ps.executeUpdate();
            if (rows > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        generatedId = rs.getInt(1);
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return generatedId;
    }

    @Override
    public List<Tenant> getAllTenants() {
        List<Tenant> list = new ArrayList<>();
        String sql = "SELECT * FROM tenants";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Tenant t = new Tenant(
                        rs.getInt("tenant_id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getInt("room_number"),
                        rs.getDouble("rent"),
                        rs.getString("status")
                );
                list.add(t);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public Tenant getTenantById(int tenantId) {
        String sql = "SELECT * FROM tenants WHERE tenant_id=?";
        Tenant tenant = null;

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, tenantId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                tenant = new Tenant(
                        rs.getInt("tenant_id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getInt("room_number"),
                        rs.getDouble("rent"),
                        rs.getString("status")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return tenant;
    }

    @Override
    public boolean updateTenant(Tenant tenant) {
        String sql = "UPDATE tenants SET name=?,email=?,phone=?,room_number=?,rent=?,status=? WHERE tenant_id=?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, tenant.getName());
            ps.setString(2, tenant.getEmail());
            ps.setString(3, tenant.getPhone());
            ps.setInt(4, tenant.getRoomNumber());
            ps.setDouble(5, tenant.getRent());
            ps.setString(6, tenant.getStatus());
            ps.setInt(7, tenant.getTenantId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean deleteTenant(int tenantId) {
        String sql = "DELETE FROM tenants WHERE tenant_id=?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, tenantId);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
