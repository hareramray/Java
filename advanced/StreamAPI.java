/**
 * STREAM API IN JAVA - Stream Operations, Collectors
 * @author Java Learning Collection
 */
import java.util.*;
import java.util.stream.*;

public class StreamAPI {

    public static void main(String[] args) {
        
        // ==================== CREATING STREAMS ====================
        System.out.println("=== CREATING STREAMS ===");
        
        // From collection
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David");
        Stream<String> streamFromList = names.stream();
        
        // From array
        String[] array = {"A", "B", "C"};
        Stream<String> streamFromArray = Arrays.stream(array);
        
        // Using Stream.of()
        Stream<Integer> streamOf = Stream.of(1, 2, 3, 4, 5);
        
        // Generate infinite stream
        Stream<Double> randomStream = Stream.generate(Math::random).limit(3);
        System.out.println("Random: " + randomStream.collect(Collectors.toList()));
        
        // Iterate
        Stream<Integer> iterateStream = Stream.iterate(0, n -> n + 2).limit(5);
        System.out.println("Even: " + iterateStream.collect(Collectors.toList()));
        
        // Range
        IntStream range = IntStream.range(1, 6);  // 1 to 5
        System.out.println("Range: " + range.boxed().collect(Collectors.toList()));
        
        // ==================== INTERMEDIATE OPERATIONS ====================
        System.out.println("\n=== INTERMEDIATE OPERATIONS ===");
        
        List<Integer> numbers = Arrays.asList(5, 2, 8, 1, 9, 3, 7, 4, 6);
        
        // filter - select elements matching condition
        List<Integer> evens = numbers.stream()
            .filter(n -> n % 2 == 0)
            .collect(Collectors.toList());
        System.out.println("Even numbers: " + evens);
        
        // map - transform elements
        List<Integer> squared = numbers.stream()
            .map(n -> n * n)
            .collect(Collectors.toList());
        System.out.println("Squared: " + squared);
        
        // sorted
        List<Integer> sorted = numbers.stream()
            .sorted()
            .collect(Collectors.toList());
        System.out.println("Sorted: " + sorted);
        
        // distinct
        List<Integer> dups = Arrays.asList(1, 2, 2, 3, 3, 3, 4);
        List<Integer> unique = dups.stream()
            .distinct()
            .collect(Collectors.toList());
        System.out.println("Distinct: " + unique);
        
        // limit & skip
        List<Integer> limited = numbers.stream()
            .skip(2)
            .limit(3)
            .collect(Collectors.toList());
        System.out.println("Skip 2, limit 3: " + limited);
        
        // peek - for debugging
        numbers.stream()
            .filter(n -> n > 5)
            .peek(n -> System.out.print("Processing: " + n + " | "))
            .collect(Collectors.toList());
        System.out.println();
        
        // ==================== TERMINAL OPERATIONS ====================
        System.out.println("\n=== TERMINAL OPERATIONS ===");
        
        // forEach
        System.out.print("ForEach: ");
        numbers.stream().forEach(n -> System.out.print(n + " "));
        System.out.println();
        
        // count
        long count = numbers.stream().filter(n -> n > 5).count();
        System.out.println("Count > 5: " + count);
        
        // reduce
        int sum = numbers.stream().reduce(0, Integer::sum);
        System.out.println("Sum: " + sum);
        
        Optional<Integer> max = numbers.stream().reduce(Integer::max);
        System.out.println("Max: " + max.orElse(0));
        
        // findFirst, findAny
        Optional<Integer> first = numbers.stream().filter(n -> n > 5).findFirst();
        System.out.println("First > 5: " + first.orElse(-1));
        
        // anyMatch, allMatch, noneMatch
        boolean anyEven = numbers.stream().anyMatch(n -> n % 2 == 0);
        boolean allPositive = numbers.stream().allMatch(n -> n > 0);
        boolean noneNegative = numbers.stream().noneMatch(n -> n < 0);
        System.out.println("anyEven: " + anyEven + ", allPositive: " + allPositive);
        
        // min, max
        Optional<Integer> min = numbers.stream().min(Integer::compareTo);
        System.out.println("Min: " + min.orElse(0));
        
        // ==================== COLLECTORS ====================
        System.out.println("\n=== COLLECTORS ===");
        
        List<Person> people = Arrays.asList(
            new Person("Alice", 25, "Engineering"),
            new Person("Bob", 30, "Marketing"),
            new Person("Charlie", 25, "Engineering"),
            new Person("David", 35, "Marketing"),
            new Person("Eve", 28, "Engineering")
        );
        
        // toList, toSet
        Set<String> departments = people.stream()
            .map(Person::getDepartment)
            .collect(Collectors.toSet());
        System.out.println("Departments: " + departments);
        
        // joining
        String allNames = people.stream()
            .map(Person::getName)
            .collect(Collectors.joining(", "));
        System.out.println("Names: " + allNames);
        
        // groupingBy
        Map<String, List<Person>> byDept = people.stream()
            .collect(Collectors.groupingBy(Person::getDepartment));
        System.out.println("Grouped by dept: " + byDept);
        
        // groupingBy with counting
        Map<String, Long> countByDept = people.stream()
            .collect(Collectors.groupingBy(Person::getDepartment, Collectors.counting()));
        System.out.println("Count by dept: " + countByDept);
        
        // partitioningBy
        Map<Boolean, List<Person>> over28 = people.stream()
            .collect(Collectors.partitioningBy(p -> p.getAge() > 28));
        System.out.println("Over 28: " + over28.get(true));
        
        // summarizing
        IntSummaryStatistics ageStats = people.stream()
            .collect(Collectors.summarizingInt(Person::getAge));
        System.out.println("Age stats: " + ageStats);
        
        // averaging
        double avgAge = people.stream()
            .collect(Collectors.averagingInt(Person::getAge));
        System.out.println("Average age: " + avgAge);
        
        // ==================== FLATMAP ====================
        System.out.println("\n=== FLATMAP ===");
        
        List<List<Integer>> nestedList = Arrays.asList(
            Arrays.asList(1, 2, 3),
            Arrays.asList(4, 5),
            Arrays.asList(6, 7, 8, 9)
        );
        
        List<Integer> flattened = nestedList.stream()
            .flatMap(List::stream)
            .collect(Collectors.toList());
        System.out.println("Flattened: " + flattened);
        
        // ==================== PARALLEL STREAMS ====================
        System.out.println("\n=== PARALLEL STREAMS ===");
        
        long start = System.currentTimeMillis();
        long seqSum = LongStream.rangeClosed(1, 10_000_000).sum();
        long seqTime = System.currentTimeMillis() - start;
        
        start = System.currentTimeMillis();
        long parSum = LongStream.rangeClosed(1, 10_000_000).parallel().sum();
        long parTime = System.currentTimeMillis() - start;
        
        System.out.println("Sequential: " + seqTime + "ms, Parallel: " + parTime + "ms");
        
        System.out.println("\n=== EXERCISES ===");
        System.out.println("1. Find second highest number in list");
        System.out.println("2. Group words by first letter");
        System.out.println("3. Find all pairs with sum equal to target");
    }
}

class Person {
    private String name;
    private int age;
    private String department;
    
    public Person(String name, int age, String department) {
        this.name = name;
        this.age = age;
        this.department = department;
    }
    
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getDepartment() { return department; }
    
    @Override
    public String toString() {
        return name + "(" + age + ")";
    }
}
