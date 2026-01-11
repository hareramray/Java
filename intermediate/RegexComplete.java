
/**
 * ============================================================================
 * REGULAR EXPRESSIONS - Pattern Matching and Text Processing
 * ============================================================================
 * Complete guide to regex with Pattern, Matcher, and practical examples.
 * 
 * @author Hareram Ray
 * @version 1.0
 * @since 2026-01-11
 */
import java.util.*;
import java.util.regex.*;

public class RegexComplete {

    public static void main(String[] args) {

        // =====================================================================
        // SECTION 1: BASIC PATTERN MATCHING
        // =====================================================================
        System.out.println("=".repeat(60));
        System.out.println("SECTION 1: BASIC PATTERN MATCHING");
        System.out.println("=".repeat(60));

        // Simple matching
        String text = "The quick brown fox jumps over the lazy dog";

        // String.matches() - entire string must match
        System.out.println("Matches 'fox': " + text.matches(".*fox.*"));
        System.out.println("Matches exact: " + "fox".matches("fox"));

        // Pattern and Matcher
        Pattern pattern = Pattern.compile("fox");
        Matcher matcher = pattern.matcher(text);
        System.out.println("Contains 'fox': " + matcher.find());

        // Case insensitive
        Pattern caseInsensitive = Pattern.compile("FOX", Pattern.CASE_INSENSITIVE);
        System.out.println("Case insensitive: " + caseInsensitive.matcher(text).find());

        // =====================================================================
        // SECTION 2: METACHARACTERS
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 2: METACHARACTERS");
        System.out.println("=".repeat(60));

        System.out.println("Metacharacter Reference:");
        System.out.println("  .     Any character (except newline)");
        System.out.println("  ^     Start of string/line");
        System.out.println("  $     End of string/line");
        System.out.println("  \\d    Digit [0-9]");
        System.out.println("  \\D    Non-digit");
        System.out.println("  \\w    Word char [a-zA-Z0-9_]");
        System.out.println("  \\W    Non-word char");
        System.out.println("  \\s    Whitespace [ \\t\\n\\r\\f]");
        System.out.println("  \\S    Non-whitespace");
        System.out.println("  \\b    Word boundary");

        // Examples
        String testStr = "Phone: 123-456-7890, Email: test@email.com";

        System.out.println("\nExamples on: " + testStr);
        System.out.println("Find digits: " + findAll("\\d+", testStr));
        System.out.println("Find words: " + findAll("\\w+", testStr));
        System.out.println("Find non-words: " + findAll("\\W+", testStr));

        // =====================================================================
        // SECTION 3: QUANTIFIERS
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 3: QUANTIFIERS");
        System.out.println("=".repeat(60));

        System.out.println("Quantifier Reference:");
        System.out.println("  *      Zero or more");
        System.out.println("  +      One or more");
        System.out.println("  ?      Zero or one");
        System.out.println("  {n}    Exactly n");
        System.out.println("  {n,}   n or more");
        System.out.println("  {n,m}  Between n and m");
        System.out.println("  *?     Lazy zero or more");
        System.out.println("  +?     Lazy one or more");

        String numbers = "1 22 333 4444 55555";
        System.out.println("\nOn: " + numbers);
        System.out.println("Exactly 3 digits: " + findAll("\\d{3}", numbers));
        System.out.println("2 or more digits: " + findAll("\\d{2,}", numbers));
        System.out.println("2-4 digits: " + findAll("\\d{2,4}", numbers));

        // Greedy vs Lazy
        String html = "<b>bold</b> and <i>italic</i>";
        System.out.println("\nGreedy vs Lazy on: " + html);
        System.out.println("Greedy <.*>: " + findAll("<.*>", html));
        System.out.println("Lazy <.*?>: " + findAll("<.*?>", html));

        // =====================================================================
        // SECTION 4: CHARACTER CLASSES
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 4: CHARACTER CLASSES");
        System.out.println("=".repeat(60));

        System.out.println("Character Class Reference:");
        System.out.println("  [abc]     a, b, or c");
        System.out.println("  [^abc]    NOT a, b, or c");
        System.out.println("  [a-z]     Lowercase letters");
        System.out.println("  [A-Z]     Uppercase letters");
        System.out.println("  [0-9]     Digits");
        System.out.println("  [a-zA-Z]  All letters");

        String mixed = "abc123XYZ!@#";
        System.out.println("\nOn: " + mixed);
        System.out.println("Lowercase: " + findAll("[a-z]+", mixed));
        System.out.println("Uppercase: " + findAll("[A-Z]+", mixed));
        System.out.println("Alphanumeric: " + findAll("[a-zA-Z0-9]+", mixed));
        System.out.println("Special chars: " + findAll("[^a-zA-Z0-9]+", mixed));

        // =====================================================================
        // SECTION 5: GROUPS AND CAPTURING
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 5: GROUPS AND CAPTURING");
        System.out.println("=".repeat(60));

        // Capturing groups
        String dateStr = "Date: 2024-06-15, Another: 2023-12-25";
        Pattern datePattern = Pattern.compile("(\\d{4})-(\\d{2})-(\\d{2})");
        Matcher dateMatcher = datePattern.matcher(dateStr);

        System.out.println("Extracting dates:");
        while (dateMatcher.find()) {
            System.out.println("  Full: " + dateMatcher.group(0));
            System.out.println("  Year: " + dateMatcher.group(1));
            System.out.println("  Month: " + dateMatcher.group(2));
            System.out.println("  Day: " + dateMatcher.group(3));
        }

        // Named groups
        Pattern namedPattern = Pattern.compile(
                "(?<year>\\d{4})-(?<month>\\d{2})-(?<day>\\d{2})");
        Matcher namedMatcher = namedPattern.matcher("2024-06-15");

        if (namedMatcher.find()) {
            System.out.println("\nNamed groups:");
            System.out.println("  Year: " + namedMatcher.group("year"));
            System.out.println("  Month: " + namedMatcher.group("month"));
            System.out.println("  Day: " + namedMatcher.group("day"));
        }

        // Non-capturing groups (?:...)
        Pattern nonCapture = Pattern.compile("(?:Mr|Mrs|Ms)\\.?\\s+(\\w+)");
        Matcher nonCaptureMatcher = nonCapture.matcher("Mr. Smith and Mrs. Jones");
        System.out.println("\nNon-capturing group (names only):");
        while (nonCaptureMatcher.find()) {
            System.out.println("  " + nonCaptureMatcher.group(1));
        }

        // =====================================================================
        // SECTION 6: LOOKAHEAD AND LOOKBEHIND
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 6: LOOKAHEAD AND LOOKBEHIND");
        System.out.println("=".repeat(60));

        System.out.println("Assertions Reference:");
        System.out.println("  (?=...)   Positive lookahead");
        System.out.println("  (?!...)   Negative lookahead");
        System.out.println("  (?<=...)  Positive lookbehind");
        System.out.println("  (?<!...)  Negative lookbehind");

        String prices = "$10 $20 €30 $40";

        // Positive lookahead: numbers followed by specific pattern
        System.out.println("\nPrices: " + prices);
        System.out.println("Numbers before $ (lookbehind): " +
                findAll("(?<=\\$)\\d+", prices));

        // Password validation with lookahead
        String[] passwords = { "abc123", "ABC123!", "abcABC123!", "ab1!" };
        Pattern strongPassword = Pattern.compile(
                "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[!@#$%]).{8,}$");

        System.out.println("\nPassword validation:");
        for (String pwd : passwords) {
            boolean valid = strongPassword.matcher(pwd).matches();
            System.out.println("  " + pwd + ": " + (valid ? "Strong" : "Weak"));
        }

        // =====================================================================
        // SECTION 7: STRING METHODS WITH REGEX
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 7: STRING METHODS WITH REGEX");
        System.out.println("=".repeat(60));

        String sentence = "The   quick   brown   fox";

        // split()
        String[] words = sentence.split("\\s+");
        System.out.println("Split by whitespace: " + Arrays.toString(words));

        // replaceAll()
        String normalized = sentence.replaceAll("\\s+", " ");
        System.out.println("Normalized spaces: " + normalized);

        // replaceFirst()
        String replaced = "cat cat cat".replaceFirst("cat", "dog");
        System.out.println("Replace first: " + replaced);

        // Pattern replacement with groups
        String reformat = "Smith, John".replaceAll("(\\w+),\\s*(\\w+)", "$2 $1");
        System.out.println("Reformatted name: " + reformat);

        // =====================================================================
        // SECTION 8: PRACTICAL EXAMPLES
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 8: PRACTICAL EXAMPLES");
        System.out.println("=".repeat(60));

        // Email validation
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        String[] emails = { "test@email.com", "invalid@", "user.name@domain.co.uk", "@bad.com" };

        System.out.println("Email validation:");
        for (String email : emails) {
            System.out.println("  " + email + ": " +
                    (email.matches(emailRegex) ? "Valid" : "Invalid"));
        }

        // Phone number extraction
        String phoneText = "Call us at 123-456-7890 or (555) 123-4567 or +1-800-555-0199";
        Pattern phonePattern = Pattern.compile(
                "(?:\\+?\\d{1,2}[-.])?\\(?\\d{3}\\)?[-.]?\\d{3}[-.]?\\d{4}");

        System.out.println("\nExtracted phones from: " + phoneText);
        Matcher phoneMatcher = phonePattern.matcher(phoneText);
        while (phoneMatcher.find()) {
            System.out.println("  " + phoneMatcher.group());
        }

        // URL parsing
        String url = "https://www.example.com:8080/path/to/page?query=value#section";
        Pattern urlPattern = Pattern.compile(
                "^(https?)://([\\w.]+)(?::(\\d+))?(/[^?#]*)?(\\?[^#]*)?(#.*)?$");
        Matcher urlMatcher = urlPattern.matcher(url);

        if (urlMatcher.find()) {
            System.out.println("\nURL parsing:");
            System.out.println("  Protocol: " + urlMatcher.group(1));
            System.out.println("  Domain: " + urlMatcher.group(2));
            System.out.println("  Port: " + urlMatcher.group(3));
            System.out.println("  Path: " + urlMatcher.group(4));
            System.out.println("  Query: " + urlMatcher.group(5));
            System.out.println("  Fragment: " + urlMatcher.group(6));
        }

        // Credit card masking
        String cardNumber = "1234-5678-9012-3456";
        String masked = cardNumber.replaceAll(
                "(\\d{4}[-\\s]?){3}(\\d{4})", "****-****-****-$2");
        System.out.println("\nMasked card: " + masked);

        // Log parsing
        String logLine = "2024-06-15 10:30:45 [ERROR] NullPointerException in UserService.java:123";
        Pattern logPattern = Pattern.compile(
                "(\\d{4}-\\d{2}-\\d{2})\\s(\\d{2}:\\d{2}:\\d{2})\\s\\[(\\w+)]\\s(.+)");
        Matcher logMatcher = logPattern.matcher(logLine);

        if (logMatcher.find()) {
            System.out.println("\nLog parsing:");
            System.out.println("  Date: " + logMatcher.group(1));
            System.out.println("  Time: " + logMatcher.group(2));
            System.out.println("  Level: " + logMatcher.group(3));
            System.out.println("  Message: " + logMatcher.group(4));
        }

        // =====================================================================
        // SECTION 9: PERFORMANCE TIPS
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 9: PERFORMANCE TIPS");
        System.out.println("=".repeat(60));

        System.out.println("Best Practices:");
        System.out.println("  1. Compile patterns once, reuse (Pattern.compile)");
        System.out.println("  2. Use non-capturing groups (?:...) when not extracting");
        System.out.println("  3. Be specific - avoid .* when possible");
        System.out.println("  4. Use possessive quantifiers (*+, ++) to prevent backtracking");
        System.out.println("  5. Anchor patterns with ^ and $ when matching whole strings");
        System.out.println("  6. Use Pattern.LITERAL for exact string matching");

        System.out.println("\n" + "=".repeat(60));
        System.out.println("PROGRAM COMPLETE");
        System.out.println("=".repeat(60));
    }

    // Helper method to find all matches
    static List<String> findAll(String regex, String text) {
        List<String> matches = new ArrayList<>();
        Matcher m = Pattern.compile(regex).matcher(text);
        while (m.find()) {
            matches.add(m.group());
        }
        return matches;
    }
}
