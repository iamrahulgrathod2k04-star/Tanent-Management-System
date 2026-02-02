package controller;

import service.AdminLoginService;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

public class AdminLoginServlet extends HttpServlet {

    private AdminLoginService adminService = new AdminLoginService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
    	String username = request.getParameter("username").trim();
    	String password = request.getParameter("password").trim();
        try {
            boolean isValid = adminService.login(username, password);
            response.setContentType("text/plain");

            if (isValid) {
                HttpSession session = request.getSession();
                session.setAttribute("admin", username);
                System.out.println("DEBUG: Login Servlet Success"); // Debug print
                response.getWriter().write("success");
            } else {
                System.out.println("DEBUG: Login Servlet Invalid Credentials"); // Debug print
                response.getWriter().write("fail");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().write("error: " + e.getMessage());
        }
    }
}
