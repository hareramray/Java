/**
 * LOOPS IN JAVA - For, While, Do-While, Enhanced For, Break/Continue
 * @author Java Learning Collection
 */
public class Loops {

    public static void main(String[] args) {
        
        // ==================== FOR LOOP ====================
        System.out.println("=== FOR LOOP ===");
        
        // Basic for loop
        System.out.print("Count 1-5: ");
        for (int i = 1; i <= 5; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
        
        // Decrementing
        System.out.print("Countdown: ");
        for (int i = 5; i >= 1; i--) {
            System.out.print(i + " ");
        }
        System.out.println();
        
        // Step by 2
        System.out.print("Even numbers 2-10: ");
        for (int i = 2; i <= 10; i += 2) {
            System.out.print(i + " ");
        }
        System.out.println();
        
        // Multiple variables
        System.out.println("Multiple variables:");
        for (int i = 0, j = 10; i < j; i++, j--) {
            System.out.println("  i=" + i + ", j=" + j);
        }
        
        // ==================== WHILE LOOP ====================
        System.out.println("\n=== WHILE LOOP ===");
        
        // Basic while
        int count = 1;
        System.out.print("While 1-5: ");
        while (count <= 5) {
            System.out.print(count + " ");
            count++;
        }
        System.out.println();
        
        // Sum until condition
        int sum = 0, num = 1;
        while (sum < 50) {
            sum += num;
            num++;
        }
        System.out.println("Sum when exceeds 50: " + sum + " (added 1 to " + (num-1) + ")");
        
        // ==================== DO-WHILE LOOP ====================
        System.out.println("\n=== DO-WHILE LOOP ===");
        
        // Executes at least once
        int n = 1;
        System.out.print("Do-While 1-5: ");
        do {
            System.out.print(n + " ");
            n++;
        } while (n <= 5);
        System.out.println();
        
        // Even with false condition, runs once
        int x = 10;
        do {
            System.out.println("This runs once even though x > 5: x=" + x);
        } while (x < 5);
        
        // ==================== ENHANCED FOR LOOP ====================
        System.out.println("\n=== ENHANCED FOR LOOP (for-each) ===");
        
        int[] numbers = {10, 20, 30, 40, 50};
        System.out.print("Array elements: ");
        for (int number : numbers) {
            System.out.print(number + " ");
        }
        System.out.println();
        
        String[] fruits = {"Apple", "Banana", "Cherry"};
        for (String fruit : fruits) {
            System.out.println("  Fruit: " + fruit);
        }
        
        // ==================== NESTED LOOPS ====================
        System.out.println("\n=== NESTED LOOPS ===");
        
        // Multiplication table
        System.out.println("Multiplication Table (1-3 x 1-5):");
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 5; j++) {
                System.out.printf("%4d", i * j);
            }
            System.out.println();
        }
        
        // Pattern: Right triangle
        System.out.println("\nTriangle pattern:");
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        
        // ==================== BREAK AND CONTINUE ====================
        System.out.println("\n=== BREAK AND CONTINUE ===");
        
        // Break - exit loop entirely
        System.out.print("Break at 5: ");
        for (int i = 1; i <= 10; i++) {
            if (i == 5) break;
            System.out.print(i + " ");
        }
        System.out.println();
        
        // Continue - skip current iteration
        System.out.print("Skip multiples of 3: ");
        for (int i = 1; i <= 10; i++) {
            if (i % 3 == 0) continue;
            System.out.print(i + " ");
        }
        System.out.println();
        
        // Labeled break (for nested loops)
        System.out.println("\nLabeled break:");
        outer:
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if (i == 2 && j == 2) {
                    System.out.println("  Breaking outer at i=2, j=2");
                    break outer;
                }
                System.out.println("  i=" + i + ", j=" + j);
            }
        }
        
        // ==================== PRACTICAL EXAMPLES ====================
        System.out.println("\n=== PRACTICAL EXAMPLES ===");
        
        // Factorial
        int factorial = 1;
        int factNum = 5;
        for (int i = 1; i <= factNum; i++) {
            factorial *= i;
        }
        System.out.println("Factorial of " + factNum + " = " + factorial);
        
        // Fibonacci
        System.out.print("Fibonacci (10 terms): ");
        int fib1 = 0, fib2 = 1;
        for (int i = 0; i < 10; i++) {
            System.out.print(fib1 + " ");
            int next = fib1 + fib2;
            fib1 = fib2;
            fib2 = next;
        }
        System.out.println();
        
        // Check prime
        int primeCheck = 17;
        boolean isPrime = true;
        for (int i = 2; i <= Math.sqrt(primeCheck); i++) {
            if (primeCheck % i == 0) {
                isPrime = false;
                break;
            }
        }
        System.out.println(primeCheck + " is prime: " + isPrime);
        
        System.out.println("\n=== EXERCISES ===");
        System.out.println("1. Print all prime numbers 1-100");
        System.out.println("2. Create a pyramid pattern");
        System.out.println("3. Reverse a number using while loop");
    }
}
