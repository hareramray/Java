
/**
 * ============================================================================
 * ADVANCED LAMBDA EXPRESSIONS - Deep Dive into Functional Programming
 * ============================================================================
 * Extensive examples of lambda expressions, functional interfaces, 
 * closures, currying, and functional composition.
 * 
 * @author Hareram Ray
 * @version 1.0
 * @since 2026-01-11
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class LambdaAdvanced {

    public static void main(String[] args) {

        // =====================================================================
        // SECTION 1: LAMBDA SYNTAX VARIATIONS
        // =====================================================================
        System.out.println("=".repeat(60));
        System.out.println("SECTION 1: LAMBDA SYNTAX VARIATIONS");
        System.out.println("=".repeat(60));

        // No parameters
        Runnable r1 = () -> System.out.println("No params lambda");
        r1.run();

        // Single parameter (parentheses optional)
        Consumer<String> c1 = s -> System.out.println("Single param: " + s);
        Consumer<String> c2 = (s) -> System.out.println("With parens: " + s);
        c1.accept("Hello");

        // Multiple parameters
        BiFunction<Integer, Integer, Integer> add = (a, b) -> a + b;
        System.out.println("Add 5 + 3 = " + add.apply(5, 3));

        // With explicit types
        BiFunction<String, String, String> concat = (String a, String b) -> a + " " + b;
        System.out.println("Concat: " + concat.apply("Hello", "World"));

        // Multi-line lambda with block
        BiFunction<Integer, Integer, Integer> complexAdd = (a, b) -> {
            System.out.println("  Processing: " + a + " + " + b);
            int result = a + b;
            return result;
        };
        System.out.println("Complex add: " + complexAdd.apply(10, 20));

        // =====================================================================
        // SECTION 2: ALL BUILT-IN FUNCTIONAL INTERFACES
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 2: BUILT-IN FUNCTIONAL INTERFACES");
        System.out.println("=".repeat(60));

        // --- Supplier<T> - no input, produces output ---
        Supplier<Double> randomSupplier = () -> Math.random();
        Supplier<List<String>> listSupplier = ArrayList::new;
        Supplier<java.time.LocalDate> dateSupplier = () -> java.time.LocalDate.now();
        System.out.println("Random: " + randomSupplier.get());
        System.out.println("New List: " + listSupplier.get());
        System.out.println("Today: " + dateSupplier.get());

        // --- Consumer<T> - takes input, no output ---
        Consumer<String> printer = System.out::println;
        Consumer<String> logger = s -> System.out.println("[LOG] " + s);
        Consumer<String> combined = printer.andThen(logger);
        combined.accept("Test message");

        // --- Predicate<T> - takes input, returns boolean ---
        Predicate<String> isEmpty = String::isEmpty;
        Predicate<String> startsWithA = s -> s.startsWith("A");
        Predicate<Integer> isEven = n -> n % 2 == 0;
        Predicate<Integer> isPositive = n -> n > 0;

        // Predicate composition
        Predicate<Integer> isPositiveEven = isEven.and(isPositive);
        Predicate<Integer> isEvenOrPositive = isEven.or(isPositive);
        Predicate<Integer> isOdd = isEven.negate();

        System.out.println("4 is positive even: " + isPositiveEven.test(4));
        System.out.println("-2 is even or positive: " + isEvenOrPositive.test(-2));
        System.out.println("5 is odd: " + isOdd.test(5));

        // --- Function<T, R> - takes T, returns R ---
        Function<String, Integer> length = String::length;
        Function<Integer, String> intToString = Object::toString;
        Function<String, String> toUpper = String::toUpperCase;

        // Function composition
        Function<String, String> upperThenLength = toUpper
                .andThen(s -> "Length: " + s.length());
        Function<Integer, Integer> addOneThenDouble = ((Function<Integer, Integer>) n -> n + 1).andThen(n -> n * 2);

        System.out.println(upperThenLength.apply("hello"));
        System.out.println("(5+1)*2 = " + addOneThenDouble.apply(5));

        // --- UnaryOperator<T> - Function where T == R ---
        UnaryOperator<Integer> square = n -> n * n;
        UnaryOperator<String> addExclaim = s -> s + "!";
        System.out.println("Square of 7: " + square.apply(7));
        System.out.println(addExclaim.apply("Hello"));

        // --- BinaryOperator<T> - BiFunction where all types are same ---
        BinaryOperator<Integer> multiply = (a, b) -> a * b;
        BinaryOperator<String> concat2 = String::concat;
        System.out.println("3 * 4 = " + multiply.apply(3, 4));
        System.out.println(concat2.apply("Hello", "World"));

        // --- Primitive specialized interfaces ---
        IntSupplier randomInt = () -> (int) (Math.random() * 100);
        IntPredicate isPositiveInt = n -> n > 0;
        IntUnaryOperator doubleIt = n -> n * 2;
        IntBinaryOperator sumInts = (a, b) -> a + b;
        IntConsumer printInt = n -> System.out.println("Int: " + n);
        IntFunction<String> intToStr = n -> "Number: " + n;
        ToIntFunction<String> strToInt = String::length;

        System.out.println("Random int: " + randomInt.getAsInt());
        System.out.println("Double 5: " + doubleIt.applyAsInt(5));
        System.out.println("String length: " + strToInt.applyAsInt("Hello"));

        // =====================================================================
        // SECTION 3: METHOD REFERENCES (All 4 Types)
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 3: METHOD REFERENCES");
        System.out.println("=".repeat(60));

        List<String> names = Arrays.asList("Charlie", "Alice", "Bob");

        // 1. Reference to static method (ClassName::staticMethod)
        Function<String, Integer> parseInt = Integer::parseInt;
        System.out.println("Parse '42': " + parseInt.apply("42"));

        // 2. Reference to instance method of a particular object (obj::method)
        String prefix = "Hello, ";
        Function<String, String> greeter = prefix::concat;
        System.out.println(greeter.apply("World"));

        // 3. Reference to instance method of an arbitrary object (ClassName::method)
        Function<String, String> toUpperRef = String::toUpperCase;
        System.out.println(toUpperRef.apply("hello"));

        // Combined with streams
        names.stream().map(String::toUpperCase).forEach(System.out::println);

        // 4. Reference to constructor (ClassName::new)
        Supplier<ArrayList<String>> listCreator = ArrayList::new;
        Function<Integer, int[]> arrayCreator = int[]::new;
        BiFunction<String, Integer, PersonLambda> personCreator = PersonLambda::new;

        System.out.println("New list: " + listCreator.get());
        System.out.println("New array size: " + arrayCreator.apply(5).length);
        System.out.println("New person: " + personCreator.apply("Alice", 25));

        // =====================================================================
        // SECTION 4: CLOSURES AND EFFECTIVELY FINAL
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 4: CLOSURES AND VARIABLE CAPTURE");
        System.out.println("=".repeat(60));

        // Capturing local variables (must be effectively final)
        int multiplier = 3;
        Function<Integer, Integer> triple = n -> n * multiplier;
        System.out.println("5 * 3 = " + triple.apply(5));

        // Cannot modify captured variable
        // multiplier = 4; // Error: must be effectively final

        // Workaround: use wrapper/array
        final int[] counter = { 0 };
        Runnable incrementCounter = () -> counter[0]++;
        incrementCounter.run();
        incrementCounter.run();
        System.out.println("Counter: " + counter[0]);

        // Instance variables can be modified
        Counter cnt = new Counter();
        Runnable incrementer = () -> cnt.count++;
        incrementer.run();
        incrementer.run();
        System.out.println("Instance counter: " + cnt.count);

        // Creating closures in loop
        List<Runnable> tasks = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            final int index = i; // Must create final copy
            tasks.add(() -> System.out.println("Task " + index));
        }
        tasks.forEach(Runnable::run);

        // =====================================================================
        // SECTION 5: CURRYING AND PARTIAL APPLICATION
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 5: CURRYING AND PARTIAL APPLICATION");
        System.out.println("=".repeat(60));

        // Currying: transforming function with multiple args into chain of single-arg
        // functions
        // add(a, b) becomes add(a)(b)

        // Traditional
        BiFunction<Integer, Integer, Integer> addNormal = (a, b) -> a + b;

        // Curried version
        Function<Integer, Function<Integer, Integer>> addCurried = a -> b -> a + b;

        System.out.println("Normal: " + addNormal.apply(5, 3));
        System.out.println("Curried: " + addCurried.apply(5).apply(3));

        // Partial application
        Function<Integer, Integer> add5 = addCurried.apply(5);
        System.out.println("add5(10) = " + add5.apply(10));
        System.out.println("add5(20) = " + add5.apply(20));

        // Three-parameter currying
        Function<String, Function<String, Function<String, String>>> formatMessage = greeting -> name -> punct -> greeting
                + " " + name + punct;

        System.out.println(formatMessage.apply("Hello").apply("World").apply("!"));

        // Partial application of greeting
        var englishGreet = formatMessage.apply("Hello");
        var spanishGreet = formatMessage.apply("Hola");

        System.out.println(englishGreet.apply("Alice").apply("!"));
        System.out.println(spanishGreet.apply("Bob").apply("?"));

        // =====================================================================
        // SECTION 6: HIGHER-ORDER FUNCTIONS
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 6: HIGHER-ORDER FUNCTIONS");
        System.out.println("=".repeat(60));

        // Function that returns a function
        Function<Integer, Function<Integer, Integer>> multiplierFactory = factor -> n -> n * factor;

        Function<Integer, Integer> doubler = multiplierFactory.apply(2);
        Function<Integer, Integer> tripler = multiplierFactory.apply(3);

        System.out.println("Double 5: " + doubler.apply(5));
        System.out.println("Triple 5: " + tripler.apply(5));

        // Function that takes a function as parameter
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

        List<Integer> doubled = transform(numbers, n -> n * 2);
        List<Integer> squared = transform(numbers, n -> n * n);

        System.out.println("Doubled: " + doubled);
        System.out.println("Squared: " + squared);

        // Compose predicate factory
        Predicate<Integer> inRange = between(10, 20);
        System.out.println("15 in range 10-20: " + inRange.test(15));
        System.out.println("25 in range 10-20: " + inRange.test(25));

        // =====================================================================
        // SECTION 7: FUNCTIONAL EXCEPTION HANDLING
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 7: FUNCTIONAL EXCEPTION HANDLING");
        System.out.println("=".repeat(60));

        // Wrapping checked exceptions
        List<String> numberStrings = Arrays.asList("1", "2", "three", "4");

        List<Integer> parsed = numberStrings.stream()
                .map(wrapException(Integer::parseInt))
                .filter(Optional::isPresent)
                .map(Optional::get)
                .collect(Collectors.toList());
        System.out.println("Parsed (ignoring errors): " + parsed);

        // Either-style error handling
        List<Either<Exception, Integer>> results = numberStrings.stream()
                .map(s -> {
                    try {
                        return Either.<Exception, Integer>right(Integer.parseInt(s));
                    } catch (Exception e) {
                        return Either.<Exception, Integer>left(e);
                    }
                })
                .collect(Collectors.toList());

        results.forEach(either -> System.out.println(
                either.isRight() ? "Success: " + either.getRight() : "Error: " + either.getLeft().getMessage()));

        // =====================================================================
        // SECTION 8: MEMOIZATION
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 8: MEMOIZATION");
        System.out.println("=".repeat(60));

        // Memoized fibonacci (using static method)
        // The MemoizedFib class uses computeIfAbsent for caching
        System.out.println("Fibonacci(10): " + MemoizedFib.fib(10));
        System.out.println("Fibonacci(20): " + MemoizedFib.fib(20));

        // Simple memoization example
        Function<Integer, Integer> expensiveOp = memoize(n -> {
            System.out.println("  Computing for " + n + "...");
            return n * n;
        });

        System.out.println("Square(5): " + expensiveOp.apply(5));
        System.out.println("Square(5) again: " + expensiveOp.apply(5)); // Cached
        System.out.println("Square(10): " + expensiveOp.apply(10));

        // =====================================================================
        // SECTION 9: COMBINING LAMBDAS
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 9: COMBINING LAMBDAS");
        System.out.println("=".repeat(60));

        List<PersonLambda> people = Arrays.asList(
                new PersonLambda("Alice", 30),
                new PersonLambda("Bob", 25),
                new PersonLambda("Charlie", 35),
                new PersonLambda("Diana", 28));

        // Chained comparator
        Comparator<PersonLambda> byAge = Comparator.comparingInt(PersonLambda::getAge);
        Comparator<PersonLambda> byName = Comparator.comparing(PersonLambda::getName);
        Comparator<PersonLambda> byAgeThenName = byAge.thenComparing(byName);

        people.stream()
                .sorted(byAgeThenName)
                .forEach(p -> System.out.println(p.getName() + ": " + p.getAge()));

        // Combining predicates for filtering
        Predicate<PersonLambda> isAdult = p -> p.getAge() >= 18;
        Predicate<PersonLambda> nameStartsWithA = p -> p.getName().startsWith("A");

        List<PersonLambda> filtered = people.stream()
                .filter(isAdult.and(nameStartsWithA.negate()))
                .collect(Collectors.toList());
        System.out.println("Adults not starting with A: " + filtered);

        System.out.println("\n" + "=".repeat(60));
        System.out.println("PROGRAM COMPLETE");
        System.out.println("=".repeat(60));
    }

    // =========================================================================
    // HELPER METHODS
    // =========================================================================

    static <T, R> List<R> transform(List<T> list, Function<T, R> mapper) {
        return list.stream().map(mapper).collect(Collectors.toList());
    }

    static Predicate<Integer> between(int min, int max) {
        return n -> n >= min && n <= max;
    }

    static <T, R> Function<T, Optional<R>> wrapException(Function<T, R> fn) {
        return t -> {
            try {
                return Optional.of(fn.apply(t));
            } catch (Exception e) {
                return Optional.empty();
            }
        };
    }

    static <T, R> Function<T, R> memoize(Function<T, R> fn) {
        Map<T, R> cache = new HashMap<>();
        return t -> cache.computeIfAbsent(t, fn);
    }
}

// =========================================================================
// SUPPORTING CLASSES
// =========================================================================

class PersonLambda {
    private String name;
    private int age;

    public PersonLambda(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return name + "(" + age + ")";
    }
}

class Counter {
    int count = 0;
}

class MemoizedFib {
    static Map<Integer, Long> cache = new HashMap<>();

    static long fib(int n) {
        if (n <= 1)
            return n;
        return cache.computeIfAbsent(n, k -> fib(k - 1) + fib(k - 2));
    }
}

// Simple Either type for error handling
class Either<L, R> {
    private final L left;
    private final R right;
    private final boolean isRight;

    private Either(L left, R right, boolean isRight) {
        this.left = left;
        this.right = right;
        this.isRight = isRight;
    }

    public static <L, R> Either<L, R> left(L value) {
        return new Either<>(value, null, false);
    }

    public static <L, R> Either<L, R> right(R value) {
        return new Either<>(null, value, true);
    }

    public boolean isRight() {
        return isRight;
    }

    public L getLeft() {
        return left;
    }

    public R getRight() {
        return right;
    }
}
