import java.io.*;
import java.util.*;

// Product class
class Product {
    String name;
    double price;

    Product(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

// Base Customer class
class Customer {
    String name;

    Customer(String name) {
        this.name = name;
    }

    // Method to calculate total without discount
    public double calculateTotal(List<Product> cart) {
        double total = 0;
        for (Product p : cart) {
            total += p.price;
        }
        return total;
    }
}

// Derived class using Inheritance
class PremiumCustomer extends Customer {
    double discountRate;

    PremiumCustomer(String name, double discountRate) {
        super(name);
        this.discountRate = discountRate;
    }

    // Method overriding to apply discount
    @Override
    public double calculateTotal(List<Product> cart) {
        double total = super.calculateTotal(cart);
        double discount = total * (discountRate / 100);
        return total - discount;
    }
}

// ShoppingCart class
class ShoppingCart {
    List<Product> cart = new ArrayList<>();

    // Add product to cart
    public void addProduct(Product p) {
        cart.add(p);
        System.out.println(p.name + " added to cart.");
    }

    // Method Overloading: calculate total for normal customer
    public double calculateBill(Customer c) {
        return c.calculateTotal(cart);
    }

    // Method Overloading: calculate total for premium customer
    public double calculateBill(PremiumCustomer c) {
        return c.calculateTotal(cart);
    }

    // Save order details to file
    public void saveOrderToFile(Customer c, double total) {
        try (FileWriter fw = new FileWriter("order_details.txt", true);
             BufferedWriter bw = new BufferedWriter(fw)) {

            bw.write("Customer Name: " + c.name);
            bw.newLine();
            bw.write("Products:");
            bw.newLine();
            for (Product p : cart) {
                bw.write(" - " + p.name + ": ₹" + p.price);
                bw.newLine();
            }
            bw.write("Total Bill: ₹" + total);
            bw.newLine();
            bw.write("-----------------------------");
            bw.newLine();

            System.out.println("Order details saved successfully!");
        } catch (IOException e) {
            System.out.println("Error saving order: " + e.getMessage());
        }
    }
}

// Main class
public class OnlineShoppingCart {
    public static void main(String[] args) {
        // Create some products
        Product p1 = new Product("Laptop", 55000);
        Product p2 = new Product("Headphones", 2500);
        Product p3 = new Product("Mouse", 800);

        // Create customers
        Customer normalCustomer = new Customer("Aman");
        PremiumCustomer premiumCustomer = new PremiumCustomer("Riya", 10); // 10% discount

        // Create shopping cart
        ShoppingCart cart = new ShoppingCart();
        cart.addProduct(p1);
        cart.addProduct(p2);
        cart.addProduct(p3);

        System.out.println();

        // Calculate total for normal customer
        double total1 = cart.calculateBill(normalCustomer);
        System.out.println("Total for " + normalCustomer.name + ": ₹" + total1);

        // Calculate total for premium customer
        double total2 = cart.calculateBill(premiumCustomer);
        System.out.println("Total for " + premiumCustomer.name + " (Premium): ₹" + total2);

        // Save order to file
        cart.saveOrderToFile(premiumCustomer, total2);
    }
}
