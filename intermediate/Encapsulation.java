/**
 * ENCAPSULATION IN JAVA - Access Modifiers, Getters/Setters, Data Hiding
 * @author Java Learning Collection
 */
public class Encapsulation {

    public static void main(String[] args) {
        
        // ==================== ACCESS MODIFIERS ====================
        System.out.println("=== ACCESS MODIFIERS ===");
        System.out.println("public    - Accessible from anywhere");
        System.out.println("protected - Same package + subclasses");
        System.out.println("default   - Same package only");
        System.out.println("private   - Same class only");
        
        // ==================== ENCAPSULATION IN ACTION ====================
        System.out.println("\n=== ENCAPSULATION IN ACTION ===");
        
        Person person = new Person("Alice", 25, "alice@email.com");
        
        // Cannot access private fields directly
        // person.name = "Bob";  // Error!
        
        // Use public methods (getters/setters)
        System.out.println("Name: " + person.getName());
        System.out.println("Age: " + person.getAge());
        
        person.setAge(26);
        System.out.println("Updated Age: " + person.getAge());
        
        // Validation in setter
        person.setAge(-5);  // Invalid, will not change
        System.out.println("After invalid age: " + person.getAge());
        
        // ==================== IMMUTABLE CLASS ====================
        System.out.println("\n=== IMMUTABLE CLASS ===");
        
        ImmutableStudent student = new ImmutableStudent("Bob", 101, new String[]{"Math", "Science"});
        System.out.println(student);
        
        // Cannot modify after creation
        // student.name = "Charlie";  // Error: no setter
        
        // Defensive copy protects internal state
        String[] courses = student.getCourses();
        courses[0] = "Hacked!";  // Try to modify
        System.out.println("After modification attempt: " + student);
        
        // ==================== BUILDER PATTERN ====================
        System.out.println("\n=== BUILDER PATTERN ===");
        
        Computer computer = new Computer.Builder("Intel i7", "16GB")
            .storage("512GB SSD")
            .gpu("RTX 4060")
            .build();
        System.out.println(computer);
        
        Computer basicComputer = new Computer.Builder("Intel i3", "8GB")
            .build();
        System.out.println(basicComputer);
        
        // ==================== RECORD (Java 16+) ====================
        System.out.println("\n=== RECORD (Java 16+) ===");
        
        Point p1 = new Point(3, 4);
        Point p2 = new Point(3, 4);
        
        System.out.println("p1: " + p1);
        System.out.println("p1.x(): " + p1.x());
        System.out.println("p1.equals(p2): " + p1.equals(p2));
        System.out.println("Distance: " + p1.distanceFromOrigin());
        
        System.out.println("\n=== EXERCISES ===");
        System.out.println("1. Create BankAccount with balance validation");
        System.out.println("2. Create ImmutableUser class");
        System.out.println("3. Create Employee using builder pattern");
    }
}

// ==================== ENCAPSULATED CLASS ====================

class Person {
    // Private fields - cannot be accessed directly
    private String name;
    private int age;
    private String email;
    
    // Constructor
    public Person(String name, int age, String email) {
        this.name = name;
        setAge(age);  // Use setter for validation
        this.email = email;
    }
    
    // Getter - provides read access
    public String getName() {
        return name;
    }
    
    // Setter - provides write access with validation
    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        }
    }
    
    public int getAge() {
        return age;
    }
    
    public void setAge(int age) {
        // Validation logic
        if (age >= 0 && age <= 150) {
            this.age = age;
        } else {
            System.out.println("Invalid age: " + age);
        }
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        if (email != null && email.contains("@")) {
            this.email = email;
        }
    }
}

// ==================== IMMUTABLE CLASS ====================

final class ImmutableStudent {
    // Private final fields
    private final String name;
    private final int id;
    private final String[] courses;
    
    public ImmutableStudent(String name, int id, String[] courses) {
        this.name = name;
        this.id = id;
        // Defensive copy - don't store the original array
        this.courses = courses.clone();
    }
    
    // Only getters, no setters
    public String getName() { return name; }
    public int getId() { return id; }
    
    // Return copy to prevent modification
    public String[] getCourses() {
        return courses.clone();
    }
    
    @Override
    public String toString() {
        return "Student{name='" + name + "', id=" + id + 
               ", courses=" + java.util.Arrays.toString(courses) + "}";
    }
}

// ==================== BUILDER PATTERN ====================

class Computer {
    // Required parameters
    private final String cpu;
    private final String ram;
    
    // Optional parameters
    private final String storage;
    private final String gpu;
    
    private Computer(Builder builder) {
        this.cpu = builder.cpu;
        this.ram = builder.ram;
        this.storage = builder.storage;
        this.gpu = builder.gpu;
    }
    
    @Override
    public String toString() {
        return "Computer{cpu='" + cpu + "', ram='" + ram + 
               "', storage='" + storage + "', gpu='" + gpu + "'}";
    }
    
    // Static Builder class
    public static class Builder {
        private final String cpu;
        private final String ram;
        private String storage = "256GB";
        private String gpu = "Integrated";
        
        public Builder(String cpu, String ram) {
            this.cpu = cpu;
            this.ram = ram;
        }
        
        public Builder storage(String storage) {
            this.storage = storage;
            return this;
        }
        
        public Builder gpu(String gpu) {
            this.gpu = gpu;
            return this;
        }
        
        public Computer build() {
            return new Computer(this);
        }
    }
}

// ==================== RECORD (Java 16+) ====================

record Point(double x, double y) {
    // Compact constructor for validation
    public Point {
        if (Double.isNaN(x) || Double.isNaN(y)) {
            throw new IllegalArgumentException("Coordinates cannot be NaN");
        }
    }
    
    // Additional methods
    public double distanceFromOrigin() {
        return Math.sqrt(x * x + y * y);
    }
}
