package Assignment1;

import java.time.LocalDate;

public class Payment {
    private String paymentId;
    private double amount;
    private boolean successful;
    private LocalDate paymentDate;

    public Payment(String paymentId, double amount) {
        this.paymentId = paymentId;
        this.amount = amount;
    }

    public boolean processPayment() {
        // In real app, payment gateway integration happens here.
        successful = true;
        paymentDate = LocalDate.now();
        System.out.println("Payment Successful for amount: Rs." + amount);
        return successful;
    }

    public boolean isSuccessful() { return successful; }
}
