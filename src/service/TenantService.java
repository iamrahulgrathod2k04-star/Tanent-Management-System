package service;

import dao.TenantDAO;
import dao.TenantDAOImpl;
import model.Tenant;

import java.util.List;

public class TenantService {

    private TenantDAO tenantDAO = new TenantDAOImpl();
    private dao.TenantLoginDAO tenantLoginDAO = new dao.TenantLoginDAOImpl();

    public boolean addTenant(Tenant tenant) {
        // Legacy support or fallback
        return tenantDAO.addTenant(tenant) > 0;
    }

    public boolean addTenant(Tenant tenant, String username, String password) {
        int tenantId = tenantDAO.addTenant(tenant);
        if (tenantId != -1) {
            return tenantLoginDAO.createLogin(tenantId, username, password);
        }
        return false;
    }

    public List<Tenant> getAllTenants() {
        return tenantDAO.getAllTenants();
    }

    public Tenant getTenantById(int id) {
        return tenantDAO.getTenantById(id);
    }

    public boolean updateTenant(Tenant tenant) {
        return tenantDAO.updateTenant(tenant);
    }

    public boolean deleteTenant(int id) {
        return tenantDAO.deleteTenant(id);
    }
}
