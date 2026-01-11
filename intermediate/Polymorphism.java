/**
 * POLYMORPHISM IN JAVA - Compile-time and Runtime Polymorphism
 * @author Java Learning Collection
 */
public class Polymorphism {

    public static void main(String[] args) {
        
        // ==================== COMPILE-TIME POLYMORPHISM (OVERLOADING) ====================
        System.out.println("=== METHOD OVERLOADING (Compile-time) ===");
        
        Calculator calc = new Calculator();
        
        // Same method name, different parameters
        System.out.println("add(5, 3) = " + calc.add(5, 3));
        System.out.println("add(5, 3, 2) = " + calc.add(5, 3, 2));
        System.out.println("add(5.5, 3.3) = " + calc.add(5.5, 3.3));
        System.out.println("add(\"Hello\", \"World\") = " + calc.add("Hello", "World"));
        
        // ==================== RUNTIME POLYMORPHISM (OVERRIDING) ====================
        System.out.println("\n=== METHOD OVERRIDING (Runtime) ===");
        
        // Parent reference, child object
        Shape shape1 = new Circle(5);
        Shape shape2 = new Rectangle(4, 6);
        Shape shape3 = new Triangle(3, 4);
        
        // Method called depends on actual object type (dynamic dispatch)
        System.out.println("Circle area: " + shape1.area());
        System.out.println("Rectangle area: " + shape2.area());
        System.out.println("Triangle area: " + shape3.area());
        
        shape1.draw();
        shape2.draw();
        shape3.draw();
        
        // ==================== POLYMORPHIC ARRAYS ====================
        System.out.println("\n=== POLYMORPHIC ARRAYS ===");
        
        Shape[] shapes = {
            new Circle(3),
            new Rectangle(5, 4),
            new Circle(7),
            new Triangle(6, 8)
        };
        
        double totalArea = 0;
        for (Shape s : shapes) {
            System.out.printf("%s: Area = %.2f%n", s.getClass().getSimpleName(), s.area());
            totalArea += s.area();
        }
        System.out.printf("Total area: %.2f%n", totalArea);
        
        // ==================== POLYMORPHISM WITH INTERFACES ====================
        System.out.println("\n=== INTERFACE POLYMORPHISM ===");
        
        Playable[] playlist = {
            new Song("Bohemian Rhapsody", "Queen", 354),
            new Podcast("Tech Talk", "Joe", 3600),
            new Song("Imagine", "John Lennon", 183)
        };
        
        for (Playable item : playlist) {
            item.play();
            item.pause();
            System.out.println("Duration: " + item.getDuration() + " seconds\n");
        }
        
        // ==================== COVARIANT RETURN TYPES ====================
        System.out.println("=== COVARIANT RETURN TYPES ===");
        
        AnimalFactory factory = new DogFactory();
        Animal animal = factory.create();
        animal.makeSound();
        
        factory = new CatFactory();
        animal = factory.create();
        animal.makeSound();
        
        System.out.println("\n=== EXERCISES ===");
        System.out.println("1. Create Payment classes (CreditCard, PayPal, Crypto)");
        System.out.println("2. Create Employee types with different salary calculations");
        System.out.println("3. Create a media player with different media types");
    }
}

// ==================== METHOD OVERLOADING ====================

class Calculator {
    // Overloaded methods - same name, different parameters
    
    public int add(int a, int b) {
        return a + b;
    }
    
    public int add(int a, int b, int c) {
        return a + b + c;
    }
    
    public double add(double a, double b) {
        return a + b;
    }
    
    public String add(String a, String b) {
        return a + " " + b;
    }
}

// ==================== METHOD OVERRIDING ====================

abstract class Shape {
    protected String color = "Black";
    
    // Abstract method - must be overridden
    public abstract double area();
    
    // Concrete method - can be overridden
    public void draw() {
        System.out.println("Drawing a " + color + " shape");
    }
}

class Circle extends Shape {
    private double radius;
    
    public Circle(double radius) {
        this.radius = radius;
        this.color = "Red";
    }
    
    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
    
    @Override
    public void draw() {
        System.out.println("Drawing a " + color + " circle with radius " + radius);
    }
}

class Rectangle extends Shape {
    private double width, height;
    
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
        this.color = "Blue";
    }
    
    @Override
    public double area() {
        return width * height;
    }
    
    @Override
    public void draw() {
        System.out.println("Drawing a " + color + " rectangle " + width + "x" + height);
    }
}

class Triangle extends Shape {
    private double base, height;
    
    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
        this.color = "Green";
    }
    
    @Override
    public double area() {
        return 0.5 * base * height;
    }
}

// ==================== INTERFACE POLYMORPHISM ====================

interface Playable {
    void play();
    void pause();
    int getDuration();
}

class Song implements Playable {
    private String title, artist;
    private int duration;
    
    public Song(String title, String artist, int duration) {
        this.title = title;
        this.artist = artist;
        this.duration = duration;
    }
    
    @Override
    public void play() {
        System.out.println("Playing song: " + title + " by " + artist);
    }
    
    @Override
    public void pause() {
        System.out.println("Pausing song: " + title);
    }
    
    @Override
    public int getDuration() {
        return duration;
    }
}

class Podcast implements Playable {
    private String title, host;
    private int duration;
    
    public Podcast(String title, String host, int duration) {
        this.title = title;
        this.host = host;
        this.duration = duration;
    }
    
    @Override
    public void play() {
        System.out.println("Playing podcast: " + title + " hosted by " + host);
    }
    
    @Override
    public void pause() {
        System.out.println("Pausing podcast: " + title);
    }
    
    @Override
    public int getDuration() {
        return duration;
    }
}

// ==================== COVARIANT RETURN TYPES ====================

abstract class Animal {
    public abstract void makeSound();
}

class DogAnimal extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Woof!");
    }
}

class CatAnimal extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Meow!");
    }
}

abstract class AnimalFactory {
    public abstract Animal create();
}

class DogFactory extends AnimalFactory {
    @Override
    public DogAnimal create() {  // Covariant return type (more specific)
        return new DogAnimal();
    }
}

class CatFactory extends AnimalFactory {
    @Override
    public CatAnimal create() {  // Covariant return type
        return new CatAnimal();
    }
}
