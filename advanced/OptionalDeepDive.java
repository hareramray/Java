
/**
 * ============================================================================
 * OPTIONAL IN JAVA - Handling Null Values Elegantly
 * ============================================================================
 * Complete guide to Optional class for null safety and functional programming.
 * 
 * @author Hareram Ray
 * @version 1.0
 * @since 2026-01-11
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class OptionalDeepDive {

    public static void main(String[] args) {

        // =====================================================================
        // SECTION 1: CREATING OPTIONALS
        // =====================================================================
        System.out.println("=".repeat(60));
        System.out.println("SECTION 1: CREATING OPTIONALS");
        System.out.println("=".repeat(60));

        // Empty Optional
        Optional<String> empty = Optional.empty();
        System.out.println("Empty: " + empty);

        // Optional with non-null value
        Optional<String> hello = Optional.of("Hello");
        System.out.println("Of: " + hello);

        // Optional that might be null (use ofNullable)
        String maybeNull = Math.random() > 0.5 ? "Value" : null;
        Optional<String> nullable = Optional.ofNullable(maybeNull);
        System.out.println("OfNullable: " + nullable);

        // WARNING: of() with null throws NullPointerException
        // Optional<String> bad = Optional.of(null); // Throws NPE!

        // =====================================================================
        // SECTION 2: CHECKING AND GETTING VALUES
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 2: CHECKING AND GETTING VALUES");
        System.out.println("=".repeat(60));

        Optional<String> name = Optional.of("Alice");
        Optional<String> noName = Optional.empty();

        // isPresent / isEmpty
        System.out.println("name.isPresent(): " + name.isPresent());
        System.out.println("noName.isEmpty(): " + noName.isEmpty());

        // get() - throws NoSuchElementException if empty (avoid using directly)
        System.out.println("name.get(): " + name.get());
        // noName.get(); // Would throw exception

        // ifPresent - execute action only if present
        name.ifPresent(n -> System.out.println("ifPresent: Hello, " + n));
        noName.ifPresent(n -> System.out.println("This won't print"));

        // ifPresentOrElse (Java 9+)
        name.ifPresentOrElse(
                n -> System.out.println("Present: " + n),
                () -> System.out.println("Not present"));
        noName.ifPresentOrElse(
                n -> System.out.println("Present: " + n),
                () -> System.out.println("Not present - default action"));

        // =====================================================================
        // SECTION 3: DEFAULT VALUES
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 3: DEFAULT VALUES");
        System.out.println("=".repeat(60));

        // orElse - returns default if empty
        String result1 = name.orElse("Default");
        String result2 = noName.orElse("Default");
        System.out.println("name.orElse: " + result1);
        System.out.println("noName.orElse: " + result2);

        // orElseGet - lazy evaluation (Supplier called only if empty)
        String result3 = noName.orElseGet(() -> {
            System.out.println("  Computing default...");
            return "Computed Default";
        });
        System.out.println("noName.orElseGet: " + result3);

        // IMPORTANT: orElse vs orElseGet performance
        System.out.println("\norElse always evaluates:");
        name.orElse(expensiveDefault()); // expensiveDefault() called even though not needed!

        System.out.println("orElseGet only evaluates when needed:");
        name.orElseGet(() -> expensiveDefault()); // NOT called
        noName.orElseGet(() -> expensiveDefault()); // Called

        // orElseThrow - throw exception if empty
        try {
            String result4 = name.orElseThrow(() -> new IllegalStateException("No value!"));
            System.out.println("\norElseThrow with value: " + result4);
        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
        }

        // orElseThrow without supplier (Java 10+) throws NoSuchElementException
        // String result5 = name.orElseThrow();

        // =====================================================================
        // SECTION 4: TRANSFORMING OPTIONALS
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 4: TRANSFORMING OPTIONALS");
        System.out.println("=".repeat(60));

        Optional<String> text = Optional.of("hello world");

        // map - transform the value
        Optional<String> upperText = text.map(String::toUpperCase);
        System.out.println("map toUpperCase: " + upperText);

        Optional<Integer> length = text.map(String::length);
        System.out.println("map length: " + length);

        // Chained maps
        Optional<Character> firstChar = text
                .map(String::toUpperCase)
                .map(s -> s.charAt(0));
        System.out.println("Chained maps: " + firstChar);

        // map on empty Optional
        Optional<String> emptyText = Optional.empty();
        Optional<String> stillEmpty = emptyText.map(String::toUpperCase);
        System.out.println("map on empty: " + stillEmpty);

        // flatMap - when mapper returns Optional (avoids Optional<Optional<T>>)
        Optional<String> nested = text.flatMap(s -> Optional.of(s.toUpperCase()));
        System.out.println("flatMap: " + nested);

        // Practical flatMap example
        Optional<UserOptional> user = findUserOpt("alice");
        Optional<String> email = user.flatMap(u -> Optional.ofNullable(u.getEmail()));
        System.out.println("User email: " + email);

        // =====================================================================
        // SECTION 5: FILTERING OPTIONALS
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 5: FILTERING OPTIONALS");
        System.out.println("=".repeat(60));

        Optional<Integer> number = Optional.of(42);

        // filter - returns empty if predicate fails
        Optional<Integer> evenNumber = number.filter(n -> n % 2 == 0);
        Optional<Integer> oddNumber = number.filter(n -> n % 2 != 0);

        System.out.println("Filter even (42): " + evenNumber);
        System.out.println("Filter odd (42): " + oddNumber);

        // Chained operations
        Optional<Integer> result = Optional.of("42")
                .map(Integer::parseInt)
                .filter(n -> n > 0)
                .map(n -> n * 2);
        System.out.println("Chained: " + result);

        // =====================================================================
        // SECTION 6: COMBINING OPTIONALS (Java 9+)
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 6: COMBINING OPTIONALS");
        System.out.println("=".repeat(60));

        Optional<String> first = Optional.of("First");
        Optional<String> second = Optional.of("Second");
        Optional<String> emptyOpt = Optional.empty();

        // or - return alternative Optional if empty (Java 9+)
        Optional<String> result1b = first.or(() -> second);
        Optional<String> result2b = emptyOpt.or(() -> second);
        System.out.println("first.or(second): " + result1b);
        System.out.println("empty.or(second): " + result2b);

        // Combining multiple Optionals
        Optional<String> combined = combineOptionals(
                Optional.of("Hello"),
                Optional.of("World"),
                (a, b) -> a + " " + b);
        System.out.println("Combined: " + combined);

        // =====================================================================
        // SECTION 7: OPTIONAL WITH STREAMS
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 7: OPTIONAL WITH STREAMS");
        System.out.println("=".repeat(60));

        // stream() - convert Optional to Stream (Java 9+)
        Stream<String> stream1 = Optional.of("Hello").stream();
        Stream<String> stream2 = Optional.<String>empty().stream();

        System.out.println("Optional.stream() count: " +
                Optional.of("Hello").stream().count());
        System.out.println("Empty.stream() count: " +
                Optional.<String>empty().stream().count());

        // Flatten list of Optionals
        List<Optional<String>> optionals = Arrays.asList(
                Optional.of("A"),
                Optional.empty(),
                Optional.of("B"),
                Optional.empty(),
                Optional.of("C"));

        List<String> values = optionals.stream()
                .flatMap(Optional::stream)
                .collect(Collectors.toList());
        System.out.println("Flattened optionals: " + values);

        // Alternative before Java 9
        List<String> valuesOld = optionals.stream()
                .filter(Optional::isPresent)
                .map(Optional::get)
                .collect(Collectors.toList());

        // =====================================================================
        // SECTION 8: REAL-WORLD PATTERNS
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 8: REAL-WORLD PATTERNS");
        System.out.println("=".repeat(60));

        // Pattern 1: Safe navigation (null-safe chain)
        String city = findUserOpt("bob")
                .flatMap(UserOptional::getAddress)
                .map(AddressOptional::getCity)
                .orElse("Unknown City");
        System.out.println("User's city: " + city);

        // Pattern 2: First non-empty value
        Optional<String> config = Optional.<String>empty()
                .or(() -> getEnvVar("APP_CONFIG"))
                .or(() -> getSystemProperty("app.config"))
                .or(() -> Optional.of("default.properties"));
        System.out.println("Config: " + config);

        // Pattern 3: Conditional execution
        findUserOpt("alice")
                .filter(u -> u.getAge() >= 18)
                .ifPresentOrElse(
                        u -> System.out.println(u.getName() + " can vote"),
                        () -> System.out.println("User too young or not found"));

        // Pattern 4: Optional in method parameters (avoid!)
        // BAD: public void process(Optional<String> param)
        // GOOD: public void process(String param) + overloads

        // Pattern 5: Optional return type (good!)
        Optional<UserOptional> foundUser = findUserOpt("charlie");
        foundUser.ifPresent(u -> System.out.println("Found: " + u.getName()));

        System.out.println("\n" + "=".repeat(60));
        System.out.println("BEST PRACTICES");
        System.out.println("=".repeat(60));
        System.out.println("✓ Use Optional as return type for potentially empty values");
        System.out.println("✓ Use orElseGet for expensive defaults");
        System.out.println("✓ Chain map/filter/flatMap for transformations");
        System.out.println("✗ Avoid Optional as method parameter");
        System.out.println("✗ Avoid Optional as class field");
        System.out.println("✗ Never use Optional.get() without checking first");
    }

    // Helper methods
    static String expensiveDefault() {
        System.out.println("  [Expensive computation happening...]");
        return "Expensive";
    }

    static Optional<UserOptional> findUserOpt(String username) {
        Map<String, UserOptional> users = Map.of(
                "alice", new UserOptional("alice", "Alice", 25, "alice@email.com",
                        new AddressOptional("123 Main St", "New York")),
                "bob", new UserOptional("bob", "Bob", 30, null, null));
        return Optional.ofNullable(users.get(username));
    }

    static Optional<String> getEnvVar(String name) {
        return Optional.ofNullable(System.getenv(name));
    }

    static Optional<String> getSystemProperty(String name) {
        return Optional.ofNullable(System.getProperty(name));
    }

    static <T, U, R> Optional<R> combineOptionals(
            Optional<T> opt1,
            Optional<U> opt2,
            BiFunction<T, U, R> combiner) {
        return opt1.flatMap(t -> opt2.map(u -> combiner.apply(t, u)));
    }
}

class UserOptional {
    private String username;
    private String name;
    private int age;
    private String email;
    private AddressOptional address;

    public UserOptional(String username, String name, int age, String email, AddressOptional address) {
        this.username = username;
        this.name = name;
        this.age = age;
        this.email = email;
        this.address = address;
    }

    public String getUsername() {
        return username;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getEmail() {
        return email;
    }

    public Optional<AddressOptional> getAddress() {
        return Optional.ofNullable(address);
    }
}

class AddressOptional {
    private String street;
    private String city;

    public AddressOptional(String street, String city) {
        this.street = street;
        this.city = city;
    }

    public String getStreet() {
        return street;
    }

    public String getCity() {
        return city;
    }
}
