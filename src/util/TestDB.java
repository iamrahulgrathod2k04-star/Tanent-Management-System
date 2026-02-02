package util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TestDB {

    public static void main(String[] args) {
        System.out.println("========== DATABASE DIAGNOSTIC TOOL ==========");
        
        try (Connection con = DBUtil.getConnection()) {
            System.out.println("✅ CONNECTION SUCCESSFUL!");
            
            checkTable(con, "admin_login");
            checkTable(con, "tenants");
            checkTable(con, "tenant_login");
            
            // Print Tenants
            System.out.println("\n--- Listings Tenants ---");
            PreparedStatement ps = con.prepareStatement("SELECT * FROM tenants");
            ResultSet rs = ps.executeQuery();
            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.printf("Tenant: [%d] %s (Room: %d)\n", 
                    rs.getInt("tenant_id"), 
                    rs.getString("name"),
                    rs.getInt("room_number"));
            }
            if (!found) System.out.println("⚠️ TABLE 'tenants' IS EMPTY.");

            // Print Login Credentials
            System.out.println("\n--- Tenant Logins ---");
            ps = con.prepareStatement("SELECT * FROM tenant_login");
            rs = ps.executeQuery();
            found = false;
            while (rs.next()) {
                found = true;
                System.out.printf("Login: [%d] User: %s | Pass: %s (Linked to Tenant ID: %d)\n", 
                    rs.getInt("login_id"), 
                    rs.getString("username"),
                    rs.getString("password"),
                    rs.getInt("tenant_id"));
            }
            if (!found) System.out.println("⚠️ TABLE 'tenant_login' IS EMPTY.");
            
        } catch (Exception e) {
            System.out.println("❌ CONNECTION FAILED");
            e.printStackTrace();
        }
        System.out.println("==============================================");
    }

    private static void checkTable(Connection con, String tableName) {
        try {
            PreparedStatement ps = con.prepareStatement("SELECT COUNT(*) FROM " + tableName);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                System.out.println("Table '" + tableName + "' has " + rs.getInt(1) + " rows.");
            }
        } catch (Exception e) {
            System.out.println("❌ Failed to query table: " + tableName);
        }
    }
}
