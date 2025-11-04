package Assignment1;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class ReturnRequest {
    private String returnId;
    private Order order;
    private OrderItem orderItem;
    private int quantity;
    private LocalDate requestDate;
    private boolean approved;

    public ReturnRequest(String returnId, Order order, OrderItem orderItem, int quantity) {
        this.returnId = returnId;
        this.order = order;
        this.orderItem = orderItem;
        this.quantity = quantity;
        this.requestDate = LocalDate.now();
    }

    public boolean processReturn() {
        long days = ChronoUnit.DAYS.between(order.getOrderDate(), requestDate);
        if (days > 30) {
            System.out.println("Return rejected: window expired");
            return false;
        }
        if (quantity > orderItem.getQuantity()) {
            System.out.println("Return rejected: invalid quantity");
            return false;
        }
        orderItem.getProduct().increaseStock(quantity);
        approved = true;
        System.out.println("Return approved. Stock updated.");
        return true;
    }
}

