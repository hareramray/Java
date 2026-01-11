/**
 * ABSTRACTION IN JAVA - Abstract Classes and Methods
 * @author Java Learning Collection
 */
public class Abstraction {

    public static void main(String[] args) {
        
        // ==================== ABSTRACT CLASS USAGE ====================
        System.out.println("=== ABSTRACT CLASS USAGE ===");
        
        // Cannot instantiate abstract class
        // BankAccount account = new BankAccount(); // Error!
        
        // Use concrete subclasses
        BankAccount savings = new SavingsAccount("SA001", 1000, 3.5);
        BankAccount checking = new CheckingAccount("CA001", 500, 100);
        
        savings.deposit(500);
        savings.displayInfo();
        savings.applyInterest();
        savings.displayInfo();
        
        System.out.println();
        
        checking.deposit(200);
        checking.withdraw(800);  // Within overdraft
        checking.displayInfo();
        
        // ==================== ABSTRACT METHODS ====================
        System.out.println("\n=== ABSTRACT METHODS IN ACTION ===");
        
        Employee[] employees = {
            new Developer("Alice", 5000, "Java"),
            new Manager("Bob", 6000, 3),
            new Developer("Charlie", 4500, "Python")
        };
        
        double totalPayroll = 0;
        for (Employee emp : employees) {
            double salary = emp.calculateSalary();
            totalPayroll += salary;
            System.out.printf("%s: $%.2f%n", emp.getName(), salary);
        }
        System.out.printf("Total Payroll: $%.2f%n", totalPayroll);
        
        // ==================== TEMPLATE METHOD PATTERN ====================
        System.out.println("\n=== TEMPLATE METHOD PATTERN ===");
        
        DataProcessor csvProcessor = new CSVProcessor();
        DataProcessor jsonProcessor = new JSONProcessor();
        
        csvProcessor.process("data.csv");
        System.out.println();
        jsonProcessor.process("data.json");
        
        System.out.println("\n=== EXERCISES ===");
        System.out.println("1. Create abstract Vehicle with abstract startEngine()");
        System.out.println("2. Create abstract Game with play() template method");
        System.out.println("3. Create abstract Report with different output formats");
    }
}

// ==================== ABSTRACT CLASS: BANK ACCOUNT ====================

abstract class BankAccount {
    protected String accountNumber;
    protected double balance;
    
    public BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    
    // Concrete methods
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: $" + amount);
        }
    }
    
    public void displayInfo() {
        System.out.println("Account: " + accountNumber + ", Balance: $" + balance);
    }
    
    // Abstract methods - must be implemented by subclasses
    public abstract void withdraw(double amount);
    public abstract void applyInterest();
}

class SavingsAccount extends BankAccount {
    private double interestRate;
    
    public SavingsAccount(String accountNumber, double balance, double interestRate) {
        super(accountNumber, balance);
        this.interestRate = interestRate;
    }
    
    @Override
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: $" + amount);
        } else {
            System.out.println("Insufficient funds!");
        }
    }
    
    @Override
    public void applyInterest() {
        double interest = balance * interestRate / 100;
        balance += interest;
        System.out.println("Interest applied: $" + interest);
    }
}

class CheckingAccount extends BankAccount {
    private double overdraftLimit;
    
    public CheckingAccount(String accountNumber, double balance, double overdraftLimit) {
        super(accountNumber, balance);
        this.overdraftLimit = overdraftLimit;
    }
    
    @Override
    public void withdraw(double amount) {
        if (amount <= balance + overdraftLimit) {
            balance -= amount;
            System.out.println("Withdrawn: $" + amount);
        } else {
            System.out.println("Exceeds overdraft limit!");
        }
    }
    
    @Override
    public void applyInterest() {
        // Checking accounts typically don't earn interest
        System.out.println("No interest for checking accounts.");
    }
}

// ==================== ABSTRACT CLASS: EMPLOYEE ====================

abstract class Employee {
    protected String name;
    protected double baseSalary;
    
    public Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }
    
    public String getName() { return name; }
    
    // Abstract method
    public abstract double calculateSalary();
}

class Developer extends Employee {
    private String language;
    
    public Developer(String name, double baseSalary, String language) {
        super(name, baseSalary);
        this.language = language;
    }
    
    @Override
    public double calculateSalary() {
        // Developers get 10% bonus
        return baseSalary * 1.10;
    }
}

class Manager extends Employee {
    private int teamSize;
    
    public Manager(String name, double baseSalary, int teamSize) {
        super(name, baseSalary);
        this.teamSize = teamSize;
    }
    
    @Override
    public double calculateSalary() {
        // Managers get $100 per team member bonus
        return baseSalary + (teamSize * 100);
    }
}

// ==================== TEMPLATE METHOD PATTERN ====================

abstract class DataProcessor {
    // Template method - defines the algorithm structure
    public final void process(String filename) {
        readData(filename);
        processData();
        writeData();
    }
    
    // Abstract steps - implemented by subclasses
    protected abstract void readData(String filename);
    protected abstract void processData();
    
    // Hook method - optional override
    protected void writeData() {
        System.out.println("Writing processed data...");
    }
}

class CSVProcessor extends DataProcessor {
    @Override
    protected void readData(String filename) {
        System.out.println("Reading CSV file: " + filename);
    }
    
    @Override
    protected void processData() {
        System.out.println("Parsing CSV columns...");
    }
}

class JSONProcessor extends DataProcessor {
    @Override
    protected void readData(String filename) {
        System.out.println("Reading JSON file: " + filename);
    }
    
    @Override
    protected void processData() {
        System.out.println("Parsing JSON objects...");
    }
    
    @Override
    protected void writeData() {
        System.out.println("Writing to JSON format...");
    }
}
