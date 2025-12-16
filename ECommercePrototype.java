import java.util.*;
import java.util.List;
import java.awt.*;
import java.io.*;
import javax.swing.*;

public class ECommercePrototype {
	
    public static void main(String[] args) {
    	
    	// JFrame window intitializes on runtime
    	
        JFrame frame = new JFrame("E-Commerce Prototype");
        frame.setLayout(new FlowLayout()); // this sets the layout within the window
        frame.setSize(1000, 700); // sets window size
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // program terminates when window is closed
        frame.setVisible(true);
    	
        // Product list - creates an array list of products that can be used
        
        List<Product> products = new ArrayList<>();
        products.add(new Electronics("Laptop", 1200.00, 24));
        products.add(new Clothing("T-Shirt", 25.00, "M", "Cotton"));
        products.add(new Grocery("Milk", 3.50, "2025-12-20"));
        products.add(new Electronics("Smartphone", 800.00, 12));
        products.add(new Clothing("Jeans", 50.00, "L", "Denim"));

        // Registration - registration form for users and admins
        
    	JButton registerUserButton = new JButton("Register User");
    	JButton registerAdminButton = new JButton("Register Admin");
    	frame.add(registerUserButton);
    	frame.add(registerAdminButton);
        
        registerUserButton.addActionListener(e -> { // waits for the user to click the button then they're prompted to type a username
    	    Customer customer = new Customer(JOptionPane.showInputDialog("Username"));
            JLabel welcomeUser = new JLabel("Welcome " + customer);
            frame.add(welcomeUser);
            frame.remove(registerUserButton);
            frame.remove(registerAdminButton);
    	});
        
        registerAdminButton.addActionListener(e -> { // waits for the admin to click the button then they're prompted to type a username
    	    Admin admin = new Admin(JOptionPane.showInputDialog("Username"));
            JLabel welcomeUser = new JLabel("Welcome " + admin);
            frame.add(welcomeUser);
            frame.remove(registerUserButton);
            frame.remove(registerAdminButton);
    	});


        // Customer adds products to cart
        
        JButton showCart = new JButton("Cart");
        JButton add0ToCart = new JButton("Add 'Laptop' to Cart");
        JButton add1ToCart = new JButton("Add 'T-Shirt' to Cart");
        JButton add2ToCart = new JButton("Add 'Milk' to Cart");
        JButton add3ToCart = new JButton("Add 'Smartphone' to Cart");
        JButton add4ToCart = new JButton("Add 'Jeans' to Cart");
        
        List<Product> cart = new ArrayList<>();
        
        add0ToCart.addActionListener(e -> {
        	cart.add(products.get(0));
        	JOptionPane.showMessageDialog(add0ToCart, "'Laptop' added to cart");
        });
        add1ToCart.addActionListener(e -> {
        	cart.add(products.get(1));
        	JOptionPane.showMessageDialog(add1ToCart, "'T-Shirt' added to cart");
        });
        add2ToCart.addActionListener(e -> {
        	cart.add(products.get(2));
        	JOptionPane.showMessageDialog(add2ToCart, "'Milk' added to cart");
        });
        add3ToCart.addActionListener(e -> {
        	cart.add(products.get(3));
        	JOptionPane.showMessageDialog(add3ToCart, "'Smartphone' added to cart");
        });
        add4ToCart.addActionListener(e -> {
        	cart.add(products.get(4));
        	JOptionPane.showMessageDialog(add4ToCart, "'Jeans' added to cart");
        });

        // "Select a value 1-5 \nLaptop - 1 \nT-Shirt - 2 \nMilk - 3 \nSmartphone - 4 \nJeans - 5"
        showCart.addActionListener(e -> {
        	JOptionPane.showMessageDialog(showCart, cart);
        });
        
        frame.add(showCart);
        frame.add(add0ToCart);
        frame.add(add1ToCart);
        frame.add(add2ToCart);
        frame.add(add3ToCart);
        frame.add(add4ToCart);

        // Create order
        Order order = new Order(cart);

        // Display subtotal, tax, shipping, and total
        
        JButton showOrder = new JButton("Order");
        
        showOrder.addActionListener(e -> {
        	JOptionPane.showMessageDialog(showOrder, 
        		"Subtotal: $" + order.calculateSubtotal() + "\n" +
        	    "Tax (10%): $" + order.applyTax(0.10) + "\n" +
        	    "Shipping: $" + order.applyShipping(15.00) + "\n" +
        	    "Total: $" + order.calculateTotal(0.10, 15.00)
        	    
        		);
        });
        
        frame.add(showOrder);

        // Filtering products by category
        
        JButton showElectronicsOnly = new JButton("Show Electronics");
        JButton showClothingOnly = new JButton("Show Clothes");
        JButton showGroceryOnly = new JButton("Show Groceries");
        JButton showPrice = new JButton("Show Price");
        
        showElectronicsOnly.addActionListener(e -> {
        	List<Product> electronicsOnly = products.stream()
        			.filter(p -> p instanceof Electronics)
        			.toList();
        	electronicsOnly.forEach(p -> System.out.println(p.getName() + " - $" + p.getPrice()));
        	JOptionPane.showMessageDialog(showElectronicsOnly, electronicsOnly);
        });

        frame.add(showElectronicsOnly);
        
        showClothingOnly.addActionListener(e -> {
        	List<Product> clothingOnly = products.stream()
        			.filter(p -> p instanceof Clothing)
        			.toList();
        	clothingOnly.forEach(p -> System.out.println(p.getName() + " - $" + p.getPrice()));
        	JOptionPane.showMessageDialog(showClothingOnly, clothingOnly);
        });

        frame.add(showClothingOnly);
        
        showGroceryOnly.addActionListener(e -> {
        	List<Product> groceryOnly = products.stream()
        			.filter(p -> p instanceof Grocery)
        			.toList();
        	groceryOnly.forEach(p -> System.out.println(p.getName() + " - $" + p.getPrice()));
        	JOptionPane.showMessageDialog(showGroceryOnly, groceryOnly);
        });

        frame.add(showGroceryOnly);
        
        // Searching for a product by name
        JButton search = new JButton("Search");
        
        search.addActionListener(e -> { 
        	Product found = products.stream()
        			.filter(p -> p.getName().equalsIgnoreCase(JOptionPane.showInputDialog("Search for item: ")))
        			.findFirst()
        			.orElse(null);
        	System.out.println("\nSearch Result: " + (found != null ? found.getName() : "Not Found"));
        });
        
        frame.add(search);
    }
}

class Product {
    String name;
    double price;

    Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
}

class Electronics extends Product {
    int warrantyMonths;
    Electronics(String name, double price, int warrantyMonths) {
        super(name, price);
        this.warrantyMonths = warrantyMonths;
    }
}

class Clothing extends Product {
    String size;
    String material;
    Clothing(String name, double price, String size, String material) {
        super(name, price);
        this.size = size;
        this.material = material;
    }
}

class Grocery extends Product {
    String expiryDate;
    Grocery(String name, double price, String expiryDate) {
        super(name, price);
        this.expiryDate = expiryDate;
    }
}

class User {
    String username;
    User(String username) { this.username = username; }
}

class Customer extends User {
    Customer(String username) { super(username); }
}

class Admin extends User {
    Admin(String username) { super(username); }
}

class Order {
    List<Product> cart;

    Order(List<Product> cart) {
        this.cart = cart;
    }

    public double calculateSubtotal() {
        return cart.stream().mapToDouble(Product::getPrice).sum();
    }

    public double applyTax(double taxRate) {
        return calculateSubtotal() * taxRate;
    }

    public double applyShipping(double shippingFee) {
        return shippingFee;
    }

    public double calculateTotal(double taxRate, double shippingFee) {
        return calculateSubtotal() + applyTax(taxRate) + applyShipping(shippingFee);
    }
}