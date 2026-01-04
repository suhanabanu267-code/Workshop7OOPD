package Workshop7part3;


import java.util.List;

public class Customer {
    int customerId;
    String name;
    String email;
    String password;
    ShoppingCart cart = new ShoppingCart();

    public Customer(int id, String name, String email, String password) {
        this.customerId = id;
        this.name = name;
        this.email = email;
        this.password = password;
    }

    public void register() {
        System.out.println(name + " registered successfully.");
    }

    public void login() {
        System.out.println(name + " logged in.");
    }

    public void viewProducts(List<Product> products) {
        for (Product p : products) p.getDetails();
    }

    public void addToCart(Product product, int quantity) {
        cart.addProduct(product, quantity);
    }

    public void checkout() {
        System.out.println(name + " checked out. Total: " + cart.totalPrice);
    }

    public static void main(String[] args) {
        Product p1 = new Product(101, "Laptop", 50000, 10);
        Product p2 = new Product(102, "Phone", 20000, 5);

        Customer c = new Customer(1, "Suhana", "suhana@email.com", "pass123");
        c.register();
        c.login();
        c.viewProducts(List.of(p1, p2));
        c.addToCart(p1, 1);
        c.addToCart(p2, 2);
        c.cart.viewCartItems();
        c.checkout();
    }
}
