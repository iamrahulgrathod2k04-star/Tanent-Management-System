package util;

import dao.TenantDAO;
import dao.TenantDAOImpl;
import dao.TenantLoginDAO;
import dao.TenantLoginDAOImpl;
import model.Tenant;

public class TestInsert {

    public static void main(String[] args) {
        System.out.println("========== CREATE DEMO USER TOOL ==========");

        TenantDAO tenantDAO = new TenantDAOImpl();
        TenantLoginDAO loginDAO = new TenantLoginDAOImpl();
        
        try {
            System.out.println("1. Creating 'Demo Tenant'...");
            
            Tenant t = new Tenant();
            t.setName("Demo Tenant");
            t.setEmail("demo@example.com");
            t.setPhone("9999999999");
            t.setRoomNumber(101);
            t.setRent(500.0);
            t.setStatus("ACTIVE");
            
            // This basic DAO always adds a NEW tenant, so we get a fresh ID
            int id = tenantDAO.addTenant(t);
            
            if (id != -1) {
                System.out.println("✅ Tenant Created. ID: " + id);
                
                System.out.println("2. Creating Login Credentials...");
                System.out.println("   Username: demo");
                System.out.println("   Password: 123");
                
                boolean loginCreated = loginDAO.createLogin(id, "demo", "123");
                
                if (loginCreated) {
                    System.out.println("✅ SUCCESS! Login Created.");
                    System.out.println("👉 You can now login with 'demo' / '123'");
                } else {
                    System.out.println("❌ Login Creation Failed! (Username 'demo' might already exist)");
                }
            } else {
                System.out.println("❌ Tenant Add Failed!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("==========================================");
    }
}
