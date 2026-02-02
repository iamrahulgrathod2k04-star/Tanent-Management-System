package dao;

import model.Tenant;
import java.util.List;

public interface TenantDAO {

    int addTenant(Tenant tenant);

    List<Tenant> getAllTenants();

    Tenant getTenantById(int tenantId);

    boolean updateTenant(Tenant tenant);

    boolean deleteTenant(int tenantId);
}
