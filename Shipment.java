package Assignment1;

import java.time.LocalDate;

public class Shipment {
    private String shipmentId;
    private boolean shipped;
    private LocalDate shippedDate;

    public Shipment(String shipmentId) {
        this.shipmentId = shipmentId;
    }

    public boolean shipOrder() {
        if (!shipped) {
            shipped = true;
            shippedDate = LocalDate.now();
            System.out.println("Order Shipped on " + shippedDate);
            return true;
        }
        return false;
    }

    public boolean isShipped() { return shipped; }
}
