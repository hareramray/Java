/**
 * STRINGS IN JAVA - String Class, StringBuilder, Common Operations
 * @author Java Learning Collection
 */
public class Strings {

    public static void main(String[] args) {
        
        // ==================== STRING CREATION ====================
        System.out.println("=== STRING CREATION ===");
        
        // String literal (uses string pool)
        String s1 = "Hello";
        String s2 = "Hello";  // Same reference from pool
        
        // Using new keyword (creates new object)
        String s3 = new String("Hello");
        
        System.out.println("s1 == s2: " + (s1 == s2));     // true (same pool ref)
        System.out.println("s1 == s3: " + (s1 == s3));     // false (different objects)
        System.out.println("s1.equals(s3): " + s1.equals(s3)); // true (same content)
        
        // ==================== BASIC OPERATIONS ====================
        System.out.println("\n=== BASIC OPERATIONS ===");
        
        String str = "Hello, World!";
        
        System.out.println("Length: " + str.length());              // 13
        System.out.println("charAt(0): " + str.charAt(0));          // H
        System.out.println("charAt(7): " + str.charAt(7));          // W
        System.out.println("indexOf('o'): " + str.indexOf('o'));    // 4
        System.out.println("lastIndexOf('o'): " + str.lastIndexOf('o')); // 8
        System.out.println("isEmpty: " + str.isEmpty());            // false
        System.out.println("isBlank: " + "   ".isBlank());          // true
        
        // ==================== SUBSTRING & SPLITTING ====================
        System.out.println("\n=== SUBSTRING & SPLITTING ===");
        
        String text = "Java Programming Language";
        
        System.out.println("substring(5): " + text.substring(5));      // Programming Language
        System.out.println("substring(5,16): " + text.substring(5, 16)); // Programming
        
        // Split
        String csv = "apple,banana,cherry,date";
        String[] fruits = csv.split(",");
        System.out.println("Split: " + java.util.Arrays.toString(fruits));
        
        // Join
        String joined = String.join(" | ", fruits);
        System.out.println("Joined: " + joined);
        
        // ==================== CASE CONVERSION ====================
        System.out.println("\n=== CASE CONVERSION ===");
        
        String mixed = "HeLLo WoRLD";
        System.out.println("toLowerCase: " + mixed.toLowerCase());
        System.out.println("toUpperCase: " + mixed.toUpperCase());
        
        // ==================== TRIM & STRIP ====================
        System.out.println("\n=== TRIM & STRIP ===");
        
        String padded = "   Hello World   ";
        System.out.println("Original: [" + padded + "]");
        System.out.println("trim(): [" + padded.trim() + "]");
        System.out.println("strip(): [" + padded.strip() + "]");  // Java 11+
        System.out.println("stripLeading(): [" + padded.stripLeading() + "]");
        System.out.println("stripTrailing(): [" + padded.stripTrailing() + "]");
        
        // ==================== REPLACE & CONTAINS ====================
        System.out.println("\n=== REPLACE & SEARCH ===");
        
        String sentence = "Java is awesome. Java is powerful.";
        
        System.out.println("replace: " + sentence.replace("Java", "Python"));
        System.out.println("replaceAll: " + sentence.replaceAll("[aeiou]", "*"));
        System.out.println("contains 'awesome': " + sentence.contains("awesome"));
        System.out.println("startsWith 'Java': " + sentence.startsWith("Java"));
        System.out.println("endsWith '.': " + sentence.endsWith("."));
        
        // ==================== COMPARISON ====================
        System.out.println("\n=== STRING COMPARISON ===");
        
        String a = "apple";
        String b = "Apple";
        String c = "banana";
        
        System.out.println("a.equals(b): " + a.equals(b));               // false
        System.out.println("a.equalsIgnoreCase(b): " + a.equalsIgnoreCase(b)); // true
        System.out.println("a.compareTo(c): " + a.compareTo(c));         // negative
        
        // ==================== STRING FORMATTING ====================
        System.out.println("\n=== STRING FORMATTING ===");
        
        String name = "Alice";
        int age = 25;
        double score = 95.5;
        
        // String.format()
        String formatted = String.format("Name: %s, Age: %d, Score: %.1f", name, age, score);
        System.out.println(formatted);
        
        // Text blocks (Java 15+)
        String sql = """
            SELECT *
            FROM users
            WHERE age > 18
            """;
        System.out.println("Text Block:\n" + sql);
        
        // ==================== STRINGBUILDER ====================
        System.out.println("=== STRINGBUILDER ===");
        
        // Mutable string - more efficient for many modifications
        StringBuilder sb = new StringBuilder("Hello");
        
        sb.append(" World");                    // Append
        sb.insert(5, ",");                      // Insert at index
        sb.replace(7, 12, "Java");              // Replace range
        sb.delete(5, 6);                        // Delete range
        sb.reverse();                           // Reverse
        
        System.out.println("StringBuilder: " + sb);
        sb.reverse();  // Reverse back
        System.out.println("Reversed back: " + sb);
        
        // Why StringBuilder? String concatenation creates many objects
        long start = System.currentTimeMillis();
        StringBuilder efficient = new StringBuilder();
        for (int i = 0; i < 10000; i++) {
            efficient.append(i);
        }
        System.out.println("StringBuilder time: " + (System.currentTimeMillis() - start) + "ms");
        
        // ==================== USEFUL METHODS ====================
        System.out.println("\n=== USEFUL METHODS ===");
        
        // Convert to char array
        char[] chars = "Hello".toCharArray();
        System.out.println("toCharArray: " + java.util.Arrays.toString(chars));
        
        // Value conversion
        int num = Integer.parseInt("123");
        String numStr = String.valueOf(456);
        System.out.println("parseInt: " + num + ", valueOf: " + numStr);
        
        // Repeat (Java 11+)
        System.out.println("repeat: " + "Ha".repeat(3));  // HaHaHa
        
        // Indent (Java 12+) 
        System.out.println("indent:\n" + "Line1\nLine2".indent(4));
        
        // ==================== PRACTICAL EXAMPLES ====================
        System.out.println("=== PRACTICAL EXAMPLES ===");
        
        // Reverse a string
        String original = "Hello";
        String reversed = new StringBuilder(original).reverse().toString();
        System.out.println("Reversed: " + reversed);
        
        // Check palindrome
        String palindrome = "radar";
        boolean isPalindrome = palindrome.equals(
            new StringBuilder(palindrome).reverse().toString());
        System.out.println(palindrome + " is palindrome: " + isPalindrome);
        
        // Count vowels
        String countStr = "Hello World";
        long vowelCount = countStr.toLowerCase().chars()
            .filter(ch -> "aeiou".indexOf(ch) >= 0).count();
        System.out.println("Vowels in '" + countStr + "': " + vowelCount);
        
        // Word count
        String words = "Java is a programming language";
        int wordCount = words.split("\\s+").length;
        System.out.println("Word count: " + wordCount);
        
        System.out.println("\n=== EXERCISES ===");
        System.out.println("1. Count occurrences of a character");
        System.out.println("2. Convert string to title case");
        System.out.println("3. Remove all whitespace from string");
    }
}
