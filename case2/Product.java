package Workshop7part3;



public class Product {
    int productId;
    String name;
    double price;
    int stockQuantity;

    public Product(int productId, String name, double price, int stockQuantity) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    public void getDetails() {
        System.out.println("Product: " + name + ", Price: " + price + ", Stock: " + stockQuantity);
    }

    public boolean checkAvailability() {
        return stockQuantity > 0;
    }

    public static void main(String[] args) {
        Product p = new Product(101, "Laptop", 50000, 10);
        p.getDetails();
        System.out.println("Available: " + p.checkAvailability());
    }
}
