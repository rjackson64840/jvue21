package org.hawksoft.j21.examples;

/**
 * Demonstrates the use of StringBuilder for mutable strings.
 */
public class StringBuilderDemo {
    public static void main(String[] args) {
        // Basic StringBuilder operations
        demonstrateBasicOperations();

        // Performance comparison with String
        demonstratePerformanceComparison();

        // Common methods
        demonstrateCommonMethods();

        // Capacity management
        demonstrateCapacityManagement();

        // Common gotchas and edge cases
        demonstrateGotchas();
    }

    private static void demonstrateBasicOperations() {
        System.out.println("\n=== Basic StringBuilder Operations ===");

        // Creating a StringBuilder
        StringBuilder builder = new StringBuilder("Hello");
        System.out.println("Initial value: " + builder);

        // Appending content
        builder.append(" World");
        System.out.println("After append: " + builder);

        // Inserting content at a specific position
        builder.insert(5, ",");
        System.out.println("After insert: " + builder);

        // Replacing content
        builder.replace(0, 5, "Hi");
        System.out.println("After replace: " + builder);

        // Converting to String
        String result = builder.toString();
        System.out.println("Final string: " + result);
    }

    private static void demonstratePerformanceComparison() {
        System.out.println("\n=== Performance Comparison: String vs StringBuilder ===");

        // Using String concatenation (inefficient for many operations)
        long startTime = System.nanoTime();
        String str = "";
        for (int i = 0; i < 10000; i++) {
            str += "a";
        }
        long endTime = System.nanoTime();
        System.out.println("Time taken with String concatenation: " + (endTime - startTime) / 1000000 + " ms");

        // Using StringBuilder (more efficient)
        startTime = System.nanoTime();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 10000; i++) {
            sb.append("a");
        }
        String result = sb.toString();
        endTime = System.nanoTime();
        System.out.println("Time taken with StringBuilder: " + (endTime - startTime) / 1000000 + " ms");
    }

    private static void demonstrateCommonMethods() {
        System.out.println("\n=== Common StringBuilder Methods ===");

        StringBuilder sb = new StringBuilder("Java StringBuilder Example");

        // Length
        System.out.println("Length: " + sb.length());

        // Capacity (internal buffer size)
        System.out.println("Capacity: " + sb.capacity());

        // charAt
        System.out.println("Character at index 5: " + sb.charAt(5));

        // indexOf
        System.out.println("Index of 'Builder': " + sb.indexOf("Builder"));

        // substring
        System.out.println("Substring (5, 10): " + sb.substring(5, 10));

        // delete
        sb.delete(5, 15);
        System.out.println("After delete: " + sb);

        // deleteCharAt
        sb.deleteCharAt(4);
        System.out.println("After deleteCharAt: " + sb);

        // reverse
        sb.reverse();
        System.out.println("After reverse: " + sb);
        sb.reverse(); // Reverse back for further demonstrations

        // setCharAt
        sb.setCharAt(0, 'j');
        System.out.println("After setCharAt: " + sb);

        // setLength (truncate or expand)
        sb.setLength(4);
        System.out.println("After setLength(4): " + sb);
    }

    private static void demonstrateCapacityManagement() {
        System.out.println("\n=== Capacity Management ===");

        // Default capacity
        StringBuilder sb1 = new StringBuilder();
        System.out.println("Default capacity: " + sb1.capacity());

        // Specified initial capacity
        StringBuilder sb2 = new StringBuilder(32);
        System.out.println("Specified capacity: " + sb2.capacity());

        // Capacity with initial string
        StringBuilder sb3 = new StringBuilder("Hello");
        System.out.println("Capacity with initial string: " + sb3.capacity());

        // Automatic capacity increase
        System.out.println("\nAutomatic capacity increase:");
        StringBuilder sb4 = new StringBuilder(10);
        System.out.println("Initial capacity: " + sb4.capacity());

        for (int i = 0; i < 10; i++) {
            sb4.append("a");
        }
        System.out.println("After adding 10 chars: " + sb4.capacity());

        sb4.append("more text to trigger capacity increase");
        System.out.println("After exceeding capacity: " + sb4.capacity());

        // Explicitly setting capacity
        sb4.ensureCapacity(100);
        System.out.println("After ensureCapacity(100): " + sb4.capacity());

        // Trimming capacity to size
        sb4.trimToSize();
        System.out.println("After trimToSize(): " + sb4.capacity());
    }

    private static void demonstrateGotchas() {
        System.out.println("\n=== Common Gotchas and Edge Cases ===");

        // GOTCHA 1: StringBuilder is not thread-safe
        System.out.println("GOTCHA 1: StringBuilder is not thread-safe");
        System.out.println("Use StringBuffer for thread-safe operations");

        // GOTCHA 2: StringBuilder and String equality
        System.out.println("\nGOTCHA 2: StringBuilder and String equality");
        StringBuilder sb = new StringBuilder("test");
        String str = "test";

        System.out.println("sb.toString().equals(str): " + sb.toString().equals(str)); // true
        System.out.println("sb.equals(str): " + sb.equals(str)); // false - compares object references

        // GOTCHA 3: Index out of bounds
        System.out.println("\nGOTCHA 3: Index out of bounds");
        StringBuilder sb2 = new StringBuilder("Hello");
        try {
            sb2.insert(10, "World"); // StringIndexOutOfBoundsException
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("Caught exception: " + e.getClass().getSimpleName());
        }

        // GOTCHA 4: Null handling
        System.out.println("\nGOTCHA 4: Null handling");
        StringBuilder sb3 = new StringBuilder();
        sb3.append((String)null); // Appends "null" as a string
        System.out.println("After appending null: " + sb3);

        // GOTCHA 5: Mutability side effects
        System.out.println("\nGOTCHA 5: Mutability side effects");
        StringBuilder sb4 = new StringBuilder("Original");
        modifyBuilder(sb4);
        System.out.println("After method call: " + sb4); // Changed due to mutability
    }

    private static void modifyBuilder(StringBuilder builder) {
        builder.append(" Modified");
    }
}
