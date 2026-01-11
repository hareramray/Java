/**
 * LAMBDA EXPRESSIONS IN JAVA - Functional Programming Basics
 * @author Java Learning Collection
 */
import java.util.*;
import java.util.function.*;

public class LambdaExpressions {

    public static void main(String[] args) {
        
        // ==================== LAMBDA SYNTAX ====================
        System.out.println("=== LAMBDA SYNTAX ===");
        
        // Without lambda (anonymous class)
        Runnable oldWay = new Runnable() {
            @Override
            public void run() {
                System.out.println("Old way - anonymous class");
            }
        };
        oldWay.run();
        
        // With lambda
        Runnable newWay = () -> System.out.println("New way - lambda");
        newWay.run();
        
        // Lambda variations
        // (params) -> expression
        // (params) -> { statements; }
        
        // ==================== FUNCTIONAL INTERFACES ====================
        System.out.println("\n=== FUNCTIONAL INTERFACES ===");
        
        // Single parameter, no parentheses needed
        Consumer<String> printer = msg -> System.out.println("Message: " + msg);
        printer.accept("Hello Lambda!");
        
        // Multiple parameters
        BiFunction<Integer, Integer, Integer> add = (a, b) -> a + b;
        System.out.println("5 + 3 = " + add.apply(5, 3));
        
        // With explicit types
        Comparator<String> comparator = (String s1, String s2) -> s1.length() - s2.length();
        System.out.println("Compare 'hi' and 'hello': " + comparator.compare("hi", "hello"));
        
        // Multi-line lambda
        BiFunction<Integer, Integer, Integer> multiply = (a, b) -> {
            int result = a * b;
            System.out.println("Multiplying " + a + " * " + b);
            return result;
        };
        System.out.println("Result: " + multiply.apply(4, 5));
        
        // ==================== BUILT-IN FUNCTIONAL INTERFACES ====================
        System.out.println("\n=== BUILT-IN FUNCTIONAL INTERFACES ===");
        
        // Predicate<T> - test condition, returns boolean
        Predicate<Integer> isEven = n -> n % 2 == 0;
        System.out.println("10 is even: " + isEven.test(10));
        System.out.println("7 is even: " + isEven.test(7));
        
        // Function<T, R> - transform input to output
        Function<String, Integer> stringLength = s -> s.length();
        System.out.println("Length of 'Hello': " + stringLength.apply("Hello"));
        
        // Supplier<T> - provides value with no input
        Supplier<Double> random = () -> Math.random();
        System.out.println("Random: " + random.get());
        
        // Consumer<T> - consumes value, returns nothing
        Consumer<String> shout = s -> System.out.println(s.toUpperCase() + "!");
        shout.accept("hello");
        
        // BiPredicate, BiFunction, BiConsumer - two inputs
        BiPredicate<String, String> startsWith = (s, prefix) -> s.startsWith(prefix);
        System.out.println("'Hello' starts with 'He': " + startsWith.test("Hello", "He"));
        
        // ==================== METHOD REFERENCES ====================
        System.out.println("\n=== METHOD REFERENCES ===");
        
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
        
        // Reference to static method
        names.forEach(System.out::println);
        
        // Reference to instance method
        names.stream()
             .map(String::toUpperCase)
             .forEach(s -> System.out.print(s + " "));
        System.out.println();
        
        // Reference to constructor
        Supplier<ArrayList<String>> listFactory = ArrayList::new;
        List<String> newList = listFactory.get();
        newList.add("Created with constructor reference");
        System.out.println(newList);
        
        // ==================== LAMBDA WITH COLLECTIONS ====================
        System.out.println("\n=== LAMBDA WITH COLLECTIONS ===");
        
        List<Integer> numbers = Arrays.asList(5, 2, 8, 1, 9, 3, 7, 4, 6);
        
        // Sort with lambda
        List<Integer> sorted = new ArrayList<>(numbers);
        sorted.sort((a, b) -> a - b);
        System.out.println("Sorted: " + sorted);
        
        // Sort with method reference
        sorted.sort(Comparator.reverseOrder());
        System.out.println("Reversed: " + sorted);
        
        // forEach
        System.out.print("Each: ");
        numbers.forEach(n -> System.out.print(n + " "));
        System.out.println();
        
        // removeIf
        List<Integer> mutable = new ArrayList<>(numbers);
        mutable.removeIf(n -> n % 2 == 0);
        System.out.println("Odd only: " + mutable);
        
        // replaceAll
        mutable.replaceAll(n -> n * 2);
        System.out.println("Doubled: " + mutable);
        
        // ==================== COMPOSING FUNCTIONS ====================
        System.out.println("\n=== COMPOSING FUNCTIONS ===");
        
        Function<Integer, Integer> square = x -> x * x;
        Function<Integer, Integer> addTen = x -> x + 10;
        
        // Compose: first addTen, then square
        Function<Integer, Integer> addThenSquare = square.compose(addTen);
        System.out.println("(5 + 10)² = " + addThenSquare.apply(5));  // (15)² = 225
        
        // AndThen: first square, then addTen
        Function<Integer, Integer> squareThenAdd = square.andThen(addTen);
        System.out.println("5² + 10 = " + squareThenAdd.apply(5));    // 25 + 10 = 35
        
        // Combine predicates
        Predicate<Integer> isPositive = n -> n > 0;
        Predicate<Integer> isLessThan100 = n -> n < 100;
        
        Predicate<Integer> isValidScore = isPositive.and(isLessThan100);
        System.out.println("50 is valid score: " + isValidScore.test(50));
        System.out.println("150 is valid score: " + isValidScore.test(150));
        
        // ==================== CLOSURE ====================
        System.out.println("\n=== CLOSURE (Capturing Variables) ===");
        
        int multiplier = 3;  // Effectively final
        Function<Integer, Integer> tripler = n -> n * multiplier;
        System.out.println("5 * 3 = " + tripler.apply(5));
        
        // ==================== CUSTOM FUNCTIONAL INTERFACE ====================
        System.out.println("\n=== CUSTOM FUNCTIONAL INTERFACE ===");
        
        StringOperation trimAndUpper = s -> s.trim().toUpperCase();
        System.out.println("Result: " + trimAndUpper.apply("  hello world  "));
        
        Calculator calc = (a, b, op) -> {
            return switch (op) {
                case "+" -> a + b;
                case "-" -> a - b;
                case "*" -> a * b;
                case "/" -> a / b;
                default -> 0;
            };
        };
        System.out.println("10 + 5 = " + calc.calculate(10, 5, "+"));
        System.out.println("10 * 5 = " + calc.calculate(10, 5, "*"));
        
        System.out.println("\n=== EXERCISES ===");
        System.out.println("1. Create a validator using Predicate");
        System.out.println("2. Implement a strategy pattern with lambdas");
        System.out.println("3. Create a simple event handler system");
    }
}

// Custom functional interfaces
@FunctionalInterface
interface StringOperation {
    String apply(String s);
}

@FunctionalInterface
interface Calculator {
    int calculate(int a, int b, String operation);
}
