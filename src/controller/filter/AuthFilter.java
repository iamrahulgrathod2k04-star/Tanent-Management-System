package controller.filter;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class AuthFilter implements Filter {

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;

        String uri = request.getRequestURI();
        String ctx = request.getContextPath();
        HttpSession session = request.getSession(false);

        boolean loggedIn =
                session != null &&
                (session.getAttribute("admin") != null ||
                 session.getAttribute("tenantId") != null);

        // Detect AJAX request
        boolean isAjax = "XMLHttpRequest".equals(request.getHeader("X-Requested-With"));

        // ================= PUBLIC RESOURCES =================
        boolean isPublic =
                uri.equals(ctx + "/") ||
                uri.endsWith("index.html") ||
                uri.endsWith("adminLogin.html") ||
                uri.endsWith("tenantLogin.html") ||
                uri.endsWith("/adminLogin") ||
                uri.endsWith("/tenantLogin") ||
                uri.endsWith("/logout") ||
                uri.contains("/css/") ||
                uri.contains("/js/");

        // ================= BLOCK UNAUTH USERS =================
        if (!loggedIn && !isPublic) {

            // 🔴 IMPORTANT: do NOT redirect AJAX
            if (isAjax) {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                return;
            }

            response.sendRedirect(ctx + "/index.html");
            return;
        }

        // ================= ADMIN-ONLY PAGES =================
        if (
            uri.endsWith("adminDashboard.html") ||
            uri.endsWith("viewTenants.html") ||
            uri.endsWith("addTenant.html")
        ) {
            if (session == null || session.getAttribute("admin") == null) {
                response.sendRedirect(ctx + "/index.html");
                return;
            }
        }

        // ================= TENANT-ONLY PAGES =================
        if (uri.endsWith("tenantDashboard.html")) {
            if (session == null || session.getAttribute("tenantId") == null) {
                response.sendRedirect(ctx + "/index.html");
                return;
            }
        }

        chain.doFilter(req, res);
    }
}
