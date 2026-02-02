package controller;

import service.TenantLoginService;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

public class TenantLoginServlet extends HttpServlet {

    private TenantLoginService tenantService = new TenantLoginService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        int tenantId = tenantService.login(username, password);

        response.setContentType("text/plain");

        if (tenantId != -1) {
            HttpSession session = request.getSession();
            session.setAttribute("tenantId", tenantId);

            response.getWriter().write("success");
        } else {
            response.getWriter().write("fail");
        }
    }
}
