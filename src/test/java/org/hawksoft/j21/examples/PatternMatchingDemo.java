package org.hawksoft.j21.examples;

// Topic C: Pattern matching in switch

import java.util.List;
import java.util.Map;

public class PatternMatchingDemo {
    public static void main(String[] args) {
        // Basic pattern matching in switch (Java 21)
        demonstrateBasicPatternMatching();

        // Record patterns in switch
        demonstrateRecordPatterns();

        // Guarded patterns with when clause
        demonstrateGuardedPatterns();

        // Null handling in pattern matching
        demonstrateNullHandling();

        // Common gotchas and edge cases
        demonstrateGotchas();
    }

    private static void demonstrateBasicPatternMatching() {
        System.out.println("\n=== Basic Pattern Matching ===");

        Object obj = "Hello";
        String typeDescription = switch (obj) {
            case Integer i -> "Integer with value: " + i;
            case String s -> "String with value: " + s;
            case Double d -> "Double with value: " + d;
            case Boolean b -> "Boolean with value: " + b;
            case null -> "null value";
            default -> "Other type: " + obj.getClass().getName();
        };

        System.out.println("Object description: " + typeDescription);

        // Pattern matching with arrays
        Object arrayObj = new int[] {1, 2, 3};
        String arrayDescription = switch (arrayObj) {
            case int[] arr -> "Int array of length " + arr.length;
            case String[] arr -> "String array of length " + arr.length;
            case Object[] arr -> "Object array of length " + arr.length;
            default -> "Not an array or unknown array type";
        };

        System.out.println("Array description: " + arrayDescription);
    }

    // Record for demonstration
    record Point(int x, int y) {}
    record Rectangle(Point topLeft, Point bottomRight) {}
    record Circle(Point center, int radius) {}

    private static void demonstrateRecordPatterns() {
        System.out.println("\n=== Record Patterns ===");

        // Create some shapes
        Object shape = new Rectangle(new Point(0, 0), new Point(10, 10));

        // Pattern matching with record patterns
        String description = switch (shape) {
            case Rectangle(Point(int x1, int y1), Point(int x2, int y2)) -> 
                "Rectangle from (" + x1 + "," + y1 + ") to (" + x2 + "," + y2 + ")";
            case Circle(Point(int x, int y), int r) -> 
                "Circle at (" + x + "," + y + ") with radius " + r;
            default -> "Unknown shape";
        };

        System.out.println("Shape description: " + description);

        // Nested record patterns
        Object nestedObj = Map.of("point", new Point(5, 10));

        String nestedDescription = switch (nestedObj) {
            case Map<?, ?> map when map.get("point") instanceof Point p -> 
                "Map with point at (" + p.x() + "," + p.y() + ")";
            default -> "Not a map with a point";
        };

        System.out.println("Nested object: " + nestedDescription);
    }

    private static void demonstrateGuardedPatterns() {
        System.out.println("\n=== Guarded Patterns with When Clause ===");

        // Using when clause for additional conditions
        for (int i = -5; i <= 15; i += 5) {
            Integer boxedI = i;  // Box the primitive
            String category = switch (boxedI) {
                case Integer n when n < 0 -> "Negative number";
                case Integer n when n == 0 -> "Zero";
                case Integer n when n > 0 && n <= 10 -> "Small positive number";
                case Integer n when n > 10 -> "Large positive number";
                default -> "Impossible case";
            };

            System.out.println(i + " is a " + category);
        }

        // When clause with complex conditions
        List<String> names = List.of("Alice", "Bob", "Charlie", "David", "Eve");

        for (Object obj : names) {
            String description = switch (obj) {
                case String s when s.length() < 4 -> "Short name: " + s;
                case String s when s.startsWith("A") -> "A name: " + s;
                case String s when s.endsWith("e") -> "Name ending with e: " + s;
                case String s -> "Other name: " + s;
                default -> "Not a string";
            };

            System.out.println(description);
        }
    }

    private static void demonstrateNullHandling() {
        System.out.println("\n=== Null Handling in Pattern Matching ===");

        // Null handling in switch expressions
        Object[] objects = {"Hello", 42, null, 3.14};

        for (Object obj : objects) {
            String result = switch (obj) {
                case null -> "It's null";
                case String s -> "String: " + s;
                case Integer i -> "Integer: " + i;
                default -> "Something else: " + obj;
            };

            System.out.println("Object: " + obj + " -> " + result);
        }

        // Null case must be explicitly handled or default will not catch it
        for (Object obj : objects) {
            try {
                // This will throw NullPointerException if obj is null and no null case exists
                String result = switch (obj) {
                    case String s -> "String: " + s;
                    case Integer i -> "Integer: " + i;
                    default -> "Something else: " + obj;
                };
                System.out.println("Result: " + result);
            } catch (NullPointerException e) {
                System.out.println("NullPointerException caught: null case not handled");
            }
        }
    }

    private static void demonstrateGotchas() {
        System.out.println("\n=== Common Gotchas and Edge Cases ===");

        // Dominance of patterns
        Object obj = "test";

        // Unreachable pattern - more specific pattern after a more general one
        // This would cause a compile error
        /*
        String result = switch (obj) {
            case Object o -> "It's an object";  // This will match everything
            case String s -> "It's a string";   // Unreachable!
            default -> "Something else";        // Unreachable!
        };
        */

        // Correct order - more specific patterns first
        String result = switch (obj) {
            case String s -> "It's a string";   // More specific
            case Object o -> "It's an object";  // More general (catches everything else)
        };

        System.out.println("Pattern order result: " + result);

        // Type patterns vs. constants
        Integer value = 42;

        String constVsType = switch (value) {
            case 42 -> "It's the constant 42";  // Constant pattern has priority
            case Integer i -> "It's an Integer"; // This would match any other Integer
        };

        System.out.println("Constant vs. type pattern: " + constVsType);

        // Sealed types and exhaustiveness
        Shape shape = new Square(5);

        String shapeDescription = switch (shape) {
            case Square s -> "Square with side " + s.side;
            case Triangle t -> "Triangle";
            // No default needed if all possible subtypes are covered
        };

        System.out.println("Shape: " + shapeDescription);
    }

    // Sealed type hierarchy for exhaustiveness demonstration
    static sealed interface Shape permits Square, Triangle {}
    static final class Square implements Shape {
        final int side;
        Square(int side) { this.side = side; }
    }
    static final class Triangle implements Shape {}
}
