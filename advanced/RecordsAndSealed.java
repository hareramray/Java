/**
 * ============================================================================
 * RECORDS AND SEALED CLASSES - Modern Java Features
 * ============================================================================
 * Java 14+ Records, Sealed Classes, Pattern Matching features.
 * 
 * @author Hareram Ray
 * @version 1.0
 * @since 2026-01-11
 */
import java.util.*;
import java.time.*;

public class RecordsAndSealed {

    public static void main(String[] args) {
        
        // =====================================================================
        // SECTION 1: BASIC RECORDS
        // =====================================================================
        System.out.println("=".repeat(60));
        System.out.println("SECTION 1: BASIC RECORDS (Java 14+)");
        System.out.println("=".repeat(60));
        
        // Creating records
        Point p1 = new Point(3, 4);
        Point p2 = new Point(3, 4);
        Point p3 = new Point(5, 6);
        
        // Automatic accessors (not getters)
        System.out.println("Point: (" + p1.x() + ", " + p1.y() + ")");
        
        // Automatic toString
        System.out.println("toString: " + p1);
        
        // Automatic equals
        System.out.println("p1.equals(p2): " + p1.equals(p2));
        System.out.println("p1.equals(p3): " + p1.equals(p3));
        
        // Automatic hashCode
        System.out.println("p1.hashCode(): " + p1.hashCode());
        System.out.println("p2.hashCode(): " + p2.hashCode());
        
        // Records in collections
        Set<Point> points = new HashSet<>();
        points.add(p1);
        points.add(p2);  // Duplicate
        points.add(p3);
        System.out.println("Set (unique): " + points);
        
        // =====================================================================
        // SECTION 2: RECORDS WITH VALIDATION
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 2: RECORDS WITH VALIDATION");
        System.out.println("=".repeat(60));
        
        // Compact constructor for validation
        Person person = new Person("Alice", 25);
        System.out.println("Person: " + person);
        
        try {
            Person invalid = new Person("", -5);
        } catch (IllegalArgumentException e) {
            System.out.println("Validation caught: " + e.getMessage());
        }
        
        // Range record with computed field
        Range range = new Range(5, 15);
        System.out.println("Range: " + range);
        System.out.println("Range length: " + range.length());
        System.out.println("Contains 10: " + range.contains(10));
        
        // =====================================================================
        // SECTION 3: RECORDS WITH ADDITIONAL METHODS
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 3: RECORDS WITH METHODS");
        System.out.println("=".repeat(60));
        
        Circle circle = new Circle(new Point(0, 0), 5.0);
        System.out.println("Circle: " + circle);
        System.out.println("Area: " + circle.area());
        System.out.println("Circumference: " + circle.circumference());
        System.out.println("Contains (2, 2): " + circle.contains(new Point(2, 2)));
        
        // With transformations
        Circle moved = circle.moveBy(10, 10);
        System.out.println("Moved circle: " + moved);
        
        Circle scaled = circle.scale(2);
        System.out.println("Scaled circle: " + scaled);
        
        // =====================================================================
        // SECTION 4: SEALED CLASSES
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 4: SEALED CLASSES (Java 17+)");
        System.out.println("=".repeat(60));
        
        // Sealed class restricts which classes can extend it
        Shape shape1 = new Rectangle(4, 5);
        Shape shape2 = new Square(4);
        Shape shape3 = new Triangle(3, 4, 5);
        
        List<Shape> shapes = List.of(shape1, shape2, shape3);
        
        for (Shape shape : shapes) {
            System.out.println(shape.getClass().getSimpleName() + 
                " area: " + shape.area());
        }
        
        // =====================================================================
        // SECTION 5: PATTERN MATCHING FOR INSTANCEOF
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 5: PATTERN MATCHING (Java 16+)");
        System.out.println("=".repeat(60));
        
        // Old way
        Object obj = "Hello World";
        if (obj instanceof String) {
            String s = (String) obj;
            System.out.println("Old way: " + s.toUpperCase());
        }
        
        // New way (pattern matching)
        if (obj instanceof String s) {
            System.out.println("New way: " + s.toUpperCase());
        }
        
        // With negation
        Object maybeNumber = 42;
        if (!(maybeNumber instanceof Integer i)) {
            System.out.println("Not an integer");
        } else {
            System.out.println("Integer value: " + (i * 2));
        }
        
        // Pattern matching with sealed classes
        for (Shape shape : shapes) {
            String description = describeShape(shape);
            System.out.println(description);
        }
        
        // =====================================================================
        // SECTION 6: PATTERN MATCHING FOR SWITCH (Java 21+)
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 6: SWITCH PATTERN MATCHING");
        System.out.println("=".repeat(60));
        
        // Pattern matching in switch
        for (Shape shape : shapes) {
            double area = calculateArea(shape);
            System.out.println(shape.getClass().getSimpleName() + " area: " + area);
        }
        
        // With guards
        for (Shape shape : shapes) {
            String size = classifySize(shape);
            System.out.println(shape.getClass().getSimpleName() + " is " + size);
        }
        
        // =====================================================================
        // SECTION 7: RECORD PATTERNS (Java 21+)
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 7: RECORD PATTERNS");
        System.out.println("=".repeat(60));
        
        // Destructuring records
        Point point = new Point(10, 20);
        if (point instanceof Point(int x, int y)) {
            System.out.println("Destructured: x=" + x + ", y=" + y);
        }
        
        // Nested record patterns
        ColoredPoint cp = new ColoredPoint(new Point(5, 5), "red");
        if (cp instanceof ColoredPoint(Point(int x, int y), String color)) {
            System.out.println("Nested: x=" + x + ", y=" + y + ", color=" + color);
        }
        
        // In switch
        Object mixed = new ColoredPoint(new Point(1, 2), "blue");
        String result = switch (mixed) {
            case Point(int x, int y) -> "Point at (" + x + "," + y + ")";
            case ColoredPoint(Point(int x, int y), String c) -> 
                c + " point at (" + x + "," + y + ")";
            default -> "Unknown";
        };
        System.out.println("Switch result: " + result);
        
        // =====================================================================
        // SECTION 8: PRACTICAL RECORD EXAMPLES
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 8: PRACTICAL EXAMPLES");
        System.out.println("=".repeat(60));
        
        // DTOs (Data Transfer Objects)
        UserDTO user = new UserDTO("u123", "alice@email.com", "Alice", true);
        System.out.println("User DTO: " + user);
        
        // API Response wrapper
        ApiResponse<UserDTO> response = new ApiResponse<>(true, user, null);
        System.out.println("API Response: " + response);
        
        // Result type (like Either)
        Result<Integer, String> success = Result.success(42);
        Result<Integer, String> failure = Result.failure("Error occurred");
        
        System.out.println("Success: " + success);
        System.out.println("Failure: " + failure);
        
        success.fold(
            val -> System.out.println("Got value: " + val),
            err -> System.out.println("Got error: " + err)
        );
        
        // Event records
        Event loginEvent = new LoginEvent("user123", Instant.now(), "192.168.1.1");
        Event purchaseEvent = new PurchaseEvent("user123", Instant.now(), "item456", 99.99);
        
        processEvent(loginEvent);
        processEvent(purchaseEvent);
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("PROGRAM COMPLETE");
        System.out.println("=".repeat(60));
    }
    
    static String describeShape(Shape shape) {
        if (shape instanceof Rectangle r) {
            return "Rectangle: " + r.width() + "x" + r.height();
        } else if (shape instanceof Square s) {
            return "Square: " + s.side() + "x" + s.side();
        } else if (shape instanceof Triangle t) {
            return "Triangle: sides " + t.a() + "," + t.b() + "," + t.c();
        }
        return "Unknown shape";
    }
    
    static double calculateArea(Shape shape) {
        return switch (shape) {
            case Rectangle r -> r.width() * r.height();
            case Square s -> s.side() * s.side();
            case Triangle t -> {
                double p = (t.a() + t.b() + t.c()) / 2;
                yield Math.sqrt(p * (p - t.a()) * (p - t.b()) * (p - t.c()));
            }
        };
    }
    
    static String classifySize(Shape shape) {
        return switch (shape) {
            case Rectangle r when r.area() > 50 -> "large rectangle";
            case Rectangle r -> "small rectangle";
            case Square s when s.area() > 25 -> "large square";
            case Square s -> "small square";
            case Triangle t -> "triangle";
        };
    }
    
    static void processEvent(Event event) {
        switch (event) {
            case LoginEvent(String user, Instant time, String ip) -> 
                System.out.println("Login: " + user + " from " + ip);
            case PurchaseEvent(String user, Instant time, String item, double amount) -> 
                System.out.println("Purchase: " + user + " bought " + item + " for $" + amount);
        }
    }
}

// ============================================================================
// RECORDS
// ============================================================================

record Point(int x, int y) {
    // Can add static fields and methods
    static Point ORIGIN = new Point(0, 0);
    
    // Can add instance methods
    public double distanceTo(Point other) {
        return Math.sqrt(Math.pow(other.x - x, 2) + Math.pow(other.y - y, 2));
    }
}

record Person(String name, int age) {
    // Compact constructor for validation
    public Person {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be blank");
        }
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative");
        }
    }
}

record Range(int start, int end) {
    public Range {
        if (start > end) {
            throw new IllegalArgumentException("start must be <= end");
        }
    }
    
    public int length() { return end - start; }
    public boolean contains(int value) { return value >= start && value <= end; }
}

record Circle(Point center, double radius) {
    public double area() { return Math.PI * radius * radius; }
    public double circumference() { return 2 * Math.PI * radius; }
    
    public boolean contains(Point p) {
        return center.distanceTo(p) <= radius;
    }
    
    public Circle moveBy(int dx, int dy) {
        return new Circle(new Point(center.x() + dx, center.y() + dy), radius);
    }
    
    public Circle scale(double factor) {
        return new Circle(center, radius * factor);
    }
}

record ColoredPoint(Point point, String color) {}

// ============================================================================
// SEALED CLASSES
// ============================================================================

sealed interface Shape permits Rectangle, Square, Triangle {
    double area();
}

record Rectangle(double width, double height) implements Shape {
    public double area() { return width * height; }
}

record Square(double side) implements Shape {
    public double area() { return side * side; }
}

record Triangle(double a, double b, double c) implements Shape {
    public double area() {
        double p = (a + b + c) / 2;
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }
}

// ============================================================================
// PRACTICAL RECORDS
// ============================================================================

record UserDTO(String id, String email, String name, boolean active) {}

record ApiResponse<T>(boolean success, T data, String error) {
    public static <T> ApiResponse<T> ok(T data) {
        return new ApiResponse<>(true, data, null);
    }
    
    public static <T> ApiResponse<T> error(String message) {
        return new ApiResponse<>(false, null, message);
    }
}

record Result<T, E>(T value, E error) {
    public boolean isSuccess() { return error == null; }
    
    public static <T, E> Result<T, E> success(T value) {
        return new Result<>(value, null);
    }
    
    public static <T, E> Result<T, E> failure(E error) {
        return new Result<>(null, error);
    }
    
    public void fold(java.util.function.Consumer<T> onSuccess, 
                     java.util.function.Consumer<E> onFailure) {
        if (isSuccess()) onSuccess.accept(value);
        else onFailure.accept(error);
    }
}

// Sealed interface for events
sealed interface Event permits LoginEvent, PurchaseEvent {}

record LoginEvent(String userId, Instant timestamp, String ipAddress) implements Event {}
record PurchaseEvent(String userId, Instant timestamp, String itemId, double amount) implements Event {}
