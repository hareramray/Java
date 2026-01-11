/**
 * OOP BASICS - Classes, Objects, Constructors, this keyword
 * @author Java Learning Collection
 */
public class OOPBasics {

    public static void main(String[] args) {
        
        // ==================== CREATING OBJECTS ====================
        System.out.println("=== CREATING OBJECTS ===");
        
        // Create objects using constructors
        Person person1 = new Person();  // Default constructor
        Person person2 = new Person("Alice", 25);  // Parameterized constructor
        Person person3 = new Person("Bob", 30, "bob@email.com");
        
        // Access instance methods
        person1.introduce();
        person2.introduce();
        person3.introduce();
        
        // ==================== WORKING WITH OBJECTS ====================
        System.out.println("\n=== WORKING WITH OBJECTS ===");
        
        // Modify object properties
        person1.setName("Charlie");
        person1.setAge(22);
        person1.introduce();
        
        // Get properties
        System.out.println("person2's age: " + person2.getAge());
        
        // ==================== STATIC VS INSTANCE ====================
        System.out.println("\n=== STATIC VS INSTANCE ===");
        
        // Static variable - shared across all instances
        System.out.println("Total persons created: " + Person.getPersonCount());
        
        // Static method call
        Person.displayClassName();
        
        // ==================== CONSTRUCTOR CHAINING ====================
        System.out.println("\n=== CONSTRUCTOR CHAINING ===");
        
        Car car = new Car("Toyota", "Camry", 2023, "Red");
        car.displayInfo();
        
        // ==================== OBJECT COMPARISON ====================
        System.out.println("\n=== OBJECT COMPARISON ===");
        
        Person p1 = new Person("Test", 25);
        Person p2 = new Person("Test", 25);
        Person p3 = p1;
        
        System.out.println("p1 == p2: " + (p1 == p2));       // false (different objects)
        System.out.println("p1 == p3: " + (p1 == p3));       // true (same reference)
        System.out.println("p1.equals(p2): " + p1.equals(p2)); // true (same content)
        
        System.out.println("\n=== EXERCISES ===");
        System.out.println("1. Create a BankAccount class with deposit/withdraw");
        System.out.println("2. Create a Rectangle class with area/perimeter");
        System.out.println("3. Create a Student class with grade calculation");
    }
}

/**
 * Person class demonstrating OOP basics
 */
class Person {
    // Instance variables
    private String name;
    private int age;
    private String email;
    
    // Static variable - shared across all instances
    private static int personCount = 0;
    
    // Default constructor
    public Person() {
        this.name = "Unknown";
        this.age = 0;
        this.email = "N/A";
        personCount++;
    }
    
    // Parameterized constructor
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
        this.email = "N/A";
        personCount++;
    }
    
    // Full constructor
    public Person(String name, int age, String email) {
        this.name = name;
        this.age = age;
        this.email = email;
        personCount++;
    }
    
    // Instance method
    public void introduce() {
        System.out.println("Hi, I'm " + name + ", " + age + " years old. Email: " + email);
    }
    
    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    
    // Static method
    public static int getPersonCount() { return personCount; }
    public static void displayClassName() {
        System.out.println("Class: Person");
    }
    
    // Override equals for content comparison
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Person person = (Person) obj;
        return age == person.age && name.equals(person.name);
    }
    
    // Override toString
    @Override
    public String toString() {
        return "Person{name='" + name + "', age=" + age + "}";
    }
}

/**
 * Car class demonstrating constructor chaining
 */
class Car {
    private String make;
    private String model;
    private int year;
    private String color;
    
    // Basic constructor
    public Car(String make, String model) {
        this.make = make;
        this.model = model;
        this.year = 2020;
        this.color = "Black";
    }
    
    // Constructor chaining with this()
    public Car(String make, String model, int year) {
        this(make, model);  // Call basic constructor
        this.year = year;
    }
    
    // Full constructor with chaining
    public Car(String make, String model, int year, String color) {
        this(make, model, year);  // Call previous constructor
        this.color = color;
    }
    
    public void displayInfo() {
        System.out.println(year + " " + make + " " + model + " (" + color + ")");
    }
}
