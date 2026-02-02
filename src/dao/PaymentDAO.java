package dao;

import model.Payment;
import java.util.List;

public interface PaymentDAO {
    boolean addPayment(Payment payment);
    List<Payment> getPaymentsByTenant(int tenantId);
}
