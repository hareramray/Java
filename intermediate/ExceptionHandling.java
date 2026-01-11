/**
 * EXCEPTION HANDLING IN JAVA - Try-Catch-Finally, Custom Exceptions
 * @author Java Learning Collection
 */
import java.io.*;

public class ExceptionHandling {

    public static void main(String[] args) {
        
        // ==================== BASIC TRY-CATCH ====================
        System.out.println("=== BASIC TRY-CATCH ===");
        
        try {
            int result = 10 / 0;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero!");
            System.out.println("Message: " + e.getMessage());
        }
        
        // ==================== MULTIPLE CATCH BLOCKS ====================
        System.out.println("\n=== MULTIPLE CATCH BLOCKS ===");
        
        try {
            int[] arr = {1, 2, 3};
            System.out.println(arr[5]);  // ArrayIndexOutOfBoundsException
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Invalid array index!");
        } catch (Exception e) {
            System.out.println("General error: " + e.getMessage());
        }
        
        // Multi-catch (Java 7+)
        try {
            String str = null;
            str.length();
        } catch (NullPointerException | ArithmeticException e) {
            System.out.println("Caught: " + e.getClass().getSimpleName());
        }
        
        // ==================== TRY-CATCH-FINALLY ====================
        System.out.println("\n=== TRY-CATCH-FINALLY ===");
        
        try {
            System.out.println("Try block executing...");
            int x = 10 / 2;
        } catch (Exception e) {
            System.out.println("Catch block");
        } finally {
            System.out.println("Finally block - ALWAYS executes!");
        }
        
        // ==================== TRY-WITH-RESOURCES ====================
        System.out.println("\n=== TRY-WITH-RESOURCES ===");
        
        // Auto-closes resources
        try (CustomResource resource = new CustomResource("TestResource")) {
            resource.doWork();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        // ==================== THROW AND THROWS ====================
        System.out.println("\n=== THROW AND THROWS ===");
        
        try {
            validateAge(15);
        } catch (IllegalArgumentException e) {
            System.out.println("Validation failed: " + e.getMessage());
        }
        
        try {
            processFile("nonexistent.txt");
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
        
        // ==================== CUSTOM EXCEPTIONS ====================
        System.out.println("\n=== CUSTOM EXCEPTIONS ===");
        
        BankAccount account = new BankAccount("12345", 1000);
        
        try {
            account.withdraw(500);
            account.withdraw(800);  // Should fail
        } catch (InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
            System.out.println("Attempted: $" + e.getAmount() + 
                             ", Available: $" + e.getBalance());
        }
        
        // ==================== EXCEPTION CHAINING ====================
        System.out.println("\n=== EXCEPTION CHAINING ===");
        
        try {
            processData();
        } catch (ProcessingException e) {
            System.out.println("Processing failed: " + e.getMessage());
            System.out.println("Caused by: " + e.getCause().getMessage());
        }
        
        // ==================== COMMON EXCEPTIONS ====================
        System.out.println("\n=== COMMON EXCEPTIONS ===");
        System.out.println("NullPointerException - Null reference access");
        System.out.println("ArrayIndexOutOfBoundsException - Invalid array index");
        System.out.println("ArithmeticException - Math errors (div by zero)");
        System.out.println("NumberFormatException - Invalid string to number");
        System.out.println("ClassCastException - Invalid type cast");
        System.out.println("IOException - Input/output errors");
        System.out.println("FileNotFoundException - File not found");
        
        System.out.println("\n=== EXERCISES ===");
        System.out.println("1. Create InvalidEmailException");
        System.out.println("2. Handle multiple exceptions in one program");
        System.out.println("3. Create exception hierarchy for e-commerce");
    }
    
    // Method that throws exception
    static void validateAge(int age) {
        if (age < 18) {
            throw new IllegalArgumentException("Must be 18 or older, got: " + age);
        }
        System.out.println("Age valid: " + age);
    }
    
    // Method that declares checked exception
    static void processFile(String filename) throws IOException {
        throw new FileNotFoundException("File not found: " + filename);
    }
    
    // Exception chaining
    static void processData() throws ProcessingException {
        try {
            Integer.parseInt("not a number");
        } catch (NumberFormatException e) {
            throw new ProcessingException("Data processing failed", e);
        }
    }
}

// ==================== AUTO-CLOSEABLE RESOURCE ====================

class CustomResource implements AutoCloseable {
    private String name;
    
    public CustomResource(String name) {
        this.name = name;
        System.out.println(name + " opened");
    }
    
    public void doWork() {
        System.out.println(name + " doing work...");
    }
    
    @Override
    public void close() {
        System.out.println(name + " closed automatically!");
    }
}

// ==================== CUSTOM EXCEPTION ====================

class InsufficientFundsException extends Exception {
    private double amount;
    private double balance;
    
    public InsufficientFundsException(String message, double amount, double balance) {
        super(message);
        this.amount = amount;
        this.balance = balance;
    }
    
    public double getAmount() { return amount; }
    public double getBalance() { return balance; }
}

class ProcessingException extends Exception {
    public ProcessingException(String message, Throwable cause) {
        super(message, cause);
    }
}

// ==================== BANK ACCOUNT WITH EXCEPTION ====================

class BankAccount {
    private String accountId;
    private double balance;
    
    public BankAccount(String accountId, double balance) {
        this.accountId = accountId;
        this.balance = balance;
    }
    
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException(
                "Insufficient funds for withdrawal",
                amount, balance);
        }
        balance -= amount;
        System.out.println("Withdrawn: $" + amount + ", Balance: $" + balance);
    }
}
