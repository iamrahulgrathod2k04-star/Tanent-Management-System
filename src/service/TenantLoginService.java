package service;

import dao.TenantLoginDAO;
import dao.TenantLoginDAOImpl;

public class TenantLoginService {

    private TenantLoginDAO tenantDAO = new TenantLoginDAOImpl();

    public int login(String username, String password) {
        // 1. DEMO MODE (Priority Check)
        if ("tenant".equals(username) && "tenant123".equals(password)) {
             System.out.println("✅ DEMO MODE: TENANT LOGGED IN (DB Bypassed)");
             return 1; // Return dummy Tenant ID 1
        }
        
        // 2. Real Database Check
        try {
            return tenantDAO.validateTenant(username, password);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }
}
