package Assignment1;

import java.util.*;

public class EcommerceMain {
    private static Scanner sc = new Scanner(System.in);
    private static Map<String, Product> products = new HashMap<>();
    private static Map<String, Customer> customers = new HashMap<>();
    private static Map<String, Order> orders = new HashMap<>();

    public static void main(String[] args) {
        boolean run = true;
        while (run) {
            System.out.println("\n===== E-Commerce Order & Returns System =====");
            System.out.println("1. Add Product");
            System.out.println("2. Add Customer");
            System.out.println("3. Place Order");
            System.out.println("4. Make Payment");
            System.out.println("5. Ship Order");
            System.out.println("6. Request Return");
            System.out.println("7. Display Products");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1": addProduct(); break;
                case "2": addCustomer(); break;
                case "3": placeOrder(); break;
                case "4": makePayment(); break;
                case "5": shipOrder(); break;
                case "6": requestReturn(); break;
                case "7": displayProducts(); break;
                case "8": run = false; break;
                default: System.out.println("Invalid option. Try again.");
            }
        }
        System.out.println("Exiting System...");
    }

    private static void addProduct() {
        System.out.print("Enter Product ID: ");
        String id = sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Description: ");
        String desc = sc.nextLine();
        System.out.print("Enter Price: ");
        double price = Double.parseDouble(sc.nextLine());
        System.out.print("Enter Stock: ");
        int stock = Integer.parseInt(sc.nextLine());

        Product p = new Product(id, name, desc, price, stock);
        products.put(id, p);
        System.out.println("✅ Product added: " + p);
    }

    private static void addCustomer() {
        System.out.print("Enter Customer ID: ");
        String id = sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        Customer c = new Customer(id, name, email);
        customers.put(id, c);
        System.out.println("✅ Customer added: " + c);
    }

    private static void placeOrder() {
        System.out.print("Enter Order ID: ");
        String orderId = sc.nextLine();
        System.out.print("Enter Customer ID: ");
        String customerId = sc.nextLine();
        Customer cust = customers.get(customerId);
        if (cust == null) {
            System.out.println("❌ Customer not found!");
            return;
        }

        Order order = new Order(orderId, cust);
        while (true) {
            System.out.print("Enter Product ID (or 'done' to finish): ");
            String pid = sc.nextLine();
            if (pid.equalsIgnoreCase("done")) break;

            Product p = products.get(pid);
            if (p == null) {
                System.out.println("❌ Product not found!");
                continue;
            }
            System.out.print("Enter Quantity: ");
            int qty = Integer.parseInt(sc.nextLine());
            order.addItem(p, qty);
        }

        if (order.confirmOrder()) {
            orders.put(orderId, order);
            System.out.println("✅ Order Confirmed! Total Amount: Rs." + order.calculateTotal());
        }
    }

    private static void makePayment() {
        System.out.print("Enter Order ID: ");
        String oid = sc.nextLine();
        Order order = orders.get(oid);
        if (order == null) {
            System.out.println("❌ Order not found!");
            return;
        }

        double amount = order.calculateTotal();
        Payment payment = new Payment("PAY-" + oid, amount);
        order.makePayment(payment);
    }

    private static void shipOrder() {
        System.out.print("Enter Order ID: ");
        String oid = sc.nextLine();
        Order order = orders.get(oid);
        if (order == null) {
            System.out.println("❌ Order not found!");
            return;
        }
        order.shipOrder();
    }

    private static void requestReturn() {
        System.out.print("Enter Order ID: ");
        String oid = sc.nextLine();
        Order order = orders.get(oid);
        if (order == null) {
            System.out.println("❌ Order not found!");
            return;
        }

        System.out.print("Enter Product ID to return: ");
        String pid = sc.nextLine();
        OrderItem selectedItem = null;
        for (OrderItem item : orderItems(order)) {
            if (item.getProduct().getProductId().equals(pid)) {
                selectedItem = item;
                break;
            }
        }

        if (selectedItem == null) {
            System.out.println("❌ Product not part of this order!");
            return;
        }

        System.out.print("Enter Return Quantity: ");
        int qty = Integer.parseInt(sc.nextLine());

        ReturnRequest rr = new ReturnRequest("RET-" + oid, order, selectedItem, qty);
        rr.processReturn();
    }

    private static void displayProducts() {
        System.out.println("\n--- Product List ---");
        for (Product p : products.values()) {
            System.out.println(p);
        }
    }

    private static List<OrderItem> orderItems(Order order) {
        try {
            java.lang.reflect.Field field = order.getClass().getDeclaredField("items");
            field.setAccessible(true);
            return (List<OrderItem>) field.get(order);
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}
