package org.hawksoft.j21.examples;

/**
 * Demonstrates string manipulation and text blocks in Java.
 * This example covers string operations, methods, and text blocks (Java 15+).
 */
public class StringManipulationDemo {
    public static void main(String[] args) {
        // Basic string operations
        demonstrateBasicStringOperations();
        
        // String methods
        demonstrateStringMethods();
        
        // String comparison
        demonstrateStringComparison();
        
        // String formatting
        demonstrateStringFormatting();
        
        // Text blocks (Java 15+)
        demonstrateTextBlocks();
        
        // String performance considerations
        demonstratePerformanceConsiderations();
    }
    
    private static void demonstrateBasicStringOperations() {
        System.out.println("\n=== Basic String Operations ===");
        
        // String creation
        String s1 = "Hello";  // String literal
        String s2 = new String("Hello");  // Using constructor (not recommended)
        
        System.out.println("s1: " + s1);
        System.out.println("s2: " + s2);
        
        // String concatenation
        String firstName = "John";
        String lastName = "Doe";
        String fullName = firstName + " " + lastName;  // Using + operator
        
        System.out.println("Concatenation: " + fullName);
        
        // String length
        System.out.println("Length of \"" + fullName + "\": " + fullName.length());
        
        // Accessing characters
        char firstChar = fullName.charAt(0);
        char lastChar = fullName.charAt(fullName.length() - 1);
        
        System.out.println("First character: " + firstChar);
        System.out.println("Last character: " + lastChar);
        
        // Substring
        String sub1 = fullName.substring(0, 4);  // "John"
        String sub2 = fullName.substring(5);     // "Doe"
        
        System.out.println("Substring(0, 4): " + sub1);
        System.out.println("Substring(5): " + sub2);
    }
    
    private static void demonstrateStringMethods() {
        System.out.println("\n=== String Methods ===");
        
        String text = "Hello, World!";
        
        // Case conversion
        String upper = text.toUpperCase();
        String lower = text.toLowerCase();
        
        System.out.println("Original: " + text);
        System.out.println("toUpperCase(): " + upper);
        System.out.println("toLowerCase(): " + lower);
        
        // Searching
        boolean startsWith = text.startsWith("Hello");
        boolean endsWith = text.endsWith("World!");
        int indexOfComma = text.indexOf(",");
        int lastIndexOfL = text.lastIndexOf("l");
        
        System.out.println("\nSearching:");
        System.out.println("startsWith(\"Hello\"): " + startsWith);
        System.out.println("endsWith(\"World!\"): " + endsWith);
        System.out.println("indexOf(\",\"): " + indexOfComma);
        System.out.println("lastIndexOf(\"l\"): " + lastIndexOfL);
        
        // Replacing
        String replaced1 = text.replace("l", "x");
        String replaced2 = text.replaceFirst("l", "x");
        String replaced3 = text.replaceAll("l", "x");
        
        System.out.println("\nReplacing:");
        System.out.println("replace(\"l\", \"x\"): " + replaced1);
        System.out.println("replaceFirst(\"l\", \"x\"): " + replaced2);
        System.out.println("replaceAll(\"l\", \"x\"): " + replaced3);
        
        // Trimming whitespace
        String withSpaces = "   Trim me   ";
        String trimmed = withSpaces.trim();
        String stripped = withSpaces.strip();  // Java 11+
        
        System.out.println("\nTrimming:");
        System.out.println("Original: \"" + withSpaces + "\"");
        System.out.println("trim(): \"" + trimmed + "\"");
        System.out.println("strip(): \"" + stripped + "\"");
        
        // Splitting
        String csv = "apple,banana,cherry,date";
        String[] fruits = csv.split(",");
        
        System.out.println("\nSplitting:");
        System.out.println("Original: " + csv);
        System.out.print("split(\",\"): ");
        for (String fruit : fruits) {
            System.out.print(fruit + " ");
        }
        System.out.println();
        
        // Joining (Java 8+)
        String joined = String.join(" | ", fruits);
        System.out.println("\nString.join(\" | \", fruits): " + joined);
        
        // isEmpty and isBlank (Java 11+)
        String empty = "";
        String blank = "   ";
        
        System.out.println("\nChecking content:");
        System.out.println("empty.isEmpty(): " + empty.isEmpty());
        System.out.println("blank.isEmpty(): " + blank.isEmpty());
        System.out.println("blank.isBlank(): " + blank.isBlank());
    }
    
    private static void demonstrateStringComparison() {
        System.out.println("\n=== String Comparison ===");
        
        String s1 = "Hello";
        String s2 = "Hello";
        String s3 = new String("Hello");
        String s4 = "HELLO";
        
        // == operator (compares references)
        System.out.println("s1 == s2: " + (s1 == s2));  // true (string pool)
        System.out.println("s1 == s3: " + (s1 == s3));  // false (different objects)
        
        // equals method (compares content)
        System.out.println("s1.equals(s2): " + s1.equals(s2));  // true
        System.out.println("s1.equals(s3): " + s1.equals(s3));  // true
        System.out.println("s1.equals(s4): " + s1.equals(s4));  // false (case-sensitive)
        
        // equalsIgnoreCase method
        System.out.println("s1.equalsIgnoreCase(s4): " + s1.equalsIgnoreCase(s4));  // true
        
        // compareTo method (lexicographical comparison)
        System.out.println("\ncompareTo results:");
        System.out.println("\"apple\".compareTo(\"banana\"): " + "apple".compareTo("banana"));  // negative
        System.out.println("\"banana\".compareTo(\"apple\"): " + "banana".compareTo("apple"));  // positive
        System.out.println("\"apple\".compareTo(\"apple\"): " + "apple".compareTo("apple"));    // zero
        
        // String interning
        String intern = s3.intern();
        System.out.println("\nAfter interning:");
        System.out.println("s1 == s3.intern(): " + (s1 == intern));  // true
    }
    
    private static void demonstrateStringFormatting() {
        System.out.println("\n=== String Formatting ===");
        
        // Basic formatting with String.format
        String formatted = String.format("Name: %s, Age: %d", "John", 30);
        System.out.println(formatted);
        
        // Number formatting
        String numberFormat = String.format("Decimal: %.2f, Hex: %X", 123.456, 255);
        System.out.println(numberFormat);
        
        // Width and alignment
        String aligned = String.format("Right: %10s, Left: %-10s", "Right", "Left");
        System.out.println(aligned);
        
        // Date formatting
        String dateFormat = String.format("Date: %tF, Time: %tT", 
                                         System.currentTimeMillis(), 
                                         System.currentTimeMillis());
        System.out.println(dateFormat);
        
        // Using printf (same formatting as String.format)
        System.out.printf("Name: %s, Score: %.1f%%%n", "Alice", 92.5);  // %% for % character
    }
    
    private static void demonstrateTextBlocks() {
        System.out.println("\n=== Text Blocks (Java 15+) ===");
        
        // Traditional multi-line string
        String traditional = "This is a multi-line string\n"
                           + "using concatenation.\n"
                           + "It requires explicit newlines.";
        
        System.out.println("Traditional multi-line string:");
        System.out.println(traditional);
        
        // Text block
        String textBlock = """
            This is a text block.
            It preserves line breaks and indentation.
            No need for escape sequences for most cases.
            """;
        
        System.out.println("\nText block:");
        System.out.println(textBlock);
        
        // Text block with explicit indentation control
        String indented = """
            {
                "name": "John Doe",
                "age": 30,
                "email": "john@example.com"
            }
            """;
        
        System.out.println("\nJSON in text block:");
        System.out.println(indented);
        
        // Escaping in text blocks
        String escaped = """
            This line ends with a backslash: \\
            This has "quotes" and no need to escape them.
            This line has an explicit line break.\n\
            This continues on the same line.""";
        
        System.out.println("\nEscaping in text blocks:");
        System.out.println(escaped);

        var ab = """
            a
            b
            """;
        System.out.println("ab length: " + ab.length() + " expecting 3");

        var cd = """
            c \\
            d
            """;
        System.out.println("cd length: " + cd.length() + " expecting 5");

        var ef = """
            e /
            f
            """;
        System.out.println("ef length: " + ef.length() + " expecting 4");

        var gh = """
            g
            h \n
            """;
        System.out.println("gh length: " + gh.length() + " expecting 5");
    }
    
    private static void demonstratePerformanceConsiderations() {
        System.out.println("\n=== String Performance Considerations ===");
        
        System.out.println("1. Strings are immutable - operations create new objects");
        System.out.println("2. String concatenation in loops can be inefficient");
        System.out.println("3. Use StringBuilder for mutable string operations");
        System.out.println("4. The string pool helps save memory for string literals");
        
        // Example of inefficient string concatenation
        long startTime = System.nanoTime();
        String result = "";
        for (int i = 0; i < 1000; i++) {
            result += "a";  // Creates a new String object each time
        }
        long endTime = System.nanoTime();
        System.out.println("\nTime for String concatenation: " + (endTime - startTime) / 1_000_000.0 + " ms");
        
        // Example of efficient string building
        startTime = System.nanoTime();
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < 1000; i++) {
            builder.append("a");  // Modifies the same object
        }
        String builderResult = builder.toString();
        endTime = System.nanoTime();
        System.out.println("Time for StringBuilder: " + (endTime - startTime) / 1_000_000.0 + " ms");
    }
}