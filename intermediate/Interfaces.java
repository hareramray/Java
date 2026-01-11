/**
 * INTERFACES IN JAVA - Interface declaration, implementation, default/static methods
 * @author Java Learning Collection
 */
public class Interfaces {

    public static void main(String[] args) {
        
        // ==================== BASIC INTERFACE USAGE ====================
        System.out.println("=== BASIC INTERFACE USAGE ===");
        
        Drawable circle = new DrawableCircle(5);
        Drawable rectangle = new DrawableRectangle(4, 6);
        
        circle.draw();
        rectangle.draw();
        
        // ==================== MULTIPLE INTERFACES ====================
        System.out.println("\n=== MULTIPLE INTERFACES ===");
        
        SmartDevice phone = new SmartPhone("iPhone 15");
        phone.turnOn();
        phone.connect();
        phone.sendData("Hello World");
        phone.turnOff();
        
        // ==================== DEFAULT METHODS ====================
        System.out.println("\n=== DEFAULT METHODS ===");
        
        Logger consoleLogger = new ConsoleLogger();
        Logger fileLogger = new FileLogger();
        
        consoleLogger.log("This is a message");
        consoleLogger.logWarning("This is a warning");
        
        fileLogger.log("This goes to file");
        fileLogger.logError("Critical error!");
        
        // ==================== STATIC METHODS ====================
        System.out.println("\n=== STATIC METHODS ===");
        
        System.out.println("Logger version: " + Logger.getVersion());
        Validator.validateEmail("test@email.com");
        Validator.validateEmail("invalid-email");
        
        // ==================== FUNCTIONAL INTERFACES ====================
        System.out.println("\n=== FUNCTIONAL INTERFACES ===");
        
        // Lambda expression with functional interface
        Calculator add = (a, b) -> a + b;
        Calculator multiply = (a, b) -> a * b;
        
        System.out.println("10 + 5 = " + add.calculate(10, 5));
        System.out.println("10 * 5 = " + multiply.calculate(10, 5));
        
        // ==================== INTERFACE INHERITANCE ====================
        System.out.println("\n=== INTERFACE INHERITANCE ===");
        
        AdvancedPrinter printer = new ModernPrinter();
        printer.print("Document");
        printer.scan();
        printer.fax("12345", "Contract");
        
        // ==================== MARKER INTERFACE ====================
        System.out.println("\n=== MARKER INTERFACE ===");
        
        Object premium = new PremiumUser("Alice");
        Object regular = new RegularUser("Bob");
        
        processUser(premium);
        processUser(regular);
        
        System.out.println("\n=== EXERCISES ===");
        System.out.println("1. Create Comparable interface for sorting");
        System.out.println("2. Create Repository interface with CRUD methods");
        System.out.println("3. Create Plugin interface with default methods");
    }
    
    static void processUser(Object user) {
        if (user instanceof Premium) {
            System.out.println(user + " gets premium features!");
        } else {
            System.out.println(user + " is a regular user.");
        }
    }
}

// ==================== BASIC INTERFACE ====================

interface Drawable {
    void draw();
    
    // Constant (public static final by default)
    String DEFAULT_COLOR = "Black";
}

class DrawableCircle implements Drawable {
    private double radius;
    
    public DrawableCircle(double radius) {
        this.radius = radius;
    }
    
    @Override
    public void draw() {
        System.out.println("Drawing circle with radius " + radius);
    }
}

class DrawableRectangle implements Drawable {
    private double width, height;
    
    public DrawableRectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }
    
    @Override
    public void draw() {
        System.out.println("Drawing rectangle " + width + "x" + height);
    }
}

// ==================== MULTIPLE INTERFACES ====================

interface Switchable {
    void turnOn();
    void turnOff();
}

interface Connectable {
    void connect();
    void disconnect();
    void sendData(String data);
}

interface SmartDevice extends Switchable, Connectable {
    // Combines both interfaces
}

class SmartPhone implements SmartDevice {
    private String model;
    
    public SmartPhone(String model) {
        this.model = model;
    }
    
    @Override
    public void turnOn() {
        System.out.println(model + " turning on...");
    }
    
    @Override
    public void turnOff() {
        System.out.println(model + " shutting down...");
    }
    
    @Override
    public void connect() {
        System.out.println(model + " connected to WiFi");
    }
    
    @Override
    public void disconnect() {
        System.out.println(model + " disconnected");
    }
    
    @Override
    public void sendData(String data) {
        System.out.println(model + " sending: " + data);
    }
}

// ==================== DEFAULT AND STATIC METHODS ====================

interface Logger {
    void log(String message);
    
    // Default method (Java 8+)
    default void logWarning(String message) {
        log("[WARNING] " + message);
    }
    
    default void logError(String message) {
        log("[ERROR] " + message);
    }
    
    // Static method (Java 8+)
    static String getVersion() {
        return "Logger v1.0";
    }
}

class ConsoleLogger implements Logger {
    @Override
    public void log(String message) {
        System.out.println("CONSOLE: " + message);
    }
}

class FileLogger implements Logger {
    @Override
    public void log(String message) {
        System.out.println("FILE: " + message);
    }
    
    // Override default method
    @Override
    public void logError(String message) {
        log("[CRITICAL] " + message);
    }
}

// ==================== STATIC METHODS IN INTERFACE ====================

interface Validator {
    static void validateEmail(String email) {
        if (email.contains("@")) {
            System.out.println(email + " is valid");
        } else {
            System.out.println(email + " is invalid");
        }
    }
}

// ==================== FUNCTIONAL INTERFACE ====================

@FunctionalInterface
interface Calculator {
    int calculate(int a, int b);  // Single abstract method
    
    // Default methods are allowed
    default void printResult(int a, int b) {
        System.out.println("Result: " + calculate(a, b));
    }
}

// ==================== INTERFACE INHERITANCE ====================

interface Printable {
    void print(String content);
}

interface Scannable {
    void scan();
}

interface AdvancedPrinter extends Printable, Scannable {
    void fax(String number, String content);
}

class ModernPrinter implements AdvancedPrinter {
    @Override
    public void print(String content) {
        System.out.println("Printing: " + content);
    }
    
    @Override
    public void scan() {
        System.out.println("Scanning document...");
    }
    
    @Override
    public void fax(String number, String content) {
        System.out.println("Faxing to " + number + ": " + content);
    }
}

// ==================== MARKER INTERFACE ====================

interface Premium {
    // No methods - just marks a type
}

class PremiumUser implements Premium {
    private String name;
    public PremiumUser(String name) { this.name = name; }
    @Override public String toString() { return name; }
}

class RegularUser {
    private String name;
    public RegularUser(String name) { this.name = name; }
    @Override public String toString() { return name; }
}
