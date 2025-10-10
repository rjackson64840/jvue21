package org.hawksoft.j21.examples;

// Topic D: for, enhanced for, while, and do-while loops

import java.util.*;

public class LoopsDemo {
    public static void main(String[] args) {
        // Basic for loop
        demonstrateBasicForLoop();

        // Enhanced for loop (for-each)
        demonstrateEnhancedForLoop();

        // While loop
        demonstrateWhileLoop();

        // Do-while loop
        demonstrateDoWhileLoop();

        // Nested loops
        demonstrateNestedLoops();

        // Infinite loops and how to use them properly
        demonstrateInfiniteLoops();

        // Common gotchas and edge cases
        demonstrateGotchas();
    }

    private static void demonstrateBasicForLoop() {
        System.out.println("\n=== Basic For Loop ===");

        // Simple for loop with counter
        System.out.println("Simple for loop:");
        for (int i = 0; i < 5; i++) {
            System.out.println("Count: " + i);
        }

        // For loop with different increment
        System.out.println("\nFor loop with step of 2:");
        for (int i = 0; i <= 10; i += 2) {
            System.out.println("Even number: " + i);
        }

        // For loop counting down
        System.out.println("\nFor loop counting down:");
        for (int i = 5; i > 0; i--) {
            System.out.println("Countdown: " + i);
        }

        // For loop with multiple variables
        System.out.println("\nFor loop with multiple variables:");
        for (int i = 1, j = 10; i <= 5; i++, j--) {
            System.out.println("i = " + i + ", j = " + j);
        }

        // For loop with no body (calculating sum)
        System.out.println("\nFor loop with no body:");
        int sum = 0;
        for (int i = 1; i <= 5; sum += i, i++);
        System.out.println("Sum of numbers 1 to 5: " + sum);
    }

    private static void demonstrateEnhancedForLoop() {
        System.out.println("\n=== Enhanced For Loop (for-each) ===");

        // Enhanced for loop with array
        System.out.println("Enhanced for loop with array:");
        int[] numbers = {1, 2, 3, 4, 5};
        for (int num : numbers) {
            System.out.println("Number: " + num);
        }

        // Enhanced for loop with collection
        System.out.println("\nEnhanced for loop with collection:");
        List<String> fruits = Arrays.asList("Apple", "Banana", "Cherry", "Date");
        for (String fruit : fruits) {
            System.out.println("Fruit: " + fruit);
        }

        // Enhanced for loop with map
        System.out.println("\nEnhanced for loop with map:");
        Map<String, Integer> ages = new HashMap<>();
        ages.put("Alice", 25);
        ages.put("Bob", 30);
        ages.put("Charlie", 35);

        for (Map.Entry<String, Integer> entry : ages.entrySet()) {
            System.out.println(entry.getKey() + " is " + entry.getValue() + " years old");
        }

        // Limitations of enhanced for loop
        System.out.println("\nLimitations of enhanced for loop:");
        System.out.println("- Cannot modify the collection while iterating");
        System.out.println("- Cannot track the index of the current element");
        System.out.println("- Cannot iterate through multiple collections simultaneously");
    }

    private static void demonstrateWhileLoop() {
        System.out.println("\n=== While Loop ===");

        // Basic while loop
        System.out.println("Basic while loop:");
        int count = 0;
        while (count < 5) {
            System.out.println("Count: " + count);
            count++;
        }

        // While loop for input validation (simulated)
        System.out.println("\nWhile loop for input validation (simulated):");
        Scanner scanner = new Scanner("invalid\ninvalid\n42"); // Simulated input
        int number = 0;
        boolean validInput = false;

        while (!validInput) {
            try {
                System.out.println("Simulating: Please enter a number:");
                String input = scanner.nextLine();
                System.out.println("User entered: " + input);
                number = Integer.parseInt(input);
                validInput = true;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input, please try again.");
            }
        }

        System.out.println("Valid number entered: " + number);
        scanner.close();

        // While loop with complex condition
        System.out.println("\nWhile loop with complex condition:");
        int a = 5, b = 10;
        while (a < 10 && b > 5) {
            System.out.println("a = " + a + ", b = " + b);
            a++;
            b--;
        }
    }

    private static void demonstrateDoWhileLoop() {
        System.out.println("\n=== Do-While Loop ===");

        // Basic do-while loop
        System.out.println("Basic do-while loop:");
        int count = 0;
        do {
            System.out.println("Count: " + count);
            count++;
        } while (count < 5);

        // Do-while loop that executes at least once
        System.out.println("\nDo-while loop that executes at least once:");
        int x = 10;
        do {
            System.out.println("This will execute once even though the condition is false");
        } while (x < 5);

        // Do-while for menu systems (simulated)
        System.out.println("\nDo-while for menu systems (simulated):");
        Scanner menuScanner = new Scanner("2\n3\n1\n4"); // Simulated input
        int choice;

        do {
            System.out.println("Simulating menu:");
            System.out.println("1. Option One");
            System.out.println("2. Option Two");
            System.out.println("3. Option Three");
            System.out.println("4. Exit");
            System.out.println("Enter your choice:");

            choice = menuScanner.nextInt();
            System.out.println("User selected: " + choice);

            switch (choice) {
                case 1:
                    System.out.println("Option One selected");
                    break;
                case 2:
                    System.out.println("Option Two selected");
                    break;
                case 3:
                    System.out.println("Option Three selected");
                    break;
                case 4:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid option");
            }
        } while (choice != 4);

        menuScanner.close();
    }

    private static void demonstrateNestedLoops() {
        System.out.println("\n=== Nested Loops ===");

        // Simple nested loops
        System.out.println("Simple nested loops (multiplication table):");
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                System.out.print(i * j + "\t");
            }
            System.out.println();
        }

        // Nested loops with different types
        System.out.println("\nNested loops with different types:");
        String[] colors = {"Red", "Green", "Blue"};
        int[] values = {1, 2, 3, 4};

        for (String color : colors) {
            int sum = 0;
            for (int value : values) {
                sum += value;
                System.out.println(color + " - " + value);
            }
            System.out.println(color + " sum: " + sum);
        }

        // Nested loops with break and continue
        System.out.println("\nNested loops with break and continue:");
        outerLoop:
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if (i == 2 && j == 2) {
                    System.out.println("Skipping (2,2)");
                    continue;
                }
                if (i == 3 && j == 2) {
                    System.out.println("Breaking outer loop at (3,2)");
                    break outerLoop;
                }
                System.out.println("(" + i + "," + j + ")");
            }
        }
    }

    private static void demonstrateInfiniteLoops() {
        System.out.println("\n=== Infinite Loops ===");

        // Controlled infinite loop with break
        System.out.println("Controlled infinite loop with break:");
        int count = 0;
        while (true) {
            System.out.println("Iteration: " + count);
            count++;
            if (count >= 5) {
                System.out.println("Breaking out of infinite loop");
                break;
            }
        }

        // For loop as infinite loop
        System.out.println("\nFor loop as infinite loop:");
        count = 0;
        for (;;) {
            System.out.println("Iteration: " + count);
            count++;
            if (count >= 3) {
                System.out.println("Breaking out of infinite for loop");
                break;
            }
        }

        // Practical use case: polling until condition is met
        System.out.println("\nPolling until condition is met:");
        boolean conditionMet = false;
        count = 0;

        while (!conditionMet) {
            System.out.println("Checking condition...");
            count++;
            
            // Simulate some condition that eventually becomes true
            if (count >= 3) {
                conditionMet = true;
                System.out.println("Condition met after " + count + " checks");
            } else {
                System.out.println("Condition not met yet, retrying...");
            }
        }
    }

    private static void demonstrateGotchas() {
        System.out.println("\n=== Common Gotchas and Edge Cases ===");

        // Gotcha 1: Off-by-one errors
        System.out.println("Gotcha 1: Off-by-one errors");
        System.out.println("Correct way to iterate through array of length 5:");
        int[] array = new int[5];
        for (int i = 0; i < array.length; i++) {
            System.out.println("Index " + i + " is valid");
        }

        // Gotcha 2: Infinite loop due to wrong condition
        System.out.println("\nGotcha 2: Potential infinite loop due to wrong condition");
        System.out.println("Example: for (int i = 0; i >= 0; i++) - will run forever");
        System.out.println("Fix: Add a break condition or correct the loop condition");

        // Gotcha 3: Modifying loop variable inside the loop
        System.out.println("\nGotcha 3: Modifying loop variable inside the loop");
        System.out.println("Example of problematic code:");
        System.out.println("for (int i = 0; i < 5; i++) {");
        System.out.println("    // Some code");
        System.out.println("    i++; // Problematic: skips iterations");
        System.out.println("}");

        // Gotcha 4: Forgetting to update the loop variable
        System.out.println("\nGotcha 4: Forgetting to update the loop variable in while loops");
        System.out.println("Example of problematic code:");
        System.out.println("while (count < 5) {");
        System.out.println("    // Some code");
        System.out.println("    // Missing: count++; - causes infinite loop");
        System.out.println("}");

        // Gotcha 5: Using == for floating-point comparisons
        System.out.println("\nGotcha 5: Using == for floating-point comparisons");
        System.out.println("Example of problematic code:");
        System.out.println("for (double d = 0.0; d != 1.0; d += 0.1) {");
        System.out.println("    // May never terminate due to floating-point precision");
        System.out.println("}");
        System.out.println("Fix: Use a range check or integer-based loop");
    }
}