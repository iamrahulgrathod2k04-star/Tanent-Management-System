package controller;

import model.Payment;
import service.PaymentService;

import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class PaymentControllerServlet extends HttpServlet {

    private PaymentService service = new PaymentService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        int tenantId = Integer.parseInt(req.getParameter("tenantId"));

        res.setContentType("text/xml");
        var out = res.getWriter();

        List<Payment> payments = service.getPayments(tenantId);

        out.println("<payments>");
        for (Payment p : payments) {
            out.println("<payment>");
            out.println("<id>" + p.getPaymentId() + "</id>");
            out.println("<amount>" + p.getAmount() + "</amount>");
            out.println("<date>" + p.getPaymentDate() + "</date>");
            out.println("<status>" + p.getStatus() + "</status>");
            out.println("</payment>");
        }
        out.println("</payments>");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        Payment p = new Payment();
        p.setTenantId(Integer.parseInt(req.getParameter("tenantId")));
        p.setAmount(Double.parseDouble(req.getParameter("amount")));
        p.setPaymentDate(req.getParameter("date"));
        p.setStatus("PAID");

        boolean ok = service.addPayment(p);
        res.getWriter().write(ok ? "Payment added" : "Failed");
    }
}
