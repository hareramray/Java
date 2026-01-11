
/**
 * ============================================================================
 * STREAM API ADVANCED - Collectors, Grouping, and Complex Operations
 * ============================================================================
 * Deep dive into Stream operations with complex scenarios.
 * 
 * @author Hareram Ray
 * @version 1.0
 * @since 2026-01-11
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;
import static java.util.stream.Collectors.*;

public class StreamAdvanced {

    public static void main(String[] args) {

        // Sample data
        List<Employee> employees = createEmployees();

        // =====================================================================
        // SECTION 1: ADVANCED COLLECTORS
        // =====================================================================
        System.out.println("=".repeat(60));
        System.out.println("SECTION 1: ADVANCED COLLECTORS");
        System.out.println("=".repeat(60));

        // toMap with merge function
        Map<String, Double> salaryByDept = employees.stream()
                .collect(toMap(
                        Employee::getDepartment,
                        Employee::getSalary,
                        Double::sum // Merge function for duplicates
                ));
        System.out.println("Total salary by dept: " + salaryByDept);

        // toMap with custom map type
        LinkedHashMap<String, Employee> employeeById = employees.stream()
                .collect(toMap(
                        Employee::getId,
                        Function.identity(),
                        (e1, e2) -> e1,
                        LinkedHashMap::new));
        System.out.println("Ordered by ID: " + employeeById.keySet());

        // collectingAndThen - transform collector result
        String allNames = employees.stream()
                .map(Employee::getName)
                .collect(collectingAndThen(
                        joining(", "),
                        result -> "Employees: " + result));
        System.out.println(allNames);

        // Unmodifiable collection
        List<String> immutableNames = employees.stream()
                .map(Employee::getName)
                .collect(Collectors.toUnmodifiableList());

        // =====================================================================
        // SECTION 2: GROUPING AND PARTITIONING
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 2: GROUPING AND PARTITIONING");
        System.out.println("=".repeat(60));

        // Simple grouping
        Map<String, List<Employee>> byDept = employees.stream()
                .collect(groupingBy(Employee::getDepartment));
        System.out.println("By department: " + byDept.keySet());

        // Grouping with downstream collector
        Map<String, Long> countByDept = employees.stream()
                .collect(groupingBy(Employee::getDepartment, counting()));
        System.out.println("Count by dept: " + countByDept);

        Map<String, Double> avgSalaryByDept = employees.stream()
                .collect(groupingBy(
                        Employee::getDepartment,
                        averagingDouble(Employee::getSalary)));
        System.out.println("Avg salary by dept: " + avgSalaryByDept);

        // Grouping with mapping
        Map<String, List<String>> namesByDept = employees.stream()
                .collect(groupingBy(
                        Employee::getDepartment,
                        mapping(Employee::getName, toList())));
        System.out.println("Names by dept: " + namesByDept);

        // Multi-level grouping
        Map<String, Map<String, List<Employee>>> byDeptAndLevel = employees.stream()
                .collect(groupingBy(
                        Employee::getDepartment,
                        groupingBy(Employee::getLevel)));
        System.out.println("By dept and level: " + byDeptAndLevel);

        // Partitioning (special case of grouping - true/false)
        Map<Boolean, List<Employee>> seniorVsJunior = employees.stream()
                .collect(partitioningBy(e -> e.getYearsExp() >= 5));
        System.out.println("Seniors (5+ years): " + seniorVsJunior.get(true).size());
        System.out.println("Juniors (< 5 years): " + seniorVsJunior.get(false).size());

        // Partitioning with downstream
        Map<Boolean, Long> countSeniorJunior = employees.stream()
                .collect(partitioningBy(
                        e -> e.getSalary() > 70000,
                        counting()));
        System.out.println("High earners: " + countSeniorJunior);

        // =====================================================================
        // SECTION 3: REDUCING AND SUMMARIZING
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 3: REDUCING AND SUMMARIZING");
        System.out.println("=".repeat(60));

        // Summarizing statistics
        DoubleSummaryStatistics salaryStats = employees.stream()
                .collect(summarizingDouble(Employee::getSalary));
        System.out.println("Salary stats: " + salaryStats);
        System.out.println("  Sum: " + salaryStats.getSum());
        System.out.println("  Avg: " + salaryStats.getAverage());
        System.out.println("  Max: " + salaryStats.getMax());
        System.out.println("  Min: " + salaryStats.getMin());

        // Reducing with collector
        Optional<Employee> highestPaid = employees.stream()
                .collect(reducing((e1, e2) -> e1.getSalary() > e2.getSalary() ? e1 : e2));
        System.out.println("Highest paid: " + highestPaid.map(Employee::getName));

        // Max/Min by comparator
        Optional<Employee> oldestEmployee = employees.stream()
                .collect(maxBy(Comparator.comparingInt(Employee::getYearsExp)));
        System.out.println("Most experienced: " + oldestEmployee.map(Employee::getName));

        // =====================================================================
        // SECTION 4: FLATMAP OPERATIONS
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 4: FLATMAP OPERATIONS");
        System.out.println("=".repeat(60));

        // Flatten nested lists
        List<List<Integer>> nested = Arrays.asList(
                Arrays.asList(1, 2, 3),
                Arrays.asList(4, 5),
                Arrays.asList(6, 7, 8, 9));
        List<Integer> flat = nested.stream()
                .flatMap(List::stream)
                .collect(toList());
        System.out.println("Flattened: " + flat);

        // FlatMap with employees and skills
        Map<String, List<String>> deptSkills = new HashMap<>();
        deptSkills.put("Engineering", Arrays.asList("Java", "Python", "SQL"));
        deptSkills.put("Marketing", Arrays.asList("SEO", "Analytics", "Content"));

        List<String> allSkills = deptSkills.values().stream()
                .flatMap(List::stream)
                .distinct()
                .sorted()
                .collect(toList());
        System.out.println("All skills: " + allSkills);

        // Unique characters from words
        List<String> words = Arrays.asList("Hello", "World", "Java");
        List<String> uniqueChars = words.stream()
                .map(w -> w.split(""))
                .flatMap(Arrays::stream)
                .distinct()
                .sorted()
                .collect(toList());
        System.out.println("Unique chars: " + uniqueChars);

        // =====================================================================
        // SECTION 5: COMPLEX STREAM PIPELINES
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 5: COMPLEX PIPELINES");
        System.out.println("=".repeat(60));

        // Top 3 earners per department
        Map<String, List<Employee>> top3ByDept = employees.stream()
                .collect(groupingBy(
                        Employee::getDepartment,
                        collectingAndThen(
                                toList(),
                                list -> list.stream()
                                        .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                                        .limit(3)
                                        .collect(toList()))));
        top3ByDept.forEach((dept, emps) -> System.out.println(dept + " top 3: " +
                emps.stream().map(Employee::getName).collect(joining(", "))));

        // Average salary of employees with > 3 years experience per department
        Map<String, Double> avgSalaryExp = employees.stream()
                .filter(e -> e.getYearsExp() > 3)
                .collect(groupingBy(
                        Employee::getDepartment,
                        averagingDouble(Employee::getSalary)));
        System.out.println("Avg salary (exp > 3): " + avgSalaryExp);

        // Department with highest average salary
        String topDept = employees.stream()
                .collect(groupingBy(
                        Employee::getDepartment,
                        averagingDouble(Employee::getSalary)))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("None");
        System.out.println("Top paying dept: " + topDept);

        // =====================================================================
        // SECTION 6: PARALLEL STREAMS
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 6: PARALLEL STREAMS");
        System.out.println("=".repeat(60));

        // Convert to parallel
        long sum = LongStream.rangeClosed(1, 1_000_000)
                .parallel()
                .sum();
        System.out.println("Sum 1 to 1M: " + sum);

        // Parallel processing with collect
        List<Integer> numbers = IntStream.rangeClosed(1, 100)
                .boxed()
                .collect(toList());

        int parallelSum = numbers.parallelStream()
                .filter(n -> n % 2 == 0)
                .mapToInt(Integer::intValue)
                .sum();
        System.out.println("Parallel sum of evens: " + parallelSum);

        // Order matters - forEachOrdered
        System.out.print("Ordered parallel: ");
        IntStream.range(1, 6)
                .parallel()
                .forEachOrdered(n -> System.out.print(n + " "));
        System.out.println();

        // =====================================================================
        // SECTION 7: CUSTOM COLLECTORS
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 7: CUSTOM COLLECTORS");
        System.out.println("=".repeat(60));

        // Custom collector: concatenate with prefix/suffix
        String formatted = employees.stream()
                .map(Employee::getName)
                .collect(Collector.of(
                        StringBuilder::new, // Supplier
                        (sb, s) -> sb.append(sb.isEmpty() ? "" : ", ").append(s), // Accumulator
                        (sb1, sb2) -> sb1.append(", ").append(sb2), // Combiner
                        sb -> "[" + sb.toString() + "]" // Finisher
                ));
        System.out.println("Custom formatted: " + formatted);

        // Collector to Pair (highest and lowest)
        Map.Entry<Employee, Employee> minMax = employees.stream()
                .collect(teeing(
                        minBy(Comparator.comparingDouble(Employee::getSalary)),
                        maxBy(Comparator.comparingDouble(Employee::getSalary)),
                        (min, max) -> Map.entry(min.orElse(null), max.orElse(null))));
        System.out.println("Lowest: " + minMax.getKey().getName() +
                ", Highest: " + minMax.getValue().getName());

        // teeing collector (Java 12+)
        Map<String, DoubleSummaryStatistics> deptStats = employees.stream()
                .collect(groupingBy(
                        Employee::getDepartment,
                        summarizingDouble(Employee::getSalary)));
        deptStats.forEach((dept, stats) -> System.out.println(dept + ": avg=" + stats.getAverage() +
                ", count=" + stats.getCount()));

        System.out.println("\n" + "=".repeat(60));
        System.out.println("PROGRAM COMPLETE");
        System.out.println("=".repeat(60));
    }

    static List<Employee> createEmployees() {
        return Arrays.asList(
                new Employee("E001", "Alice", "Engineering", "Senior", 85000, 7),
                new Employee("E002", "Bob", "Engineering", "Junior", 55000, 2),
                new Employee("E003", "Charlie", "Marketing", "Senior", 75000, 8),
                new Employee("E004", "Diana", "Engineering", "Mid", 70000, 4),
                new Employee("E005", "Eve", "HR", "Senior", 65000, 6),
                new Employee("E006", "Frank", "Marketing", "Junior", 50000, 1),
                new Employee("E007", "Grace", "Engineering", "Senior", 90000, 10),
                new Employee("E008", "Henry", "HR", "Mid", 60000, 3),
                new Employee("E009", "Ivy", "Marketing", "Mid", 62000, 5),
                new Employee("E010", "Jack", "Engineering", "Junior", 58000, 2));
    }
}

class Employee {
    private String id;
    private String name;
    private String department;
    private String level;
    private double salary;
    private int yearsExp;

    public Employee(String id, String name, String department,
            String level, double salary, int yearsExp) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.level = level;
        this.salary = salary;
        this.yearsExp = yearsExp;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public String getLevel() {
        return level;
    }

    public double getSalary() {
        return salary;
    }

    public int getYearsExp() {
        return yearsExp;
    }

    @Override
    public String toString() {
        return name + "(" + department + ")";
    }
}
