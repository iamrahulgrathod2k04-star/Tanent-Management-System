package service;

import dao.PaymentDAO;
import dao.PaymentDAOImpl;
import model.Payment;

import java.util.List;

public class PaymentService {

    private PaymentDAO dao = new PaymentDAOImpl();

    public boolean addPayment(Payment p) {
        return dao.addPayment(p);
    }

    public List<Payment> getPayments(int tenantId) {
        return dao.getPaymentsByTenant(tenantId);
    }
}
