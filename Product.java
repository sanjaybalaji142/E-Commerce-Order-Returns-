package Assignment1;

public class Product {
    private String productId;
    private String name;
    private String description;
    private double price;
    private int stock;

    public Product(String productId, String name, String description, double price, int stock) {
        this.productId = productId;
        this.name = name;
        this.description = description;
        this.price = price;
        this.stock = stock;
    }

    public String getProductId() { return productId; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }

    public boolean reduceStock(int qty) {
        if (stock >= qty) {
            stock -= qty;
            return true;
        }
        return false;
    }

    public void increaseStock(int qty) {
        stock += qty;
    }

    @Override
    public String toString() {
        return productId + " | " + name + " | Rs." + price + " | Stock: " + stock;
    }
}
