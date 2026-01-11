/**
 * INHERITANCE IN JAVA - extends, super, method overriding
 * @author Java Learning Collection
 */
public class Inheritance {

    public static void main(String[] args) {
        
        // ==================== BASIC INHERITANCE ====================
        System.out.println("=== BASIC INHERITANCE ===");
        
        Dog dog = new Dog("Buddy", 3, "Golden Retriever");
        dog.eat();      // Inherited from Animal
        dog.sleep();    // Inherited from Animal
        dog.bark();     // Dog's own method
        dog.displayInfo();
        
        System.out.println();
        
        Cat cat = new Cat("Whiskers", 2, true);
        cat.eat();      // Overridden method
        cat.meow();
        cat.displayInfo();
        
        // ==================== POLYMORPHISM PREVIEW ====================
        System.out.println("\n=== POLYMORPHISM PREVIEW ===");
        
        // Parent reference can hold child object
        Animal animal1 = new Dog("Rex", 5, "German Shepherd");
        Animal animal2 = new Cat("Luna", 1, false);
        
        animal1.eat();  // Calls Dog's eat()
        animal2.eat();  // Calls Cat's eat()
        
        // ==================== SUPER KEYWORD ====================
        System.out.println("\n=== SUPER KEYWORD ===");
        
        ElectricCar tesla = new ElectricCar("Tesla", "Model 3", 2023, 75);
        tesla.displayInfo();
        tesla.charge();
        
        // ==================== MULTILEVEL INHERITANCE ====================
        System.out.println("\n=== MULTILEVEL INHERITANCE ===");
        
        Puppy puppy = new Puppy("Max", 1, "Labrador", true);
        puppy.eat();
        puppy.bark();
        puppy.play();
        puppy.displayInfo();
        
        // ==================== INSTANCEOF CHECK ====================
        System.out.println("\n=== INSTANCEOF CHECK ===");
        
        Animal[] animals = {
            new Dog("Spot", 4, "Dalmatian"),
            new Cat("Kitty", 3, true),
            new Dog("Duke", 6, "Boxer")
        };
        
        for (Animal a : animals) {
            if (a instanceof Dog d) {
                d.bark();
            } else if (a instanceof Cat c) {
                c.meow();
            }
        }
        
        System.out.println("\n=== EXERCISES ===");
        System.out.println("1. Create Employee -> Manager hierarchy");
        System.out.println("2. Create Shape -> Circle, Rectangle classes");
        System.out.println("3. Create Vehicle -> Car, Motorcycle classes");
    }
}

// ==================== BASE CLASS ====================

class Animal {
    protected String name;
    protected int age;
    
    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    public void eat() {
        System.out.println(name + " is eating.");
    }
    
    public void sleep() {
        System.out.println(name + " is sleeping.");
    }
    
    public void displayInfo() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

// ==================== DERIVED CLASSES ====================

class Dog extends Animal {
    private String breed;
    
    public Dog(String name, int age, String breed) {
        super(name, age);  // Call parent constructor
        this.breed = breed;
    }
    
    // Dog's own method
    public void bark() {
        System.out.println(name + " says: Woof! Woof!");
    }
    
    // Override parent method
    @Override
    public void displayInfo() {
        super.displayInfo();  // Call parent's displayInfo
        System.out.println("Breed: " + breed);
    }
}

class Cat extends Animal {
    private boolean isIndoor;
    
    public Cat(String name, int age, boolean isIndoor) {
        super(name, age);
        this.isIndoor = isIndoor;
    }
    
    public void meow() {
        System.out.println(name + " says: Meow!");
    }
    
    // Override eat with different behavior
    @Override
    public void eat() {
        System.out.println(name + " is eating cat food delicately.");
    }
    
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Indoor cat: " + isIndoor);
    }
}

// ==================== MULTILEVEL INHERITANCE ====================

class Puppy extends Dog {
    private boolean isVaccinated;
    
    public Puppy(String name, int age, String breed, boolean isVaccinated) {
        super(name, age, breed);
        this.isVaccinated = isVaccinated;
    }
    
    public void play() {
        System.out.println(name + " is playing!");
    }
    
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Vaccinated: " + isVaccinated);
    }
}

// ==================== VEHICLE HIERARCHY EXAMPLE ====================

class Vehicle {
    protected String make;
    protected String model;
    protected int year;
    
    public Vehicle(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
    }
    
    public void displayInfo() {
        System.out.println(year + " " + make + " " + model);
    }
}

class ElectricCar extends Vehicle {
    private int batteryCapacity;
    
    public ElectricCar(String make, String model, int year, int batteryCapacity) {
        super(make, model, year);
        this.batteryCapacity = batteryCapacity;
    }
    
    public void charge() {
        System.out.println("Charging " + batteryCapacity + "kWh battery...");
    }
    
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Battery: " + batteryCapacity + " kWh");
    }
}
