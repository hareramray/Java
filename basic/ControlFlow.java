/**
 * CONTROL FLOW IN JAVA - If-Else, Switch, Ternary
 * @author Java Learning Collection
 */
public class ControlFlow {

    public static void main(String[] args) {
        
        // ==================== IF-ELSE STATEMENTS ====================
        System.out.println("=== IF-ELSE STATEMENTS ===");
        
        int age = 20;
        
        // Simple if
        if (age >= 18) {
            System.out.println("You are an adult");
        }
        
        // If-else
        int number = -5;
        if (number >= 0) {
            System.out.println(number + " is positive");
        } else {
            System.out.println(number + " is negative");
        }
        
        // If-else-if ladder
        int score = 85;
        if (score >= 90) {
            System.out.println("Grade: A");
        } else if (score >= 80) {
            System.out.println("Grade: B");
        } else if (score >= 70) {
            System.out.println("Grade: C");
        } else if (score >= 60) {
            System.out.println("Grade: D");
        } else {
            System.out.println("Grade: F");
        }
        
        // Nested if
        int num = 15;
        if (num > 0) {
            if (num % 2 == 0) {
                System.out.println(num + " is positive and even");
            } else {
                System.out.println(num + " is positive and odd");
            }
        }
        
        // ==================== SWITCH STATEMENT ====================
        System.out.println("\n=== SWITCH STATEMENT ===");
        
        int day = 3;
        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
            case 7:
                System.out.println("Weekend");
                break;
            default:
                System.out.println("Invalid day");
        }
        
        // Switch with String (Java 7+)
        String fruit = "apple";
        switch (fruit.toLowerCase()) {
            case "apple":
                System.out.println("Red or green fruit");
                break;
            case "banana":
                System.out.println("Yellow fruit");
                break;
            default:
                System.out.println("Unknown fruit");
        }
        
        // ==================== ENHANCED SWITCH (Java 14+) ====================
        System.out.println("\n=== ENHANCED SWITCH (Java 14+) ===");
        
        int month = 4;
        String season = switch (month) {
            case 12, 1, 2 -> "Winter";
            case 3, 4, 5 -> "Spring";
            case 6, 7, 8 -> "Summer";
            case 9, 10, 11 -> "Fall";
            default -> "Invalid";
        };
        System.out.println("Month " + month + " is in " + season);
        
        // Switch with yield
        int value = 2;
        String result = switch (value) {
            case 1 -> "One";
            case 2 -> {
                String msg = "Two";
                yield msg.toUpperCase();
            }
            default -> "Other";
        };
        System.out.println("Result: " + result);
        
        // ==================== PRACTICAL EXAMPLES ====================
        System.out.println("\n=== PRACTICAL EXAMPLES ===");
        
        // Check leap year
        int year = 2024;
        boolean isLeap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
        System.out.println(year + " is leap year: " + isLeap);
        
        // Find largest of three numbers
        int a = 25, b = 47, c = 31;
        int largest;
        if (a >= b && a >= c) {
            largest = a;
        } else if (b >= c) {
            largest = b;
        } else {
            largest = c;
        }
        System.out.println("Largest of " + a + "," + b + "," + c + ": " + largest);
        
        // Simple calculator
        char operator = '+';
        double n1 = 10, n2 = 5;
        double calcResult = switch (operator) {
            case '+' -> n1 + n2;
            case '-' -> n1 - n2;
            case '*' -> n1 * n2;
            case '/' -> n1 / n2;
            default -> 0;
        };
        System.out.println(n1 + " " + operator + " " + n2 + " = " + calcResult);
        
        System.out.println("\n=== EXERCISES ===");
        System.out.println("1. Determine if a character is vowel/consonant");
        System.out.println("2. Calculate electricity bill with slab rates");
        System.out.println("3. Create a menu-driven program using switch");
    }
}
