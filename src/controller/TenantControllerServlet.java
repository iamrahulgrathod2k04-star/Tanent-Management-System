
package controller;

import model.Tenant;
import service.TenantService;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

public class TenantControllerServlet extends HttpServlet {

    private TenantService tenantService = new TenantService();

    // =========================
    // VIEW TENANTS (AJAX + XML)
    // =========================
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        String action = request.getParameter("action");

        if ("view".equals(action)) {

            response.setContentType("text/xml");
            response.setCharacterEncoding("UTF-8");

            List<Tenant> tenants = tenantService.getAllTenants();
            
            // 🔴 FALLBACK / DEMO DATA (If DB fails or is empty)
            if (tenants.isEmpty()) {
                System.out.println("⚠️ DB empty or failed. Returning DEMO tenant.");
                Tenant demo = new Tenant();
                demo.setTenantId(1);
                demo.setName("Demo User (DB Failed)");
                demo.setEmail("demo@example.com");
                demo.setPhone("999-999-9999");
                demo.setRoomNumber(101);
                demo.setRent(1000.0);
                demo.setStatus("ACTIVE");
                tenants.add(demo);
            }

            var out = response.getWriter();

            out.println("<tenants>");
            for (Tenant t : tenants) {
                out.println("<tenant>");
                out.println("<id>" + t.getTenantId() + "</id>");
                out.println("<name>" + t.getName() + "</name>");
                out.println("<email>" + t.getEmail() + "</email>");
                out.println("<phone>" + t.getPhone() + "</phone>");
                out.println("<room>" + t.getRoomNumber() + "</room>");
                out.println("<rent>" + t.getRent() + "</rent>");
                out.println("<status>" + t.getStatus() + "</status>");
                out.println("</tenant>");
            }
            out.println("</tenants>");
        }
    }

    // =========================
    // ADD / UPDATE / DELETE
    // =========================
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        String action = request.getParameter("action");
        response.setContentType("text/plain");

        // ADD TENANT
        if ("add".equals(action)) {

            Tenant tenant = new Tenant();
            tenant.setName(request.getParameter("name"));
            tenant.setEmail(request.getParameter("email"));
            tenant.setPhone(request.getParameter("phone"));
            try {
                tenant.setRoomNumber(Integer.parseInt(request.getParameter("room")));
                tenant.setRent(Double.parseDouble(request.getParameter("rent")));
            } catch (NumberFormatException e) {
                response.getWriter().write("Invalid number format");
                return;
            }
            tenant.setStatus("ACTIVE");
            
            String username = request.getParameter("username");
            String password = request.getParameter("password");

            boolean success;
            if (username != null && !username.isEmpty() && password != null && !password.isEmpty()) {
                success = tenantService.addTenant(tenant, username, password);
            } else {
                success = tenantService.addTenant(tenant);
            }
            
            response.getWriter().write(success ? "Tenant added" : "Add failed");
        }

        // UPDATE TENANT
        if ("update".equals(action)) {

            Tenant tenant = new Tenant();
            tenant.setTenantId(Integer.parseInt(request.getParameter("id")));
            tenant.setName(request.getParameter("name"));
            tenant.setEmail(request.getParameter("email"));
            tenant.setPhone(request.getParameter("phone"));
            tenant.setRoomNumber(Integer.parseInt(request.getParameter("room")));
            tenant.setRent(Double.parseDouble(request.getParameter("rent")));
            tenant.setStatus("ACTIVE");

            boolean updated = tenantService.updateTenant(tenant);
            response.getWriter().write(updated ? "Tenant updated" : "Update failed");
        }

        // DELETE TENANT
        if ("delete".equals(action)) {

            int id = Integer.parseInt(request.getParameter("id"));
            boolean deleted = tenantService.deleteTenant(id);
            response.getWriter().write(deleted ? "Tenant deleted" : "Delete failed");
        }
    }
}
