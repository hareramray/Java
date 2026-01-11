/**
 * DESIGN PATTERNS IN JAVA - Singleton, Factory, Observer, Strategy
 * @author Java Learning Collection
 */
import java.util.*;

public class DesignPatterns {

    public static void main(String[] args) {
        
        // ==================== SINGLETON PATTERN ====================
        System.out.println("=== SINGLETON PATTERN ===");
        System.out.println("Ensures only one instance of a class exists");
        
        DatabaseConnection db1 = DatabaseConnection.getInstance();
        DatabaseConnection db2 = DatabaseConnection.getInstance();
        
        System.out.println("Same instance? " + (db1 == db2));
        db1.connect();
        
        // Thread-safe singleton
        Logger logger = Logger.getInstance();
        logger.log("Application started");
        
        // ==================== FACTORY PATTERN ====================
        System.out.println("\n=== FACTORY PATTERN ===");
        System.out.println("Creates objects without exposing creation logic");
        
        ShapeFactory factory = new ShapeFactory();
        
        Shape circle = factory.createShape("circle");
        Shape rectangle = factory.createShape("rectangle");
        Shape triangle = factory.createShape("triangle");
        
        circle.draw();
        rectangle.draw();
        triangle.draw();
        
        // ==================== ABSTRACT FACTORY ====================
        System.out.println("\n=== ABSTRACT FACTORY PATTERN ===");
        
        UIFactory windowsFactory = new WindowsUIFactory();
        UIFactory macFactory = new MacUIFactory();
        
        Button winButton = windowsFactory.createButton();
        Button macButton = macFactory.createButton();
        
        winButton.render();
        macButton.render();
        
        // ==================== BUILDER PATTERN ====================
        System.out.println("\n=== BUILDER PATTERN ===");
        System.out.println("Constructs complex objects step by step");
        
        Pizza pizza = new Pizza.Builder()
            .size("Large")
            .crust("Thin")
            .addTopping("Pepperoni")
            .addTopping("Mushrooms")
            .addTopping("Cheese")
            .build();
        
        System.out.println(pizza);
        
        // ==================== OBSERVER PATTERN ====================
        System.out.println("\n=== OBSERVER PATTERN ===");
        System.out.println("One-to-many dependency for notifications");
        
        NewsAgency agency = new NewsAgency();
        
        NewsSubscriber sub1 = new NewsSubscriber("Alice");
        NewsSubscriber sub2 = new NewsSubscriber("Bob");
        
        agency.subscribe(sub1);
        agency.subscribe(sub2);
        
        agency.publishNews("Breaking: Java 22 Released!");
        
        agency.unsubscribe(sub1);
        agency.publishNews("Update: New features announced");
        
        // ==================== STRATEGY PATTERN ====================
        System.out.println("\n=== STRATEGY PATTERN ===");
        System.out.println("Defines family of algorithms, encapsulates each");
        
        ShoppingCart cart = new ShoppingCart();
        cart.addItem("Laptop", 1000);
        cart.addItem("Mouse", 50);
        
        cart.setPaymentStrategy(new CreditCardPayment("1234-5678"));
        cart.checkout();
        
        cart.setPaymentStrategy(new PayPalPayment("user@email.com"));
        cart.checkout();
        
        // ==================== DECORATOR PATTERN ====================
        System.out.println("\n=== DECORATOR PATTERN ===");
        System.out.println("Adds behavior to objects dynamically");
        
        Coffee coffee = new SimpleCoffee();
        System.out.println(coffee.getDescription() + " - $" + coffee.getCost());
        
        coffee = new MilkDecorator(coffee);
        System.out.println(coffee.getDescription() + " - $" + coffee.getCost());
        
        coffee = new SugarDecorator(coffee);
        System.out.println(coffee.getDescription() + " - $" + coffee.getCost());
        
        System.out.println("\n=== EXERCISES ===");
        System.out.println("1. Implement a Command pattern for an editor");
        System.out.println("2. Create an Adapter for legacy code");
        System.out.println("3. Implement State pattern for a vending machine");
    }
}

// ==================== SINGLETON ====================

class DatabaseConnection {
    private static DatabaseConnection instance;
    
    private DatabaseConnection() {} // Private constructor
    
    public static synchronized DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }
    
    public void connect() {
        System.out.println("Database connected");
    }
}

// Thread-safe singleton with double-checked locking
class Logger {
    private static volatile Logger instance;
    
    private Logger() {}
    
    public static Logger getInstance() {
        if (instance == null) {
            synchronized (Logger.class) {
                if (instance == null) {
                    instance = new Logger();
                }
            }
        }
        return instance;
    }
    
    public void log(String message) {
        System.out.println("[LOG] " + message);
    }
}

// ==================== FACTORY ====================

interface Shape {
    void draw();
}

class Circle implements Shape {
    public void draw() { System.out.println("Drawing Circle"); }
}

class Rectangle implements Shape {
    public void draw() { System.out.println("Drawing Rectangle"); }
}

class Triangle implements Shape {
    public void draw() { System.out.println("Drawing Triangle"); }
}

class ShapeFactory {
    public Shape createShape(String type) {
        return switch (type.toLowerCase()) {
            case "circle" -> new Circle();
            case "rectangle" -> new Rectangle();
            case "triangle" -> new Triangle();
            default -> throw new IllegalArgumentException("Unknown shape: " + type);
        };
    }
}

// ==================== ABSTRACT FACTORY ====================

interface Button { void render(); }
interface UIFactory { Button createButton(); }

class WindowsButton implements Button {
    public void render() { System.out.println("Rendering Windows button"); }
}

class MacButton implements Button {
    public void render() { System.out.println("Rendering Mac button"); }
}

class WindowsUIFactory implements UIFactory {
    public Button createButton() { return new WindowsButton(); }
}

class MacUIFactory implements UIFactory {
    public Button createButton() { return new MacButton(); }
}

// ==================== BUILDER ====================

class Pizza {
    private String size;
    private String crust;
    private List<String> toppings;
    
    private Pizza(Builder builder) {
        this.size = builder.size;
        this.crust = builder.crust;
        this.toppings = builder.toppings;
    }
    
    @Override
    public String toString() {
        return size + " pizza with " + crust + " crust, toppings: " + toppings;
    }
    
    static class Builder {
        private String size = "Medium";
        private String crust = "Regular";
        private List<String> toppings = new ArrayList<>();
        
        public Builder size(String size) { this.size = size; return this; }
        public Builder crust(String crust) { this.crust = crust; return this; }
        public Builder addTopping(String topping) { 
            toppings.add(topping); return this; 
        }
        public Pizza build() { return new Pizza(this); }
    }
}

// ==================== OBSERVER ====================

interface Observer { void update(String news); }
interface Subject { 
    void subscribe(Observer o); 
    void unsubscribe(Observer o); 
    void notifyObservers(); 
}

class NewsAgency implements Subject {
    private List<Observer> observers = new ArrayList<>();
    private String news;
    
    public void subscribe(Observer o) { observers.add(o); }
    public void unsubscribe(Observer o) { observers.remove(o); }
    
    public void notifyObservers() {
        observers.forEach(o -> o.update(news));
    }
    
    public void publishNews(String news) {
        this.news = news;
        notifyObservers();
    }
}

class NewsSubscriber implements Observer {
    private String name;
    
    public NewsSubscriber(String name) { this.name = name; }
    
    public void update(String news) {
        System.out.println(name + " received: " + news);
    }
}

// ==================== STRATEGY ====================

interface PaymentStrategy { void pay(double amount); }

class CreditCardPayment implements PaymentStrategy {
    private String cardNumber;
    public CreditCardPayment(String card) { this.cardNumber = card; }
    public void pay(double amount) {
        System.out.println("Paid $" + amount + " with card " + cardNumber);
    }
}

class PayPalPayment implements PaymentStrategy {
    private String email;
    public PayPalPayment(String email) { this.email = email; }
    public void pay(double amount) {
        System.out.println("Paid $" + amount + " via PayPal (" + email + ")");
    }
}

class ShoppingCart {
    private List<Double> items = new ArrayList<>();
    private PaymentStrategy paymentStrategy;
    
    public void addItem(String name, double price) { items.add(price); }
    public void setPaymentStrategy(PaymentStrategy ps) { paymentStrategy = ps; }
    
    public void checkout() {
        double total = items.stream().mapToDouble(Double::doubleValue).sum();
        paymentStrategy.pay(total);
    }
}

// ==================== DECORATOR ====================

interface Coffee {
    String getDescription();
    double getCost();
}

class SimpleCoffee implements Coffee {
    public String getDescription() { return "Coffee"; }
    public double getCost() { return 2.0; }
}

abstract class CoffeeDecorator implements Coffee {
    protected Coffee coffee;
    public CoffeeDecorator(Coffee c) { this.coffee = c; }
}

class MilkDecorator extends CoffeeDecorator {
    public MilkDecorator(Coffee c) { super(c); }
    public String getDescription() { return coffee.getDescription() + " + Milk"; }
    public double getCost() { return coffee.getCost() + 0.5; }
}

class SugarDecorator extends CoffeeDecorator {
    public SugarDecorator(Coffee c) { super(c); }
    public String getDescription() { return coffee.getDescription() + " + Sugar"; }
    public double getCost() { return coffee.getCost() + 0.2; }
}
