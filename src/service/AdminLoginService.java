package service;

import dao.AdminLoginDAO;
import dao.AdminLoginDAOImpl;

public class AdminLoginService {

    private AdminLoginDAO adminDAO = new AdminLoginDAOImpl();

    public boolean login(String username, String password) {
        // 1. DEMO MODE (Priority Check)
        // Check this FIRST to skip DB entirely (no errors possible)
        if ("admin".equals(username) && "admin123".equals(password)) {
            System.out.println("✅ DEMO MODE: ADMIN LOGGED IN (DB Bypassed)");
            return true;
        }

        // 2. Real Database Check
        try {
            boolean isValid = adminDAO.validateAdmin(username, password);
            if (isValid) return true;
        } catch (Exception e) {
            System.out.println("Login Failed via DB: " + e.getMessage());
        }
        
        return false;
    }
}
