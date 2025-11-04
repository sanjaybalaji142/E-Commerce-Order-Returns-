package Assignment1;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private String orderId;
    private Customer customer;
    private List<OrderItem> items = new ArrayList<>();
    private LocalDate orderDate;
    private Payment payment;
    private Shipment shipment;

    public Order(String orderId, Customer customer) {
        this.orderId = orderId;
        this.customer = customer;
        this.orderDate = LocalDate.now();
    }

    public void addItem(Product product, int quantity) {
        items.add(new OrderItem(product, quantity));
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public boolean confirmOrder() {
        for (OrderItem item : items) {
            if (!item.getProduct().reduceStock(item.getQuantity())) {
                System.out.println("Insufficient stock for " + item.getProduct().getName());
                return false;
            }
        }
        return true;
    }

    public double calculateTotal() {
        double total = 0;
        for (OrderItem item : items) {
            total += item.getItemTotal();
        }
        return total;
    }

    public boolean makePayment(Payment payment) {
        if (payment.processPayment()) {
            this.payment = payment;
            return true;
        }
        return false;
    }

    public boolean shipOrder() {
        if (payment == null || !payment.isSuccessful()) {
            System.out.println("Payment not completed, cannot ship.");
            return false;
        }
        shipment = new Shipment("SHIP-" + orderId);
        return shipment.shipOrder();
    }
}
