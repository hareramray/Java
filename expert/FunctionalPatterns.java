
/**
 * ============================================================================
 * FUNCTIONAL PROGRAMMING PATTERNS - Monads, Function Composition, Lazy Evaluation
 * ============================================================================
 * Advanced functional programming patterns in Java.
 * 
 * @author Hareram Ray
 * @version 1.0
 * @since 2026-01-11
 */
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.*;
import java.util.stream.*;

public class FunctionalPatterns {

    public static void main(String[] args) {

        // =====================================================================
        // SECTION 1: FUNCTION COMPOSITION
        // =====================================================================
        System.out.println("=".repeat(60));
        System.out.println("SECTION 1: FUNCTION COMPOSITION");
        System.out.println("=".repeat(60));

        // Basic composition
        Function<Integer, Integer> addOne = x -> x + 1;
        Function<Integer, Integer> multiplyTwo = x -> x * 2;
        Function<Integer, Integer> square = x -> x * x;

        // compose: f.compose(g) = f(g(x))
        Function<Integer, Integer> addThenMultiply = multiplyTwo.compose(addOne);
        System.out.println("(5 + 1) * 2 = " + addThenMultiply.apply(5));

        // andThen: f.andThen(g) = g(f(x))
        Function<Integer, Integer> multiplyThenAdd = multiplyTwo.andThen(addOne);
        System.out.println("5 * 2 + 1 = " + multiplyThenAdd.apply(5));

        // Multiple compositions
        Function<Integer, Integer> pipeline = addOne
                .andThen(multiplyTwo)
                .andThen(square)
                .andThen(addOne);
        System.out.println("((5 + 1) * 2)² + 1 = " + pipeline.apply(5));

        // Building pipelines dynamically
        List<Function<Integer, Integer>> operations = Arrays.asList(
                x -> x + 1,
                x -> x * 2,
                x -> x * x);

        Function<Integer, Integer> combined = operations.stream()
                .reduce(Function.identity(), Function::andThen);
        System.out.println("Dynamic pipeline(5) = " + combined.apply(5));

        // =====================================================================
        // SECTION 2: MAYBE/OPTIONAL MONAD
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 2: MAYBE MONAD");
        System.out.println("=".repeat(60));

        // Maybe - similar to Optional but demonstrates monad principles
        Maybe<Integer> just5 = Maybe.just(5);
        Maybe<Integer> nothing = Maybe.nothing();

        // map (functor)
        Maybe<Integer> mapped = just5.map(x -> x * 2);
        System.out.println("just(5).map(x*2) = " + mapped);

        // flatMap (monad)
        Maybe<Integer> flatMapped = just5.flatMap(x -> Maybe.just(x + 10));
        System.out.println("just(5).flatMap(just(x+10)) = " + flatMapped);

        // Chaining safely
        Maybe<String> result = Maybe.just("hello")
                .map(String::toUpperCase)
                .map(s -> s + "!")
                .filter(s -> s.length() > 3);
        System.out.println("Chained: " + result);

        // Nothing propagates
        Maybe<String> shortCircuit = Maybe.<String>nothing()
                .map(String::toUpperCase) // Won't execute
                .map(s -> s + "!"); // Won't execute
        System.out.println("Nothing propagates: " + shortCircuit);

        // =====================================================================
        // SECTION 3: EITHER MONAD (ERROR HANDLING)
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 3: EITHER MONAD");
        System.out.println("=".repeat(60));

        // Either for success/failure
        EitherMonad<String, Integer> success = EitherMonad.right(42);
        EitherMonad<String, Integer> failure = EitherMonad.left("Error occurred");

        System.out.println("Success: " + success);
        System.out.println("Failure: " + failure);

        // Map on success
        EitherMonad<String, Integer> doubled = success.map(x -> x * 2);
        System.out.println("Doubled: " + doubled);

        // Map on failure (no change)
        EitherMonad<String, Integer> stillFailed = failure.map(x -> x * 2);
        System.out.println("Still failed: " + stillFailed);

        // Practical example: parsing
        EitherMonad<String, Integer> parsed1 = parseNumber("42");
        EitherMonad<String, Integer> parsed2 = parseNumber("hello");

        System.out.println("Parse '42': " + parsed1);
        System.out.println("Parse 'hello': " + parsed2);

        // Chain operations
        EitherMonad<String, String> calculated = parseNumber("10")
                .flatMap(x -> parseNumber("5").map(y -> x + y))
                .map(sum -> "Sum = " + sum);
        System.out.println("Calculated: " + calculated);

        // =====================================================================
        // SECTION 4: TRY MONAD
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 4: TRY MONAD");
        System.out.println("=".repeat(60));

        // Try wraps operations that might throw
        Try<Integer> trySuccess = Try.of(() -> Integer.parseInt("42"));
        Try<Integer> tryFailure = Try.of(() -> Integer.parseInt("bad"));

        System.out.println("Try success: " + trySuccess);
        System.out.println("Try failure: " + tryFailure);

        // Safe chaining
        Try<Double> computed = Try.of(() -> Integer.parseInt("100"))
                .map(x -> x * 2)
                .map(x -> x / 0.5)
                .map(x -> x + 50);
        System.out.println("Computed: " + computed);

        // Recover from failure
        int recovered = tryFailure.recover(e -> -1);
        System.out.println("Recovered: " + recovered);

        // =====================================================================
        // SECTION 5: LAZY EVALUATION
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 5: LAZY EVALUATION");
        System.out.println("=".repeat(60));

        // Lazy - deferred computation
        Lazy<String> lazy = Lazy.of(() -> {
            System.out.println("  [Computing expensive value...]");
            return "Expensive Result";
        });

        System.out.println("Lazy created (not yet computed)");
        System.out.println("Getting value first time: " + lazy.get());
        System.out.println("Getting value second time: " + lazy.get()); // Cached

        // Lazy with map
        Lazy<Integer> lazyLength = Lazy.of(() -> "Hello World")
                .map(String::length);
        System.out.println("Lazy length: " + lazyLength.get());

        // =====================================================================
        // SECTION 6: READER MONAD (DEPENDENCY INJECTION)
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 6: READER MONAD");
        System.out.println("=".repeat(60));

        // Reader carries environment through computations
        Reader<Config, String> getDbUrl = Reader.of(config -> config.dbUrl());
        Reader<Config, String> getAppName = Reader.of(config -> config.appName());

        Reader<Config, String> combined2 = getAppName
                .flatMap(name -> getDbUrl.map(url -> name + " connects to " + url));

        Config config = new Config("MyApp", "jdbc:mysql://localhost/db");
        String result2 = combined2.run(config);
        System.out.println("Reader result: " + result2);

        // =====================================================================
        // SECTION 7: VALIDATION (APPLICATIVE FUNCTOR)
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 7: VALIDATION (Accumulating Errors)");
        System.out.println("=".repeat(60));

        // Unlike Either, Validation accumulates all errors
        Validation<String> v1 = Validation.success("Alice");
        Validation<String> v2 = Validation.failure("Name too short");
        Validation<String> v3 = Validation.failure("Invalid characters");

        // Combine validations
        Validation<Person2> personValidation = Validation.combine(
                validateName(""),
                validateAge(-5),
                validateEmail("bad")).apply((name, age, email) -> new Person2(name, age, email));

        System.out.println("Person validation: " + personValidation);

        // Valid input
        Validation<Person2> validPerson = Validation.combine(
                validateName("Alice"),
                validateAge(25),
                validateEmail("alice@email.com")).apply((name, age, email) -> new Person2(name, age, email));

        System.out.println("Valid person: " + validPerson);

        // =====================================================================
        // SECTION 8: MEMOIZATION
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 8: MEMOIZATION");
        System.out.println("=".repeat(60));

        // Memoize expensive functions
        Function<Integer, Long> factorial = Memoizer.memoize(n -> {
            System.out.println("  Computing factorial(" + n + ")");
            long factResult = 1;
            for (int i = 2; i <= n; i++)
                factResult *= i;
            return factResult;
        });

        System.out.println("factorial(5): " + factorial.apply(5));
        System.out.println("factorial(5) again: " + factorial.apply(5)); // Cached
        System.out.println("factorial(10): " + factorial.apply(10));

        System.out.println("\n" + "=".repeat(60));
        System.out.println("PROGRAM COMPLETE");
        System.out.println("=".repeat(60));
    }

    // Helper functions
    static EitherMonad<String, Integer> parseNumber(String s) {
        try {
            return EitherMonad.right(Integer.parseInt(s));
        } catch (NumberFormatException e) {
            return EitherMonad.left("Invalid number: " + s);
        }
    }

    static Validation<String> validateName(String name) {
        if (name == null || name.isEmpty()) {
            return Validation.failure("Name is required");
        }
        return Validation.success(name);
    }

    static Validation<Integer> validateAge(int age) {
        if (age < 0) {
            return Validation.failure("Age must be positive");
        }
        if (age > 150) {
            return Validation.failure("Age is unrealistic");
        }
        return Validation.success(age);
    }

    static Validation<String> validateEmail(String email) {
        if (email == null || !email.contains("@")) {
            return Validation.failure("Invalid email format");
        }
        return Validation.success(email);
    }
}

// ============================================================================
// MAYBE MONAD
// ============================================================================

sealed interface Maybe<T> permits Maybe.Just, Maybe.Nothing {

    <R> Maybe<R> map(Function<T, R> f);

    <R> Maybe<R> flatMap(Function<T, Maybe<R>> f);

    Maybe<T> filter(Predicate<T> p);

    T orElse(T defaultValue);

    static <T> Maybe<T> just(T value) {
        return new Just<>(value);
    }

    static <T> Maybe<T> nothing() {
        return new Nothing<>();
    }

    record Just<T>(T value) implements Maybe<T> {
        public <R> Maybe<R> map(Function<T, R> f) {
            return just(f.apply(value));
        }

        public <R> Maybe<R> flatMap(Function<T, Maybe<R>> f) {
            return f.apply(value);
        }

        public Maybe<T> filter(Predicate<T> p) {
            return p.test(value) ? this : nothing();
        }

        public T orElse(T defaultValue) {
            return value;
        }

        @Override
        public String toString() {
            return "Just(" + value + ")";
        }
    }

    record Nothing<T>() implements Maybe<T> {
        public <R> Maybe<R> map(Function<T, R> f) {
            return nothing();
        }

        public <R> Maybe<R> flatMap(Function<T, Maybe<R>> f) {
            return nothing();
        }

        public Maybe<T> filter(Predicate<T> p) {
            return nothing();
        }

        public T orElse(T defaultValue) {
            return defaultValue;
        }

        @Override
        public String toString() {
            return "Nothing";
        }
    }
}

// ============================================================================
// EITHER MONAD
// ============================================================================

sealed interface EitherMonad<L, R> permits EitherMonad.Left, EitherMonad.Right {

    <T> EitherMonad<L, T> map(Function<R, T> f);

    <T> EitherMonad<L, T> flatMap(Function<R, EitherMonad<L, T>> f);

    static <L, R> EitherMonad<L, R> left(L value) {
        return new Left<>(value);
    }

    static <L, R> EitherMonad<L, R> right(R value) {
        return new Right<>(value);
    }

    record Left<L, R>(L value) implements EitherMonad<L, R> {
        public <T> EitherMonad<L, T> map(Function<R, T> f) {
            return new Left<>(value);
        }

        public <T> EitherMonad<L, T> flatMap(Function<R, EitherMonad<L, T>> f) {
            return new Left<>(value);
        }

        @Override
        public String toString() {
            return "Left(" + value + ")";
        }
    }

    record Right<L, R>(R value) implements EitherMonad<L, R> {
        public <T> EitherMonad<L, T> map(Function<R, T> f) {
            return new Right<>(f.apply(value));
        }

        public <T> EitherMonad<L, T> flatMap(Function<R, EitherMonad<L, T>> f) {
            return f.apply(value);
        }

        @Override
        public String toString() {
            return "Right(" + value + ")";
        }
    }
}

// ============================================================================
// TRY MONAD
// ============================================================================

sealed interface Try<T> permits Try.Success, Try.Failure {

    <R> Try<R> map(Function<T, R> f);

    T recover(Function<Exception, T> f);

    T get() throws Exception;

    static <T> Try<T> of(ThrowingSupplier<T> supplier) {
        try {
            return new Success<>(supplier.get());
        } catch (Exception e) {
            return new Failure<>(e);
        }
    }

    record Success<T>(T value) implements Try<T> {
        public <R> Try<R> map(Function<T, R> f) {
            try {
                return new Success<>(f.apply(value));
            } catch (Exception e) {
                return new Failure<>(e);
            }
        }

        public T recover(Function<Exception, T> f) {
            return value;
        }

        public T get() {
            return value;
        }

        @Override
        public String toString() {
            return "Success(" + value + ")";
        }
    }

    record Failure<T>(Exception error) implements Try<T> {
        public <R> Try<R> map(Function<T, R> f) {
            return new Failure<>(error);
        }

        public T recover(Function<Exception, T> f) {
            return f.apply(error);
        }

        public T get() throws Exception {
            throw error;
        }

        @Override
        public String toString() {
            return "Failure(" + error.getMessage() + ")";
        }
    }

    @FunctionalInterface
    interface ThrowingSupplier<T> {
        T get() throws Exception;
    }
}

// ============================================================================
// LAZY EVALUATION
// ============================================================================

class Lazy<T> {
    private Supplier<T> supplier;
    private T value;
    private boolean evaluated = false;

    private Lazy(Supplier<T> supplier) {
        this.supplier = supplier;
    }

    public static <T> Lazy<T> of(Supplier<T> supplier) {
        return new Lazy<>(supplier);
    }

    public synchronized T get() {
        if (!evaluated) {
            value = supplier.get();
            evaluated = true;
        }
        return value;
    }

    public <R> Lazy<R> map(Function<T, R> f) {
        return Lazy.of(() -> f.apply(get()));
    }
}

// ============================================================================
// READER MONAD
// ============================================================================

class Reader<E, A> {
    private final Function<E, A> run;

    private Reader(Function<E, A> run) {
        this.run = run;
    }

    public static <E, A> Reader<E, A> of(Function<E, A> f) {
        return new Reader<>(f);
    }

    public A run(E environment) {
        return run.apply(environment);
    }

    public <B> Reader<E, B> map(Function<A, B> f) {
        return new Reader<>(env -> f.apply(run.apply(env)));
    }

    public <B> Reader<E, B> flatMap(Function<A, Reader<E, B>> f) {
        return new Reader<>(env -> f.apply(run.apply(env)).run(env));
    }
}

record Config(String appName, String dbUrl) {
}

// ============================================================================
// VALIDATION (APPLICATIVE)
// ============================================================================

class Validation<T> {
    final T value;
    final List<String> errors;

    Validation(T value, List<String> errors) {
        this.value = value;
        this.errors = errors;
    }

    public static <T> Validation<T> success(T value) {
        return new Validation<>(value, List.of());
    }

    public static <T> Validation<T> failure(String error) {
        return new Validation<>(null, List.of(error));
    }

    public boolean isValid() {
        return errors.isEmpty();
    }

    public <R> Validation<R> map(Function<T, R> f) {
        if (isValid())
            return success(f.apply(value));
        return new Validation<>(null, errors);
    }

    public static <A, B, C> ValidationBuilder3<A, B, C> combine(
            Validation<A> v1, Validation<B> v2, Validation<C> v3) {
        return new ValidationBuilder3<>(v1, v2, v3);
    }

    @Override
    public String toString() {
        return isValid() ? "Valid(" + value + ")" : "Invalid(" + errors + ")";
    }
}

class ValidationBuilder3<A, B, C> {
    private final Validation<A> v1;
    private final Validation<B> v2;
    private final Validation<C> v3;

    ValidationBuilder3(Validation<A> v1, Validation<B> v2, Validation<C> v3) {
        this.v1 = v1;
        this.v2 = v2;
        this.v3 = v3;
    }

    public <R> Validation<R> apply(TriFunction<A, B, C, R> f) {
        List<String> allErrors = new ArrayList<>();
        allErrors.addAll(v1.errors);
        allErrors.addAll(v2.errors);
        allErrors.addAll(v3.errors);

        if (allErrors.isEmpty()) {
            return Validation.success(f.apply(v1.value, v2.value, v3.value));
        }
        return new Validation<>(null, allErrors);
    }
}

@FunctionalInterface
interface TriFunction<A, B, C, R> {
    R apply(A a, B b, C c);
}

record Person2(String name, int age, String email) {
}

// ============================================================================
// MEMOIZER
// ============================================================================

class Memoizer {
    public static <T, R> Function<T, R> memoize(Function<T, R> fn) {
        Map<T, R> cache = new ConcurrentHashMap<>();
        return t -> cache.computeIfAbsent(t, fn);
    }
}
