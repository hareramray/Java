/**
 * ============================================================================
 * VARIABLES AND DATA TYPES IN JAVA
 * ============================================================================
 * 
 * This program covers all primitive data types in Java, variable declaration,
 * initialization, type casting, and constants.
 * 
 * KEY CONCEPTS:
 * - 8 Primitive data types
 * - Reference types (brief intro)
 * - Variable naming conventions
 * - Type casting (implicit and explicit)
 * - Constants (final keyword)
 * - Variable scope
 * 
 * @author Java Learning Collection
 * @version 1.0
 * @since 2026-01-11
 */
public class Variables {

    // Class-level constant (static final)
    static final double PI = 3.14159265359;
    
    // Class-level variable (instance variable would need non-static context)
    static int classVariable = 100;

    public static void main(String[] args) {
        
        // =====================================================================
        // SECTION 1: PRIMITIVE DATA TYPES (8 types)
        // =====================================================================
        
        System.out.println("============================================");
        System.out.println("SECTION 1: PRIMITIVE DATA TYPES");
        System.out.println("============================================\n");
        
        // ---------------------------------------------------------------------
        // INTEGER TYPES (whole numbers)
        // ---------------------------------------------------------------------
        
        // byte: 8-bit signed integer (-128 to 127)
        byte smallNumber = 100;
        byte minByte = Byte.MIN_VALUE;  // -128
        byte maxByte = Byte.MAX_VALUE;  // 127
        System.out.println("byte: " + smallNumber + " (Range: " + minByte + " to " + maxByte + ")");
        
        // short: 16-bit signed integer (-32,768 to 32,767)
        short mediumNumber = 30000;
        short minShort = Short.MIN_VALUE;
        short maxShort = Short.MAX_VALUE;
        System.out.println("short: " + mediumNumber + " (Range: " + minShort + " to " + maxShort + ")");
        
        // int: 32-bit signed integer (most commonly used)
        int regularNumber = 2_000_000_000;  // Underscores for readability (Java 7+)
        int minInt = Integer.MIN_VALUE;
        int maxInt = Integer.MAX_VALUE;
        System.out.println("int: " + regularNumber + " (Range: " + minInt + " to " + maxInt + ")");
        
        // long: 64-bit signed integer (use 'L' suffix)
        long bigNumber = 9_000_000_000_000_000_000L;
        long minLong = Long.MIN_VALUE;
        long maxLong = Long.MAX_VALUE;
        System.out.println("long: " + bigNumber + " (Range: " + minLong + " to " + maxLong + ")");
        
        System.out.println();
        
        // ---------------------------------------------------------------------
        // FLOATING-POINT TYPES (decimal numbers)
        // ---------------------------------------------------------------------
        
        // float: 32-bit IEEE 754 floating point (use 'f' suffix)
        float floatNumber = 3.14159f;
        System.out.println("float: " + floatNumber + " (Precision: ~6-7 decimal digits)");
        
        // double: 64-bit IEEE 754 floating point (default for decimals)
        double doubleNumber = 3.141592653589793;
        System.out.println("double: " + doubleNumber + " (Precision: ~15-16 decimal digits)");
        
        // Scientific notation
        double scientificNotation = 1.5e10;  // 1.5 × 10^10
        System.out.println("Scientific notation: " + scientificNotation);
        
        System.out.println();
        
        // ---------------------------------------------------------------------
        // CHARACTER TYPE
        // ---------------------------------------------------------------------
        
        // char: 16-bit Unicode character
        char letter = 'A';
        char unicodeChar = '\u0041';  // Unicode for 'A'
        char numericChar = 65;        // ASCII value for 'A'
        System.out.println("char: '" + letter + "', Unicode: '" + unicodeChar + "', Numeric: '" + numericChar + "'");
        
        // Special characters
        char newLine = '\n';
        char tab = '\t';
        char singleQuote = '\'';
        System.out.println("Special chars - Tab:" + tab + "After tab, Quote: " + singleQuote);
        
        System.out.println();
        
        // ---------------------------------------------------------------------
        // BOOLEAN TYPE
        // ---------------------------------------------------------------------
        
        // boolean: true or false (only two values)
        boolean isJavaFun = true;
        boolean isFishMammal = false;
        System.out.println("boolean: isJavaFun = " + isJavaFun + ", isFishMammal = " + isFishMammal);
        
        // =====================================================================
        // SECTION 2: REFERENCE TYPES (Brief Introduction)
        // =====================================================================
        
        System.out.println("\n============================================");
        System.out.println("SECTION 2: REFERENCE TYPES");
        System.out.println("============================================\n");
        
        // String (not a primitive, but commonly used)
        String greeting = "Hello, Java!";
        System.out.println("String: " + greeting);
        
        // Arrays (covered in detail in Arrays.java)
        int[] numbers = {1, 2, 3, 4, 5};
        System.out.println("Array: " + java.util.Arrays.toString(numbers));
        
        // null - absence of a reference
        String nullString = null;
        System.out.println("null reference: " + nullString);
        
        // =====================================================================
        // SECTION 3: VARIABLE DECLARATION AND INITIALIZATION
        // =====================================================================
        
        System.out.println("\n============================================");
        System.out.println("SECTION 3: DECLARATION AND INITIALIZATION");
        System.out.println("============================================\n");
        
        // Declaration only (assigned default value in some contexts)
        int declaredOnly;
        
        // Declaration with initialization
        int declaredAndInitialized = 42;
        
        // Multiple declarations on one line (same type)
        int a = 1, b = 2, c = 3;
        
        // Late initialization
        declaredOnly = 100;  // Must be initialized before use
        
        System.out.println("Multiple vars: a=" + a + ", b=" + b + ", c=" + c);
        System.out.println("Late initialization: " + declaredOnly);
        
        // var keyword (Java 10+) - Type inference
        var inferredInt = 42;           // Compiler infers int
        var inferredString = "Hello";   // Compiler infers String
        var inferredDouble = 3.14;      // Compiler infers double
        
        System.out.println("Type inference - int: " + inferredInt + 
                          ", String: " + inferredString + 
                          ", double: " + inferredDouble);
        
        // =====================================================================
        // SECTION 4: TYPE CASTING
        // =====================================================================
        
        System.out.println("\n============================================");
        System.out.println("SECTION 4: TYPE CASTING");
        System.out.println("============================================\n");
        
        // Widening (Implicit) - Smaller to larger type (automatic, safe)
        int intValue = 100;
        long longValue = intValue;       // int to long (automatic)
        float floatValue = longValue;    // long to float (automatic)
        double doubleValue = floatValue; // float to double (automatic)
        
        System.out.println("Widening: int(" + intValue + ") -> long(" + longValue + 
                          ") -> float(" + floatValue + ") -> double(" + doubleValue + ")");
        
        // Narrowing (Explicit) - Larger to smaller type (manual, may lose data)
        double largeDouble = 123.456789;
        float narrowFloat = (float) largeDouble;   // May lose precision
        long narrowLong = (long) largeDouble;      // Loses decimal part
        int narrowInt = (int) narrowLong;
        byte narrowByte = (byte) narrowInt;        // May overflow
        
        System.out.println("Narrowing: double(" + largeDouble + ") -> float(" + narrowFloat + 
                          ") -> long(" + narrowLong + ") -> int(" + narrowInt + 
                          ") -> byte(" + narrowByte + ")");
        
        // Overflow example
        int overflowDemo = 130;
        byte overflowed = (byte) overflowDemo;  // 130 overflows byte (-128 to 127)
        System.out.println("Overflow: int(130) -> byte(" + overflowed + ") [Wrapped around!]");
        
        // char to int and vice versa
        char character = 'Z';
        int charAsInt = character;  // Implicit (char to int)
        char intAsChar = (char) 90; // Explicit (int to char)
        System.out.println("char <-> int: 'Z' = " + charAsInt + ", 90 = '" + intAsChar + "'");
        
        // =====================================================================
        // SECTION 5: CONSTANTS (final keyword)
        // =====================================================================
        
        System.out.println("\n============================================");
        System.out.println("SECTION 5: CONSTANTS");
        System.out.println("============================================\n");
        
        // Local constant
        final int MAX_USERS = 100;
        final double GRAVITY = 9.81;
        
        // Using class-level constant
        double circumference = 2 * PI * 5;  // Circle with radius 5
        
        System.out.println("MAX_USERS: " + MAX_USERS);
        System.out.println("GRAVITY: " + GRAVITY);
        System.out.println("PI: " + PI);
        System.out.println("Circumference (r=5): " + circumference);
        
        // Attempting to modify a constant would cause compile error:
        // MAX_USERS = 200;  // Error: cannot assign a value to final variable
        
        // =====================================================================
        // SECTION 6: NAMING CONVENTIONS
        // =====================================================================
        
        System.out.println("\n============================================");
        System.out.println("SECTION 6: NAMING CONVENTIONS");
        System.out.println("============================================\n");
        
        System.out.println("GOOD NAMING EXAMPLES:");
        System.out.println("  - Variables: firstName, totalAmount, isValid");
        System.out.println("  - Constants: MAX_SIZE, DEFAULT_VALUE, PI");
        System.out.println("  - Classes: StudentRecord, BankAccount");
        System.out.println("  - Methods: calculateTotal(), getUserName()");
        
        System.out.println("\nRULES:");
        System.out.println("  - Start with letter, $, or _ (not number)");
        System.out.println("  - Case-sensitive (age != Age != AGE)");
        System.out.println("  - No reserved keywords (int, class, etc.)");
        System.out.println("  - Use camelCase for variables/methods");
        System.out.println("  - Use UPPER_SNAKE_CASE for constants");
        
        // =====================================================================
        // SECTION 7: DEFAULT VALUES (for class/instance variables)
        // =====================================================================
        
        System.out.println("\n============================================");
        System.out.println("SECTION 7: DEFAULT VALUES");
        System.out.println("============================================\n");
        
        System.out.println("DEFAULT VALUES (for class/instance variables):");
        System.out.println("  byte, short, int, long: 0");
        System.out.println("  float, double: 0.0");
        System.out.println("  char: '\\u0000' (null character)");
        System.out.println("  boolean: false");
        System.out.println("  Reference types: null");
        System.out.println("\nNote: Local variables MUST be initialized before use!");
        
        // =====================================================================
        // PRACTICE EXERCISES
        // =====================================================================
        
        System.out.println("\n============================================");
        System.out.println("PRACTICE EXERCISES");
        System.out.println("============================================");
        System.out.println("1. Declare variables to store: name, age, height, isStudent");
        System.out.println("2. Convert a double (99.99) to int and observe the result");
        System.out.println("3. Store a Unicode emoji character in a char variable");
        System.out.println("4. Create constants for days in a week and months in a year");
        System.out.println("5. What happens when you assign 200 to a byte variable?");
        System.out.println("============================================");
    }
}

/*
 * ============================================================================
 * DATA TYPE SUMMARY TABLE:
 * ============================================================================
 * 
 * Type    | Size    | Range                          | Example
 * --------|---------|--------------------------------|------------------
 * byte    | 1 byte  | -128 to 127                    | byte b = 100;
 * short   | 2 bytes | -32,768 to 32,767              | short s = 30000;
 * int     | 4 bytes | -2^31 to 2^31-1                | int i = 2000000;
 * long    | 8 bytes | -2^63 to 2^63-1                | long l = 9000000000L;
 * float   | 4 bytes | ~6-7 decimal digits precision  | float f = 3.14f;
 * double  | 8 bytes | ~15 decimal digits precision   | double d = 3.14159;
 * char    | 2 bytes | 0 to 65,535 (Unicode)          | char c = 'A';
 * boolean | 1 bit*  | true or false                  | boolean b = true;
 * 
 * * boolean size is JVM dependent, typically 1 byte
 * 
 * ============================================================================
 * KEY TAKEAWAYS:
 * ============================================================================
 * 1. Java has 8 primitive types + reference types
 * 2. Use int for integers, double for decimals by default
 * 3. Widening is automatic; narrowing requires explicit cast
 * 4. Use 'final' to create constants
 * 5. Follow naming conventions for readable code
 * 6. Local variables must be initialized before use
 * ============================================================================
 */
