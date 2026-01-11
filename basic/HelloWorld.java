/**
 * ============================================================================
 * HELLO WORLD - Your First Java Program
 * ============================================================================
 * 
 * This is the traditional first program every programmer writes. It introduces
 * the basic structure of a Java program and how to output text to the console.
 * 
 * KEY CONCEPTS:
 * - Class definition
 * - The main method (entry point)
 * - Print statements (print vs println)
 * - Comments (single-line, multi-line, Javadoc)
 * 
 * @author Java Learning Collection
 * @version 1.0
 * @since 2026-01-11
 */
public class HelloWorld {

    /**
     * The main method - Entry point of every Java application.
     * 
     * When you run a Java program, the JVM (Java Virtual Machine) looks for
     * this exact method signature and starts executing from here.
     * 
     * Breaking down the signature:
     * - public: Accessible from anywhere
     * - static: Can be called without creating an object
     * - void: Returns nothing
     * - main: The method name (must be exactly "main")
     * - String[] args: Command-line arguments passed to the program
     * 
     * @param args Command-line arguments (not used in this example)
     */
    public static void main(String[] args) {
        
        // =====================================================================
        // SECTION 1: Basic Print Statements
        // =====================================================================
        
        // println() prints text and moves to a new line
        System.out.println("Hello, World!");
        
        // print() prints text without moving to a new line
        System.out.print("Hello ");
        System.out.print("Java ");
        System.out.println("Programming!");  // This adds the newline
        
        // =====================================================================
        // SECTION 2: Escape Sequences
        // =====================================================================
        
        System.out.println("\n--- Escape Sequences Demo ---");
        
        // \n - New line
        System.out.println("Line 1\nLine 2\nLine 3");
        
        // \t - Tab
        System.out.println("Column1\tColumn2\tColumn3");
        
        // \" - Double quote
        System.out.println("She said, \"Hello!\"");
        
        // \\ - Backslash
        System.out.println("File path: C:\\Users\\Documents");
        
        // \r - Carriage return (moves cursor to beginning of line)
        System.out.println("ABCDE\rXY");  // Output: XYCDE
        
        // =====================================================================
        // SECTION 3: Formatted Output (printf)
        // =====================================================================
        
        System.out.println("\n--- Formatted Output Demo ---");
        
        String name = "Alice";
        int age = 25;
        double salary = 55000.50;
        
        // %s - String, %d - Integer, %f - Floating point
        System.out.printf("Name: %s, Age: %d, Salary: $%.2f%n", name, age, salary);
        
        // Width specifiers
        System.out.printf("|%10s|%5d|%10.2f|%n", "Bob", 30, 75000.0);
        System.out.printf("|%-10s|%-5d|%-10.2f|%n", "Bob", 30, 75000.0);  // Left-aligned
        
        // =====================================================================
        // SECTION 4: Multiple Print Methods Comparison
        // =====================================================================
        
        System.out.println("\n--- Print Methods Comparison ---");
        
        // Method 1: String concatenation with +
        int number = 42;
        System.out.println("The answer is " + number);
        
        // Method 2: Multiple arguments (doesn't work directly - use concatenation)
        System.out.println("Sum of 5 + 3 = " + (5 + 3));
        
        // Method 3: Using printf for precise formatting
        System.out.printf("Pi to 4 decimal places: %.4f%n", Math.PI);
        
        // =====================================================================
        // SECTION 5: System.out vs System.err
        // =====================================================================
        
        System.out.println("\n--- Output Streams Demo ---");
        
        // System.out - Standard output (normal messages)
        System.out.println("This is a normal message");
        
        // System.err - Standard error (error messages, typically shown in red)
        System.err.println("This is an error message");
        
        // =====================================================================
        // PRACTICE EXERCISES
        // =====================================================================
        
        System.out.println("\n========================================");
        System.out.println("PRACTICE EXERCISES");
        System.out.println("========================================");
        System.out.println("1. Print your name and age on separate lines");
        System.out.println("2. Create a simple receipt with formatted columns");
        System.out.println("3. Print a box made of asterisks (*) ");
        System.out.println("4. Print a quote with proper quotation marks");
        System.out.println("========================================");
    }
}

/*
 * ============================================================================
 * EXPECTED OUTPUT:
 * ============================================================================
 * 
 * Hello, World!
 * Hello Java Programming!
 * 
 * --- Escape Sequences Demo ---
 * Line 1
 * Line 2
 * Line 3
 * Column1	Column2	Column3
 * She said, "Hello!"
 * File path: C:\Users\Documents
 * XYCDE
 * 
 * --- Formatted Output Demo ---
 * Name: Alice, Age: 25, Salary: $55000.50
 * |       Bob|   30|  75000.00|
 * |Bob       |30   |75000.00  |
 * 
 * --- Print Methods Comparison ---
 * The answer is 42
 * Sum of 5 + 3 = 8
 * Pi to 4 decimal places: 3.1416
 * 
 * --- Output Streams Demo ---
 * This is a normal message
 * This is an error message
 * 
 * ============================================================================
 * KEY TAKEAWAYS:
 * ============================================================================
 * 1. Every Java program needs a class and a main method
 * 2. println() adds a newline, print() doesn't
 * 3. printf() allows formatted output with placeholders
 * 4. Use escape sequences for special characters
 * 5. System.out for normal output, System.err for errors
 * ============================================================================
 */
