/**
 * GENERICS IN JAVA - Generic Classes, Methods, Wildcards
 * @author Java Learning Collection
 */
import java.util.*;

public class Generics {

    public static void main(String[] args) {
        
        // ==================== GENERIC CLASS ====================
        System.out.println("=== GENERIC CLASS ===");
        
        Box<String> stringBox = new Box<>();
        stringBox.set("Hello Generics!");
        System.out.println("String Box: " + stringBox.get());
        
        Box<Integer> intBox = new Box<>();
        intBox.set(42);
        System.out.println("Integer Box: " + intBox.get());
        
        Box<List<String>> listBox = new Box<>();
        listBox.set(Arrays.asList("A", "B", "C"));
        System.out.println("List Box: " + listBox.get());
        
        // ==================== GENERIC WITH MULTIPLE TYPE PARAMS ====================
        System.out.println("\n=== MULTIPLE TYPE PARAMETERS ===");
        
        Pair<String, Integer> person = new Pair<>("Alice", 25);
        System.out.println("Person: " + person.getFirst() + ", " + person.getSecond());
        
        Pair<Integer, Double> stats = new Pair<>(100, 95.5);
        System.out.println("Stats: " + stats.getFirst() + ", " + stats.getSecond());
        
        // ==================== GENERIC METHODS ====================
        System.out.println("\n=== GENERIC METHODS ===");
        
        Integer[] intArray = {1, 2, 3, 4, 5};
        String[] strArray = {"A", "B", "C"};
        
        System.out.println("Int Array: ");
        printArray(intArray);
        System.out.println("String Array: ");
        printArray(strArray);
        
        // Type inference
        String first = getFirst(Arrays.asList("X", "Y", "Z"));
        System.out.println("First element: " + first);
        
        // ==================== BOUNDED TYPE PARAMETERS ====================
        System.out.println("\n=== BOUNDED TYPE PARAMETERS ===");
        
        // Upper bound: <T extends Number>
        System.out.println("Sum of integers: " + sumOfNumbers(Arrays.asList(1, 2, 3, 4, 5)));
        System.out.println("Sum of doubles: " + sumOfNumbers(Arrays.asList(1.5, 2.5, 3.5)));
        
        // Multiple bounds
        NumberBox<Integer> numBox = new NumberBox<>();
        numBox.setValue(100);
        System.out.println("NumberBox: " + numBox.getValue());
        System.out.println("Doubled: " + numBox.doubleValue());
        
        // ==================== WILDCARDS ====================
        System.out.println("\n=== WILDCARDS ===");
        
        // Unbounded wildcard <?>
        List<String> strings = Arrays.asList("A", "B", "C");
        List<Integer> integers = Arrays.asList(1, 2, 3);
        
        System.out.println("Printing strings:");
        printList(strings);
        System.out.println("Printing integers:");
        printList(integers);
        
        // Upper bounded wildcard <? extends T>
        List<Integer> intList = Arrays.asList(10, 20, 30);
        List<Double> doubleList = Arrays.asList(1.5, 2.5, 3.5);
        
        System.out.println("Sum of integers: " + sumList(intList));
        System.out.println("Sum of doubles: " + sumList(doubleList));
        
        // Lower bounded wildcard <? super T>
        List<Number> numberList = new ArrayList<>();
        addNumbers(numberList);
        System.out.println("Numbers added: " + numberList);
        
        // ==================== GENERIC INTERFACE ====================
        System.out.println("\n=== GENERIC INTERFACE ===");
        
        Repository<User> userRepo = new UserRepository();
        userRepo.save(new User(1, "Alice"));
        userRepo.save(new User(2, "Bob"));
        System.out.println("Find user 1: " + userRepo.findById(1));
        System.out.println("All users: " + userRepo.findAll());
        
        // ==================== TYPE ERASURE NOTE ====================
        System.out.println("\n=== TYPE ERASURE ===");
        System.out.println("At runtime, generic type information is erased.");
        System.out.println("Box<String> and Box<Integer> are both just Box.");
        System.out.println("This is why you can't do: new T() or new T[]");
        
        System.out.println("\n=== EXERCISES ===");
        System.out.println("1. Create a generic Stack class");
        System.out.println("2. Create a generic binary tree");
        System.out.println("3. Implement a generic Comparator");
    }
    
    // Generic method
    static <T> void printArray(T[] array) {
        for (T element : array) {
            System.out.print(element + " ");
        }
        System.out.println();
    }
    
    static <T> T getFirst(List<T> list) {
        return list.isEmpty() ? null : list.get(0);
    }
    
    // Bounded type parameter
    static <T extends Number> double sumOfNumbers(List<T> numbers) {
        double sum = 0;
        for (T num : numbers) {
            sum += num.doubleValue();
        }
        return sum;
    }
    
    // Unbounded wildcard
    static void printList(List<?> list) {
        for (Object item : list) {
            System.out.println("  " + item);
        }
    }
    
    // Upper bounded wildcard
    static double sumList(List<? extends Number> list) {
        double sum = 0;
        for (Number num : list) {
            sum += num.doubleValue();
        }
        return sum;
    }
    
    // Lower bounded wildcard
    static void addNumbers(List<? super Integer> list) {
        list.add(1);
        list.add(2);
        list.add(3);
    }
}

// ==================== GENERIC CLASSES ====================

class Box<T> {
    private T value;
    
    public void set(T value) { this.value = value; }
    public T get() { return value; }
}

class Pair<K, V> {
    private K first;
    private V second;
    
    public Pair(K first, V second) {
        this.first = first;
        this.second = second;
    }
    
    public K getFirst() { return first; }
    public V getSecond() { return second; }
}

// Bounded type parameter
class NumberBox<T extends Number> {
    private T value;
    
    public void setValue(T value) { this.value = value; }
    public T getValue() { return value; }
    
    public double doubleValue() {
        return value.doubleValue() * 2;
    }
}

// ==================== GENERIC INTERFACE ====================

interface Repository<T> {
    void save(T entity);
    T findById(int id);
    List<T> findAll();
}

class User {
    int id;
    String name;
    
    User(int id, String name) {
        this.id = id;
        this.name = name;
    }
    
    @Override
    public String toString() {
        return "User{id=" + id + ", name='" + name + "'}";
    }
}

class UserRepository implements Repository<User> {
    private Map<Integer, User> users = new HashMap<>();
    
    @Override
    public void save(User user) {
        users.put(user.id, user);
    }
    
    @Override
    public User findById(int id) {
        return users.get(id);
    }
    
    @Override
    public List<User> findAll() {
        return new ArrayList<>(users.values());
    }
}
