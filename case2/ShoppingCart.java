package Workshop7part3;


import java.util.*;

public class ShoppingCart {
    Map<Product, Integer> cartItems = new HashMap<>();
    double totalPrice;

    public void addProduct(Product product, int quantity) {
        cartItems.put(product, cartItems.getOrDefault(product, 0) + quantity);
        calculateTotalPrice();
    }

    public void removeProduct(Product product) {
        cartItems.remove(product);
        calculateTotalPrice();
    }

    public void calculateTotalPrice() {
        totalPrice = 0;
        for (Map.Entry<Product, Integer> entry : cartItems.entrySet()) {
            totalPrice += entry.getKey().price * entry.getValue();
        }
    }

    public void viewCartItems() {
        for (Map.Entry<Product, Integer> entry : cartItems.entrySet()) {
            System.out.println("Product: " + entry.getKey().name + ", Quantity: " + entry.getValue());
        }
        System.out.println("Total Price: " + totalPrice);
    }

    public static void main(String[] args) {
        Product p1 = new Product(101, "Laptop", 50000, 10);
        Product p2 = new Product(102, "Phone", 20000, 5);

        ShoppingCart cart = new ShoppingCart();
        cart.addProduct(p1, 1);
        cart.addProduct(p2, 2);
        cart.viewCartItems();
        cart.removeProduct(p2);
        cart.viewCartItems();
    }
}
