# Java Programs Collection: Basic to Expert Level

**Author: Hareram Ray**

A comprehensive, well-documented collection of **38 Java programs** organized by skill level. Perfect for learning Java from scratch or refreshing advanced concepts.

---

## 📁 Project Structure

```
Java/
├── basic/           # 🟢 Beginner - Core syntax and fundamentals (8 programs)
├── intermediate/    # 🟡 OOP concepts and exception handling (9 programs)
├── advanced/        # 🟠 Collections, streams, lambdas, modern Java (12 programs)
└── expert/          # 🔴 Concurrency, reflection, algorithms (9 programs)
```

---

## 🚀 Quick Start

### Prerequisites
- Java JDK 17 or higher (for modern features like Records, Sealed Classes)
- Any text editor or IDE (VS Code, IntelliJ, Eclipse)

### Compile and Run
```bash
cd e:\coding\Java
javac basic/HelloWorld.java
java -cp basic HelloWorld
```

---

## 📚 Detailed File Documentation

### 🟢 Level 1: Basic (8 Programs)

Foundational Java concepts covering syntax, data types, control structures, and basic programming constructs.

---

#### 📄 `HelloWorld.java`
**Path:** `basic/HelloWorld.java` | **Lines:** 172

**Description:**  
Your first Java program introducing the basic structure of a Java application and console output.

**Key Concepts:**
- Class definition and the `main` method entry point
- Print statements (`print`, `println`, `printf`)
- Escape sequences (`\n`, `\t`, `\"`, `\\`)
- String formatting with `printf()` and format specifiers (`%s`, `%d`, `%.2f`)
- `System.out` vs `System.err` output streams

**Sections Covered:**
1. Basic Print Statements
2. Escape Sequences Demo
3. Formatted Output (printf)
4. Multiple Print Methods Comparison
5. System.out vs System.err

**Practice Exercises:**
- Print your name and age on separate lines
- Create a simple receipt with formatted columns
- Print a box made of asterisks

---

#### 📄 `Variables.java`
**Path:** `basic/Variables.java` | **Lines:** 310

**Description:**  
Comprehensive guide to Java data types, variable declaration, and type casting.

**Key Concepts:**
- **Primitive types:** `byte`, `short`, `int`, `long`, `float`, `double`, `char`, `boolean`
- **Reference types:** Objects, arrays, strings
- Variable naming conventions (camelCase)
- **Type casting:** Implicit (widening) and explicit (narrowing)
- **Constants:** Using `final` keyword
- Variable scope (local, instance, class)
- Static vs instance variables (`static` modifier)

**Topics Covered:**
- Size and ranges of all primitive types
- Default values for class variables
- Literal notation (binary, hex, underscores in numbers)
- Wrapper classes (`Integer`, `Double`, `Boolean`, etc.)

---

#### 📄 `Operators.java`
**Path:** `basic/Operators.java` | **Lines:** 99

**Description:**  
Complete guide to all Java operators with practical examples.

**Key Concepts:**
- **Arithmetic:** `+`, `-`, `*`, `/`, `%`
- **Unary:** `++`, `--`, `!`, `~` (prefix vs postfix increment)
- **Relational:** `==`, `!=`, `<`, `>`, `<=`, `>=`
- **Logical:** `&&`, `||`, `!` (short-circuit evaluation)
- **Bitwise:** `&`, `|`, `^`, `<<`, `>>`, `~`
- **Assignment:** `=`, `+=`, `-=`, `*=`, `/=`, `%=`
- **Ternary:** `condition ? trueValue : falseValue`
- **instanceof:** Type checking operator
- **Operator precedence** rules

**Practical Examples:**
- Short-circuit evaluation preventing division by zero
- Bitwise operations on binary numbers
- Nested ternary for grade calculation

---

#### 📄 `ControlFlow.java`
**Path:** `basic/ControlFlow.java` | **Lines:** 155

**Description:**  
Comprehensive coverage of decision-making structures in Java.

**Key Concepts:**
- **if-else** statements (simple, ladder, nested)
- **Traditional switch** with `break` and fall-through
- **Switch with String** (Java 7+)
- **Enhanced switch expressions** (Java 14+) with arrow syntax
- **yield** keyword for complex switch blocks
- Pattern matching in switch cases

**Practical Examples:**
- Leap year calculation
- Finding largest of three numbers
- Simple calculator using switch expression

---

#### 📄 `Loops.java`
**Path:** `basic/Loops.java` | **Lines:** 184

**Description:**  
Mastering iteration with all loop types and control statements.

**Key Concepts:**
- **for loop:** Basic, decrementing, step increments, multiple variables
- **while loop:** Pre-condition testing
- **do-while loop:** Post-condition (executes at least once)
- **Enhanced for loop (for-each):** Iterating arrays and collections
- **Nested loops:** Multiplication tables, patterns
- **break:** Exit loop entirely
- **continue:** Skip current iteration
- **Labeled statements:** Breaking out of nested loops

**Practical Examples:**
- Factorial calculation
- Fibonacci series
- Prime number check
- Triangle patterns

---

#### 📄 `MyArrays.java`
**Path:** `basic/MyArrays.java` | **Lines:** 179

**Description:**  
Working with arrays and the Arrays utility class.

**Key Concepts:**
- **1D Arrays:** Declaration, initialization, accessing elements
- **2D Arrays:** Matrix operations, row-column traversal
- **Jagged arrays:** Rows of different lengths
- **Arrays utility class:** `sort()`, `binarySearch()`, `fill()`, `equals()`, `copyOf()`, `toString()`
- Array traversal (for loop, enhanced for, `Arrays.toString()`)

**Array Algorithms Covered:**
- Finding sum, average, min, max
- Linear search for elements
- Reversing an array in-place
- Removing duplicates using streams
- Rotating array elements

---

#### 📄 `Methods.java`
**Path:** `basic/Methods.java` | **Lines:** 174

**Description:**  
Functions in Java – declaration, parameters, return types, and recursion.

**Key Concepts:**
- Method declaration syntax
- **Parameters and return types**
- **Method overloading:** Same name, different parameters
- **Varargs:** Variable number of arguments (`int... numbers`)
- **Pass by value:** Primitives vs object references
- **Recursion:** Methods calling themselves

**Methods Demonstrated:**
| Method | Purpose |
|--------|---------|
| `greet()` | No parameters, no return |
| `add(int, int)` | Return value |
| `add(double, double)` | Overload with different types |
| `sumAll(int...)` | Varargs |
| `factorial(int)` | Recursive factorial |
| `fibonacci(int)` | Recursive Fibonacci |
| `isPrime(int)` | Prime check |
| `gcd(int, int)` | Euclidean algorithm |
| `power(int, int)` | Recursive power |
| `findMax(int[])` | Array processing |

---

#### 📄 `Strings.java`
**Path:** `basic/Strings.java` | **Lines:** 184

**Description:**  
Comprehensive String manipulation including StringBuilder and modern methods.

**Key Concepts:**
- String pool and `new String()` difference
- **Basic operations:** `length()`, `charAt()`, `indexOf()`, `lastIndexOf()`, `isEmpty()`, `isBlank()`
- **Substring & splitting:** `substring()`, `split()`, `String.join()`
- **Case conversion:** `toLowerCase()`, `toUpperCase()`
- **Trimming:** `trim()`, `strip()`, `stripLeading()`, `stripTrailing()` (Java 11+)
- **Search & replace:** `replace()`, `replaceAll()`, `contains()`, `startsWith()`, `endsWith()`
- **Comparison:** `equals()`, `equalsIgnoreCase()`, `compareTo()`
- **StringBuilder:** Mutable strings for efficient concatenation
- **Text blocks** (Java 15+): Multi-line strings

**Modern Methods (Java 11+):**
- `repeat(int)` – Repeat string n times
- `indent(int)` – Add indentation
- `isBlank()` – Check for whitespace-only

---

### 🟡 Level 2: Intermediate (9 Programs)

Object-Oriented Programming concepts, exception handling, file I/O, and regular expressions.

---

#### 📄 `OOPBasics.java`
**Path:** `intermediate/OOPBasics.java` | **Lines:** 168

**Description:**  
Introduction to classes, objects, and core OOP fundamentals.

**Key Concepts:**
- **Classes and objects:** Creating instances with `new`
- **Constructors:** Default, parameterized, full
- **Instance vs static members:** `this` keyword, static variables
- **Constructor chaining:** Using `this()` to call other constructors
- **Object comparison:** `==` vs `equals()`
- Overriding `toString()` and `equals()`

**Classes Demonstrated:**
- `Person` – Complete class with encapsulation, static counter
- `Car` – Constructor chaining example

---

#### 📄 `Inheritance.java`
**Path:** `intermediate/Inheritance.java` | **Lines:** 204

**Description:**  
Class hierarchy, extending classes, and method overriding.

**Key Concepts:**
- **extends keyword:** Creating subclasses
- **super keyword:** Calling parent constructor/methods
- **Method overriding:** `@Override` annotation
- **Multilevel inheritance:** Dog → Puppy chain
- **instanceof operator:** Type checking with pattern matching (Java 16+)
- **Protected access:** Inherited but encapsulated

**Class Hierarchies:**
- `Animal` → `Dog`, `Cat`
- `Dog` → `Puppy` (multilevel)
- `Vehicle` → `ElectricCar`

---

#### 📄 `Polymorphism.java`
**Path:** `intermediate/Polymorphism.java` | **Lines:** 274

**Description:**  
Compile-time and runtime polymorphism in action.

**Key Concepts:**
- **Method overloading (compile-time):** Same name, different signatures
- **Method overriding (runtime):** Dynamic method dispatch
- **Polymorphic arrays:** Parent type references holding child objects
- **Interface polymorphism:** Programming to interfaces
- **Covariant return types:** Returning more specific types in overrides
- **Factory pattern** introduction

**Classes Demonstrated:**
- `Calculator` – Method overloading (4 versions of `add()`)
- `Shape` hierarchy – Abstract class with `Circle`, `Rectangle`, `Triangle`
- `Playable` interface – `Song`, `Podcast` implementations
- `AnimalFactory` – Factory pattern with covariant returns

---

#### 📄 `Abstraction.java`
**Path:** `intermediate/Abstraction.java` | **Lines:** 238

**Description:**  
Abstract classes, abstract methods, and the Template Method pattern.

**Key Concepts:**
- **Abstract classes:** Cannot be instantiated directly
- **Abstract methods:** Must be implemented by subclasses
- **Concrete vs abstract methods** in abstract classes
- **Template Method pattern:** Algorithm skeleton with customizable steps
- Hook methods for optional override

**Class Hierarchies:**
- `BankAccount` → `SavingsAccount`, `CheckingAccount`
- `Employee` → `Developer`, `Manager`
- `DataProcessor` → `CSVProcessor`, `JSONProcessor` (Template Method)

---

#### 📄 `Interfaces.java`
**Path:** `intermediate/Interfaces.java` | **Lines:** 286

**Description:**  
Interface declaration, implementation, and modern interface features.

**Key Concepts:**
- Interface constants (`public static final` by default)
- **Multiple interface implementation**
- **Interface inheritance:** Combining interfaces
- **Default methods** (Java 8+): Providing implementation
- **Static methods** in interfaces (Java 8+)
- **Functional interfaces:** Single abstract method, `@FunctionalInterface`
- **Marker interfaces:** Empty interfaces for type marking

**Interfaces Demonstrated:**
- `Drawable` – Basic interface
- `Switchable`, `Connectable` → `SmartDevice` (inheritance)
- `Logger` – Default and static methods
- `Calculator` – Functional interface with lambda
- `Premium` – Marker interface

---

#### 📄 `Encapsulation.java`
**Path:** `intermediate/Encapsulation.java` | **Lines:** 229

**Description:**  
Data hiding, access modifiers, and immutability patterns.

**Key Concepts:**
- **Access modifiers:** `public`, `protected`, `default`, `private`
- **Getters and setters** with validation
- **Immutable classes:** `final` class, `final` fields, no setters
- **Defensive copying:** Protecting internal arrays
- **Builder pattern:** Constructing complex objects fluently
- **Records** (Java 16+): Compact immutable data classes

**Classes Demonstrated:**
- `Person` – Encapsulated with validated setters
- `ImmutableStudent` – Truly immutable with defensive copies
- `Computer` – Builder pattern implementation
- `Point` – Record with compact constructor validation

---

#### 📄 `ExceptionHandling.java`
**Path:** `intermediate/ExceptionHandling.java` | **Lines:** 205

**Description:**  
Exception handling, custom exceptions, and resource management.

**Key Concepts:**
- **try-catch-finally** blocks
- **Multiple catch blocks** and multi-catch (Java 7+)
- **try-with-resources:** Auto-closing (`AutoCloseable`)
- **throw** vs **throws:** Throwing and declaring exceptions
- **Checked vs unchecked exceptions**
- **Custom exceptions:** Extending `Exception`
- **Exception chaining:** Wrapping cause exceptions

**Custom Exceptions:**
- `InsufficientFundsException` – With amount and balance details
- `ProcessingException` – Exception chaining

**Common Exceptions Covered:**
`NullPointerException`, `ArrayIndexOutOfBoundsException`, `ArithmeticException`, `NumberFormatException`, `ClassCastException`, `IOException`, `FileNotFoundException`

---

#### 📄 `FileIO.java`
**Path:** `intermediate/FileIO.java` | **Lines:** 214

**Description:**  
File reading, writing, and serialization using both legacy and NIO APIs.

**Key Concepts:**
- **File class:** Creating, checking, listing files
- **FileWriter/FileReader:** Character-based I/O
- **BufferedWriter/BufferedReader:** Efficient I/O with buffering
- **PrintWriter:** Formatted output to files
- **NIO.2 (java.nio.file):** `Files`, `Path`, `Paths` classes
- `Files.readAllLines()`, `Files.write()`, `Files.lines()` (streaming)
- **Serialization:** `ObjectOutputStream`, `ObjectInputStream`
- **transient keyword:** Excluding fields from serialization

---

#### 📄 `RegexComplete.java`
**Path:** `intermediate/RegexComplete.java` | **Lines:** 310

**Description:**  
Complete guide to regular expressions for pattern matching and text processing.

**Key Concepts:**
- **Pattern and Matcher classes**
- **Character classes:** `[abc]`, `[a-z]`, `\d`, `\w`, `\s`
- **Quantifiers:** `*`, `+`, `?`, `{n}`, `{n,m}`
- **Anchors:** `^`, `$`, `\b` (word boundary)
- **Groups and capturing:** `()`, backreferences
- **Lookahead/Lookbehind:** `(?=...)`, `(?<=...)`
- **String methods:** `matches()`, `split()`, `replaceAll()`
- **Named groups** (Java 7+)

**Practical Patterns:**
- Email validation
- Phone number matching
- URL extraction
- Password strength checking

---

### 🟠 Level 3: Advanced (12 Programs)

Collections framework, generics, functional programming, streams, and modern Java features.

---

#### 📄 `Collections.java`
**Path:** `advanced/Collections.java` | **Lines:** ~180

**Description:**  
Complete guide to the Java Collections Framework.

**Key Concepts:**
- **List:** `ArrayList`, `LinkedList` – Ordered, allows duplicates
- **Set:** `HashSet`, `LinkedHashSet`, `TreeSet` – No duplicates
- **Map:** `HashMap`, `LinkedHashMap`, `TreeMap` – Key-value pairs
- **Queue:** `LinkedList`, `PriorityQueue` – FIFO processing
- **Deque:** `ArrayDeque` – Double-ended queue
- **Collections utility class:** `sort()`, `reverse()`, `shuffle()`, `binarySearch()`

---

#### 📄 `Generics.java`
**Path:** `advanced/Generics.java` | **Lines:** ~185

**Description:**  
Type-safe programming with generics.

**Key Concepts:**
- **Generic classes:** `Box<T>`, `Pair<K, V>`
- **Generic methods**
- **Bounded type parameters:** `<T extends Number>`
- **Wildcards:** `?`, `? extends T`, `? super T`
- **Type erasure** and its implications
- Generic interfaces and implementations

---

#### 📄 `LambdaExpressions.java`
**Path:** `advanced/LambdaExpressions.java` | **Lines:** ~195

**Description:**  
Functional programming basics with lambda expressions.

**Key Concepts:**
- Lambda syntax: `(params) -> expression`
- Functional interfaces: `Predicate`, `Function`, `Consumer`, `Supplier`
- Method references: `Class::method`
- Effectively final variables in lambdas
- Lambda vs anonymous class

---

#### 📄 `LambdaAdvanced.java`
**Path:** `advanced/LambdaAdvanced.java` | **Lines:** ~475

**Description:**  
Advanced functional programming techniques.

**Key Concepts:**
- **Currying:** Breaking multi-parameter functions
- **Memoization:** Caching function results
- **Higher-order functions:** Functions returning functions
- **Function composition:** `andThen()`, `compose()`
- **Partial application**
- Custom functional interfaces

---

#### 📄 `OptionalDeepDive.java`
**Path:** `advanced/OptionalDeepDive.java` | **Lines:** ~370

**Description:**  
Complete guide to the Optional API for null-safe programming.

**Key Concepts:**
- Creating: `Optional.of()`, `Optional.ofNullable()`, `Optional.empty()`
- Accessing: `get()`, `orElse()`, `orElseGet()`, `orElseThrow()`
- Transforming: `map()`, `flatMap()`, `filter()`
- Terminal: `ifPresent()`, `ifPresentOrElse()` (Java 9+)
- Chaining Optional operations
- When to use (and not use) Optional

---

#### 📄 `StreamAPI.java`
**Path:** `advanced/StreamAPI.java` | **Lines:** ~210

**Description:**  
Stream operations for declarative data processing.

**Key Concepts:**
- **Intermediate operations:** `filter()`, `map()`, `flatMap()`, `sorted()`, `distinct()`, `limit()`, `skip()`
- **Terminal operations:** `collect()`, `forEach()`, `reduce()`, `count()`, `findFirst()`, `anyMatch()`
- **Collectors:** `toList()`, `toSet()`, `toMap()`, `joining()`, `groupingBy()`, `partitioningBy()`
- Parallel streams
- Primitive streams: `IntStream`, `LongStream`, `DoubleStream`

---

#### 📄 `StreamAdvanced.java`
**Path:** `advanced/StreamAdvanced.java` | **Lines:** ~380

**Description:**  
Advanced stream operations and custom collectors.

**Key Concepts:**
- **Complex grouping:** Multi-level `groupingBy()`
- **Teeing collector** (Java 12+): Combining two collectors
- **Custom collectors:** `Collector.of()`
- **Stream performance** considerations
- Infinite streams with `generate()` and `iterate()`

---

#### 📄 `Multithreading.java`
**Path:** `advanced/Multithreading.java` | **Lines:** ~220

**Description:**  
Thread creation, synchronization, and basic concurrency.

**Key Concepts:**
- **Creating threads:** Extending `Thread`, implementing `Runnable`
- **Thread lifecycle:** NEW, RUNNABLE, BLOCKED, WAITING, TERMINATED
- **synchronized keyword:** Methods and blocks
- **volatile keyword:** Visibility guarantee
- **wait(), notify(), notifyAll():** Inter-thread communication
- **ReentrantLock:** Explicit locking
- Thread-safe operations

---

#### 📄 `DesignPatterns.java`
**Path:** `advanced/DesignPatterns.java` | **Lines:** ~275

**Description:**  
Common design patterns with Java implementations.

**Patterns Covered:**
| Pattern | Type | Description |
|---------|------|-------------|
| **Singleton** | Creational | Single instance guarantee |
| **Factory** | Creational | Object creation abstraction |
| **Abstract Factory** | Creational | Family of related objects |
| **Builder** | Creational | Complex object construction |
| **Observer** | Behavioral | Event notification |
| **Strategy** | Behavioral | Interchangeable algorithms |
| **Decorator** | Structural | Dynamic behavior addition |

---

#### 📄 `RecordsAndSealed.java`
**Path:** `advanced/RecordsAndSealed.java` | **Lines:** ~385

**Description:**  
Modern Java features (Java 14-21).

**Key Concepts:**
- **Records:** Immutable data carriers with auto-generated methods
- **Sealed classes:** Restricting inheritance hierarchy
- **Pattern matching for instanceof** (Java 16+)
- **Pattern matching in switch** (Java 21)
- **Record patterns** (Java 21)
- Compact constructors in records

---

#### 📄 `DateTimeComplete.java`
**Path:** `advanced/DateTimeComplete.java` | **Lines:** ~350

**Description:**  
Modern date/time API (java.time package).

**Key Concepts:**
- **LocalDate, LocalTime, LocalDateTime:** Date/time without timezone
- **ZonedDateTime, OffsetDateTime:** Timezone-aware
- **Instant:** Machine timestamp
- **Duration, Period:** Time/date-based amounts
- **DateTimeFormatter:** Parsing and formatting
- **TemporalAdjusters:** First/last day of month, next weekday
- Converting legacy Date/Calendar

---

#### 📄 `HttpClientAPI.java`
**Path:** `advanced/HttpClientAPI.java` | **Lines:** ~335

**Description:**  
Modern HTTP client for web requests (Java 11+).

**Key Concepts:**
- **HttpClient:** Builder pattern configuration
- **HttpRequest:** GET, POST, PUT, DELETE
- **HttpResponse:** Body handlers and status codes
- **Synchronous vs asynchronous** requests
- **CompletableFuture** for async handling
- Sending JSON data
- Custom headers and timeouts

---

### 🔴 Level 4: Expert (9 Programs)

Advanced concurrency, reflection, data structures, algorithms, and JVM internals.

---

#### 📄 `ConcurrencyAdvanced.java`
**Path:** `expert/ConcurrencyAdvanced.java` | **Lines:** ~210

**Description:**  
Advanced concurrency utilities and patterns.

**Key Concepts:**
- **ExecutorService:** Thread pool management
- **Callable and Future:** Returning results from threads
- **CompletableFuture:** Composable async programming
- **Fork/Join framework:** Divide-and-conquer parallelism
- **CountDownLatch, CyclicBarrier:** Synchronization primitives
- **Semaphore:** Resource limiting
- **ReadWriteLock:** Concurrent read access

---

#### 📄 `ReflectionAPI.java`
**Path:** `expert/ReflectionAPI.java` | **Lines:** ~225

**Description:**  
Runtime class inspection and dynamic invocation.

**Key Concepts:**
- **Class object:** `getClass()`, `Class.forName()`
- **Inspecting:** Fields, methods, constructors, annotations
- **Accessing private members:** `setAccessible(true)`
- **Dynamic instantiation:** `newInstance()`
- **Method invocation:** `invoke()`
- **Proxy classes:** Dynamic interface implementation

---

#### 📄 `AnnotationProcessing.java`
**Path:** `expert/AnnotationProcessing.java` | **Lines:** ~275

**Description:**  
Creating and processing custom annotations.

**Key Concepts:**
- **Defining annotations:** `@interface`
- **Meta-annotations:** `@Retention`, `@Target`, `@Documented`
- **Retention policies:** SOURCE, CLASS, RUNTIME
- **Annotation elements:** Default values
- **Runtime processing:** Reading with reflection
- **Practical applications:**
  - `@JsonField` – Custom JSON serialization
  - `@Validate`, `@NotEmpty`, `@Min` – Bean validation
  - `@Inject`, `@Service` – Dependency injection
  - `@Loggable` – Method logging
  - `@Schedule` – Task scheduling (repeatable)

---

#### 📄 `DataStructures.java`
**Path:** `expert/DataStructures.java` | **Lines:** ~370

**Description:**  
Implementing core data structures from scratch.

**Data Structures Implemented:**
| Structure | Operations |
|-----------|------------|
| **Singly Linked List** | Add, remove, reverse, detect cycle |
| **Binary Search Tree** | Insert, search, delete, traversals (inorder, preorder, postorder, level-order) |
| **Min-Heap** | Insert, extractMin, heapify |
| **Custom HashMap** | Put, get, collision handling |
| **Graph (Adjacency List)** | Add vertex/edge, BFS, DFS |

---

#### 📄 `Algorithms.java`
**Path:** `expert/Algorithms.java` | **Lines:** ~370

**Description:**  
Classic algorithms implementation.

**Algorithms Covered:**

| Category | Algorithms |
|----------|-----------|
| **Sorting** | Bubble Sort, Selection Sort, Insertion Sort, Merge Sort, Quick Sort, Heap Sort |
| **Searching** | Linear Search, Binary Search, Jump Search |
| **Graph** | Dijkstra's Shortest Path, BFS, DFS |
| **Dynamic Programming** | Fibonacci, Knapsack, Longest Common Subsequence |
| **Backtracking** | N-Queens, Subset Sum |

**Complexity Analysis Included** for each algorithm.

---

#### 📄 `MemoryManagement.java`
**Path:** `expert/MemoryManagement.java` | **Lines:** ~260

**Description:**  
JVM memory model and garbage collection.

**Key Concepts:**
- **JVM memory areas:** Heap, Stack, Metaspace, Code Cache
- **Garbage collection:** Generational GC, GC roots
- **Reference types:**
  - `StrongReference` – Normal references
  - `WeakReference` – Collected when memory needed
  - `SoftReference` – Collected before OOM
  - `PhantomReference` – Post-mortem cleanup
- **Memory leaks:** Causes and detection
- **JVM flags:** `-Xms`, `-Xmx`, `-XX:+PrintGC`
- **Object lifecycle:** Finalization, cleaner

---

#### 📄 `VirtualThreads.java`
**Path:** `expert/VirtualThreads.java` | **Lines:** ~290

**Description:**  
Java 21 virtual threads for massive concurrency.

**Key Concepts:**
- **Platform threads vs Virtual threads**
- **Creating virtual threads:** `Thread.ofVirtual()`
- **Structured concurrency** (preview)
- **Thread-per-task model** at million-thread scale
- Virtual thread executors
- Pinning and carrier threads
- Migration from platform threads

---

#### 📄 `FunctionalPatterns.java`
**Path:** `expert/FunctionalPatterns.java` | **Lines:** ~520

**Description:**  
Advanced functional programming patterns and monads.

**Key Concepts:**
- **Maybe Monad:** Null-safe chaining
- **Either Monad:** Error handling (Left/Right)
- **Try Monad:** Exception as values
- **Lazy evaluation:** Deferred computation
- **Memoization patterns**
- **Function composition** and pipelines
- **Trampolining:** Stack-safe recursion
- **Lens pattern:** Immutable data access

---

#### 📄 `JDBCComplete.java`
**Path:** `expert/JDBCComplete.java` | **Lines:** ~480

**Description:**  
Comprehensive database operations with JDBC.

**Key Concepts:**
- **Connection management:** DriverManager, DataSource
- **CRUD operations:** PreparedStatement for security
- **Batch processing:** Bulk inserts/updates
- **Transactions:** commit, rollback, savepoints
- **Connection pooling** concepts
- **DAO pattern:** Data Access Object implementation
- **ResultSet navigation:** Forward-only, scrollable
- **Stored procedures:** CallableStatement

---

## 📖 Documentation Style

Each program includes:
- **Javadoc comments** for classes and methods
- **Inline comments** explaining logic
- **Section headers** for easy navigation
- **Practical examples** with expected output
- **Exercises** for self-practice

---

## 🎯 Tips for Learners

1. **Start with Basic** – Even if you know programming, review Java syntax
2. **Type the code** – Don't just read, type it yourself
3. **Experiment** – Modify the code and observe changes
4. **Read the comments** – They explain the "why" behind the code
5. **Complete exercises** – Each file has practice problems

---

## 📋 Prerequisites by Level

| Level | Java Version | Key Requirements |
|-------|--------------|------------------|
| Basic | Java 8+ | Core JDK |
| Intermediate | Java 8+ | Core JDK |
| Advanced | Java 11-17 | HttpClient (11+), Records (16+) |
| Expert | Java 17-21 | Virtual Threads (21), Pattern Matching |

---

## 🔧 Running Programs

### Single File
```bash
javac basic/HelloWorld.java
java -cp basic HelloWorld
```

### With Dependencies (same package)
```bash
javac intermediate/*.java
java -cp intermediate OOPBasics
```

### For Modern Features (Java 21)
```bash
java --enable-preview expert/VirtualThreads.java
```

---

*Created by Hareram Ray with ❤️ for Java learners*
