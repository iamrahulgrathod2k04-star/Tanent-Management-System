package dao;

public interface TenantLoginDAO {
    int validateTenant(String username, String password);
    boolean createLogin(int tenantId, String username, String password);
}
