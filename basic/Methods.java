/**
 * METHODS IN JAVA - Declaration, Parameters, Return Types, Overloading
 * @author Java Learning Collection
 */
public class Methods {

    public static void main(String[] args) {
        
        // ==================== CALLING METHODS ====================
        System.out.println("=== CALLING METHODS ===");
        
        // No parameters, no return
        greet();
        
        // With parameters
        greetPerson("Alice");
        
        // With return value
        int sum = add(5, 3);
        System.out.println("5 + 3 = " + sum);
        
        // Multiple parameters
        double avg = average(85, 90, 78, 92, 88);
        System.out.println("Average: " + avg);
        
        // ==================== METHOD OVERLOADING ====================
        System.out.println("\n=== METHOD OVERLOADING ===");
        
        // Same name, different parameters
        System.out.println("add(2, 3) = " + add(2, 3));
        System.out.println("add(2.5, 3.5) = " + add(2.5, 3.5));
        System.out.println("add(1, 2, 3) = " + add(1, 2, 3));
        
        // ==================== PASS BY VALUE ====================
        System.out.println("\n=== PASS BY VALUE ===");
        
        int x = 10;
        System.out.println("Before modifyValue: x = " + x);
        modifyValue(x);
        System.out.println("After modifyValue: x = " + x);  // Still 10
        
        int[] arr = {1, 2, 3};
        System.out.println("Before modifyArray: " + java.util.Arrays.toString(arr));
        modifyArray(arr);
        System.out.println("After modifyArray: " + java.util.Arrays.toString(arr));  // Modified!
        
        // ==================== VARARGS ====================
        System.out.println("\n=== VARARGS (Variable Arguments) ===");
        
        System.out.println("Sum of 1,2: " + sumAll(1, 2));
        System.out.println("Sum of 1,2,3,4,5: " + sumAll(1, 2, 3, 4, 5));
        
        // ==================== RECURSION ====================
        System.out.println("\n=== RECURSION ===");
        
        System.out.println("Factorial(5) = " + factorial(5));
        System.out.println("Fibonacci(10) = " + fibonacci(10));
        
        // ==================== PRACTICAL EXAMPLES ====================
        System.out.println("\n=== PRACTICAL EXAMPLES ===");
        
        System.out.println("isPrime(17) = " + isPrime(17));
        System.out.println("isPrime(20) = " + isPrime(20));
        System.out.println("GCD(48, 18) = " + gcd(48, 18));
        System.out.println("Power(2, 10) = " + power(2, 10));
        
        int[] numbers = {3, 7, 2, 9, 1, 5};
        System.out.println("Max: " + findMax(numbers));
        System.out.println("Min: " + findMin(numbers));
        
        System.out.println("\n=== EXERCISES ===");
        System.out.println("1. Write a method to reverse a string");
        System.out.println("2. Write a method to check palindrome");
        System.out.println("3. Write a method to count digits in a number");
    }
    
    // ==================== METHOD DEFINITIONS ====================
    
    // No parameters, no return (void)
    static void greet() {
        System.out.println("Hello, World!");
    }
    
    // With parameter
    static void greetPerson(String name) {
        System.out.println("Hello, " + name + "!");
    }
    
    // With return value
    static int add(int a, int b) {
        return a + b;
    }
    
    // Overloaded: different parameter types
    static double add(double a, double b) {
        return a + b;
    }
    
    // Overloaded: different number of parameters
    static int add(int a, int b, int c) {
        return a + b + c;
    }
    
    // Varargs method
    static int sumAll(int... numbers) {
        int sum = 0;
        for (int n : numbers) {
            sum += n;
        }
        return sum;
    }
    
    // Average with varargs
    static double average(int... numbers) {
        return (double) sumAll(numbers) / numbers.length;
    }
    
    // Pass by value demo
    static void modifyValue(int x) {
        x = 100;  // Only modifies local copy
    }
    
    // Array reference demo
    static void modifyArray(int[] arr) {
        arr[0] = 999;  // Modifies original array
    }
    
    // Recursion: Factorial
    static long factorial(int n) {
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }
    
    // Recursion: Fibonacci
    static int fibonacci(int n) {
        if (n <= 1) return n;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }
    
    // Check prime
    static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
    
    // Greatest Common Divisor (Euclidean algorithm)
    static int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
    
    // Power function
    static long power(int base, int exp) {
        if (exp == 0) return 1;
        return base * power(base, exp - 1);
    }
    
    // Find max in array
    static int findMax(int[] arr) {
        int max = arr[0];
        for (int n : arr) if (n > max) max = n;
        return max;
    }
    
    // Find min in array
    static int findMin(int[] arr) {
        int min = arr[0];
        for (int n : arr) if (n < min) min = n;
        return min;
    }
}
