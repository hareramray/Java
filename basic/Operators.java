/**
 * OPERATORS IN JAVA - Complete Guide
 * Covers: Arithmetic, Unary, Relational, Logical, Bitwise, Assignment, Ternary
 * @author Java Learning Collection
 */
public class Operators {

    public static void main(String[] args) {
        
        // ==================== ARITHMETIC OPERATORS ====================
        System.out.println("=== ARITHMETIC OPERATORS ===");
        int a = 20, b = 7;
        System.out.println("a=" + a + ", b=" + b);
        System.out.println("a + b = " + (a + b));   // 27
        System.out.println("a - b = " + (a - b));   // 13
        System.out.println("a * b = " + (a * b));   // 140
        System.out.println("a / b = " + (a / b));   // 2 (integer division)
        System.out.println("a % b = " + (a % b));   // 6 (remainder)
        
        // ==================== UNARY OPERATORS ====================
        System.out.println("\n=== UNARY OPERATORS ===");
        int num = 10;
        System.out.println("++num (pre):  " + (++num)); // 11 (increment first)
        num = 10;
        System.out.println("num++ (post): " + (num++)); // 10 (use first, then increment)
        System.out.println("After num++:  " + num);      // 11
        System.out.println("!true = " + (!true));        // false
        System.out.println("~5 = " + (~5));              // -6 (bitwise NOT)
        
        // ==================== RELATIONAL OPERATORS ====================
        System.out.println("\n=== RELATIONAL OPERATORS ===");
        int p = 10, q = 20;
        System.out.println("p=" + p + ", q=" + q);
        System.out.println("p == q: " + (p == q)); // false
        System.out.println("p != q: " + (p != q)); // true
        System.out.println("p < q:  " + (p < q));  // true
        System.out.println("p > q:  " + (p > q));  // false
        System.out.println("p <= q: " + (p <= q)); // true
        System.out.println("p >= q: " + (p >= q)); // false
        
        // ==================== LOGICAL OPERATORS ====================
        System.out.println("\n=== LOGICAL OPERATORS ===");
        boolean t = true, f = false;
        System.out.println("true && true:  " + (t && t));  // true
        System.out.println("true && false: " + (t && f));  // false
        System.out.println("true || false: " + (t || f));  // true
        System.out.println("false || false:" + (f || f));  // false
        System.out.println("!true: " + (!t));              // false
        // Short-circuit: second operand not evaluated if result known
        int x = 0;
        boolean safe = (x != 0) && (10/x > 1); // No division by zero!
        System.out.println("Short-circuit prevented error: " + safe);
        
        // ==================== BITWISE OPERATORS ====================
        System.out.println("\n=== BITWISE OPERATORS ===");
        int m = 5, n = 3; // 5=0101, 3=0011
        System.out.println("5 & 3 = " + (m & n));   // 1 (AND)
        System.out.println("5 | 3 = " + (m | n));   // 7 (OR)
        System.out.println("5 ^ 3 = " + (m ^ n));   // 6 (XOR)
        System.out.println("8 << 1 = " + (8 << 1)); // 16 (left shift)
        System.out.println("8 >> 1 = " + (8 >> 1)); // 4 (right shift)
        
        // ==================== ASSIGNMENT OPERATORS ====================
        System.out.println("\n=== ASSIGNMENT OPERATORS ===");
        int z = 10;
        z += 5; System.out.println("z += 5: " + z);  // 15
        z -= 3; System.out.println("z -= 3: " + z);  // 12
        z *= 2; System.out.println("z *= 2: " + z);  // 24
        z /= 4; System.out.println("z /= 4: " + z);  // 6
        z %= 4; System.out.println("z %= 4: " + z);  // 2
        
        // ==================== TERNARY OPERATOR ====================
        System.out.println("\n=== TERNARY OPERATOR ===");
        int age = 18;
        String status = (age >= 18) ? "Adult" : "Minor";
        System.out.println("Age " + age + ": " + status);
        
        int score = 85;
        String grade = (score >= 90) ? "A" : (score >= 80) ? "B" : "C";
        System.out.println("Score " + score + ": Grade " + grade);
        
        // ==================== INSTANCEOF OPERATOR ====================
        System.out.println("\n=== INSTANCEOF OPERATOR ===");
        String str = "Hello";
        System.out.println("str instanceof String: " + (str instanceof String));
        System.out.println("str instanceof Object: " + (str instanceof Object));
        
        // ==================== OPERATOR PRECEDENCE ====================
        System.out.println("\n=== OPERATOR PRECEDENCE ===");
        System.out.println("2 + 3 * 4 = " + (2 + 3 * 4));   // 14 (not 20)
        System.out.println("(2 + 3) * 4 = " + ((2 + 3) * 4)); // 20
        
        System.out.println("\n=== EXERCISES ===");
        System.out.println("1. Check if number is even: num % 2 == 0");
        System.out.println("2. Swap using XOR: a^=b; b^=a; a^=b;");
        System.out.println("3. Absolute value: (n < 0) ? -n : n");
    }
}
