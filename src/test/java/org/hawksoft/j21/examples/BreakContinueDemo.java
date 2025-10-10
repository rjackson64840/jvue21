package org.hawksoft.j21.examples;

// Topic E: break and continue statements

public class BreakContinueDemo {
    public static void main(String[] args) {
        // Basic break statement
        demonstrateBasicBreak();

        // Basic continue statement
        demonstrateBasicContinue();

        // Break in nested loops
        demonstrateBreakInNestedLoops();

        // Continue in nested loops
        demonstrateContinueInNestedLoops();

        // Break in switch statements
        demonstrateBreakInSwitch();

        // Break with while and do-while loops
        demonstrateBreakWithWhileLoops();

        // Continue with while and do-while loops
        demonstrateContinueWithWhileLoops();

        // Common gotchas and edge cases
        demonstrateGotchas();
    }

    private static void demonstrateBasicBreak() {
        System.out.println("\n=== Basic Break Statement ===");

        System.out.println("Break to exit a loop early:");
        for (int i = 0; i < 10; i++) {
            if (i == 5) {
                System.out.println("Breaking at i = " + i);
                break;  // Exit the loop when i equals 5
            }
            System.out.println("i = " + i);
        }
        System.out.println("Loop finished");

        // Break with condition
        System.out.println("\nBreak when a condition is met:");
        int[] numbers = {1, 3, 5, 7, 9, 11, 13, 15};
        int searchFor = 9;
        int foundIndex = -1;

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == searchFor) {
                foundIndex = i;
                break;  // Exit once we find the number
            }
        }

        if (foundIndex != -1) {
            System.out.println("Found " + searchFor + " at index " + foundIndex);
        } else {
            System.out.println(searchFor + " not found");
        }
    }

    private static void demonstrateBasicContinue() {
        System.out.println("\n=== Basic Continue Statement ===");

        System.out.println("Continue to skip current iteration:");
        for (int i = 0; i < 10; i++) {
            if (i % 2 == 0) {
                System.out.println("Skipping even number: " + i);
                continue;  // Skip even numbers
            }
            System.out.println("Processing odd number: " + i);
        }

        // Continue with complex condition
        System.out.println("\nContinue with complex condition:");
        int[] values = {-5, -3, 0, 2, 4, 6, 8, 10};
        int sum = 0;

        for (int value : values) {
            // Skip negative numbers and zeros
            if (value <= 0) {
                System.out.println("Skipping non-positive value: " + value);
                continue;
            }

            // Skip numbers greater than 8
            if (value > 8) {
                System.out.println("Skipping value > 8: " + value);
                continue;
            }

            sum += value;
            System.out.println("Added " + value + " to sum, now: " + sum);
        }

        System.out.println("Final sum: " + sum);
    }

    private static void demonstrateBreakInNestedLoops() {
        System.out.println("\n=== Break in Nested Loops ===");

        System.out.println("Break in inner loop only:");
        for (int i = 0; i < 3; i++) {
            System.out.println("Outer loop i = " + i);

            for (int j = 0; j < 5; j++) {
                if (j == 2) {
                    System.out.println("  Breaking inner loop at j = " + j);
                    break;  // Breaks only the inner loop
                }
                System.out.println("  Inner loop j = " + j);
            }
        }

        // Labeled break to break outer loop
        System.out.println("\nLabeled break to exit outer loop:");
        outerLoop:
        for (int i = 0; i < 3; i++) {
            System.out.println("Outer loop i = " + i);

            for (int j = 0; j < 5; j++) {
                if (i == 1 && j == 2) {
                    System.out.println("  Breaking outer loop at i = " + i + ", j = " + j);
                    break outerLoop;  // Breaks the labeled outer loop
                }
                System.out.println("  Inner loop j = " + j);
            }
        }
        System.out.println("Both loops exited");

        // Searching a 2D array
        System.out.println("\nSearching a 2D array with break:");
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        int target = 5;
        boolean found = false;
        int row = -1, col = -1;

        searchLoop:
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (matrix[i][j] == target) {
                    found = true;
                    row = i;
                    col = j;
                    break searchLoop;  // Exit both loops when found
                }
            }
        }

        if (found) {
            System.out.println("Found " + target + " at position [" + row + "][" + col + "]");
        } else {
            System.out.println(target + " not found in matrix");
        }
    }

    private static void demonstrateContinueInNestedLoops() {
        System.out.println("\n=== Continue in Nested Loops ===");

        System.out.println("Continue in inner loop only:");
        for (int i = 0; i < 3; i++) {
            System.out.println("Outer loop i = " + i);

            for (int j = 0; j < 5; j++) {
                if (j % 2 == 0) {
                    System.out.println("  Skipping even j = " + j);
                    continue;  // Skips current iteration of inner loop
                }
                System.out.println("  Processing odd j = " + j);
            }
        }

        // Labeled continue to continue outer loop
        System.out.println("\nLabeled continue to skip to next iteration of outer loop:");
        outerLoop:
        for (int i = 0; i < 3; i++) {
            System.out.println("Outer loop i = " + i);

            for (int j = 0; j < 5; j++) {
                if (j == 2) {
                    System.out.println("  Continuing outer loop at j = " + j);
                    continue outerLoop;  // Skips to next iteration of outer loop
                }
                System.out.println("  Inner loop j = " + j);
            }
            System.out.println("End of outer loop iteration");
        }
    }

    private static void demonstrateBreakInSwitch() {
        System.out.println("\n=== Break in Switch Statements ===");

        // Break in switch statement
        for (int day = 1; day <= 7; day++) {
            System.out.print("Day " + day + " is ");

            switch (day) {
                case 1:
                    System.out.println("Monday");
                    break;  // Without break, execution would fall through to the next case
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
                    System.out.println("Saturday");
                    break;
                case 7:
                    System.out.println("Sunday");
                    break;
                default:
                    System.out.println("Invalid day");
            }
        }

        // Intentional fall-through (no break)
        System.out.println("\nIntentional fall-through in switch:");
        for (int month = 1; month <= 12; month++) {
            System.out.print("Month " + month + " has ");

            switch (month) {
                case 2:  // February
                    System.out.println("28 or 29 days");
                    break;
                case 4:  // April
                case 6:  // June
                case 9:  // September
                case 11: // November
                    System.out.println("30 days");
                    break;
                default: // All other months
                    System.out.println("31 days");
            }
        }
    }

    private static void demonstrateBreakWithWhileLoops() {
        System.out.println("\n=== Break with While and Do-While Loops ===");

        // Break in while loop
        System.out.println("Break in while loop:");
        int i = 0;
        while (i < 10) {
            if (i == 5) {
                System.out.println("Breaking at i = " + i);
                break;  // Exit the loop when i equals 5
            }
            System.out.println("i = " + i);
            i++;
        }

        // Break in do-while loop
        System.out.println("\nBreak in do-while loop:");
        i = 0;
        do {
            if (i == 3) {
                System.out.println("Breaking at i = " + i);
                break;  // Exit the loop when i equals 3
            }
            System.out.println("i = " + i);
            i++;
        } while (i < 10);

        // Break with complex condition
        System.out.println("\nBreak with complex condition:");
        int sum = 0;
        i = 1;
        while (true) {  // Infinite loop
            sum += i;
            i++;
            
            // Break when sum exceeds 20 or i exceeds 10
            if (sum > 20 || i > 10) {
                System.out.println("Breaking loop: sum = " + sum + ", i = " + i);
                break;
            }
            
            System.out.println("Sum = " + sum + ", i = " + i);
        }
    }

    private static void demonstrateContinueWithWhileLoops() {
        System.out.println("\n=== Continue with While and Do-While Loops ===");

        // Continue in while loop
        System.out.println("Continue in while loop:");
        int i = 0;
        while (i < 10) {
            i++;  // Increment before continue to avoid infinite loop
            if (i % 2 == 0) {
                System.out.println("Skipping even number: " + i);
                continue;  // Skip even numbers
            }
            System.out.println("Processing odd number: " + i);
        }

        // Continue in do-while loop
        System.out.println("\nContinue in do-while loop:");
        i = 0;
        do {
            i++;  // Increment before continue to avoid infinite loop
            if (i % 3 != 0) {
                System.out.println("Skipping non-multiple of 3: " + i);
                continue;  // Skip numbers not divisible by 3
            }
            System.out.println("Processing multiple of 3: " + i);
        } while (i < 10);

        // Continue with complex condition
        System.out.println("\nContinue with complex condition:");
        i = 0;
        int sum = 0;
        while (i < 20) {
            i++;
            
            // Skip numbers that are even or multiples of 3
            if (i % 2 == 0 || i % 3 == 0) {
                System.out.println("Skipping " + i);
                continue;
            }
            
            sum += i;
            System.out.println("Added " + i + " to sum, now: " + sum);
        }
        System.out.println("Final sum: " + sum);
    }

    private static void demonstrateGotchas() {
        System.out.println("\n=== Common Gotchas and Edge Cases ===");

        // Gotcha 1: Forgetting to increment in while loop with continue
        System.out.println("Gotcha 1: Forgetting to increment in while loop with continue");
        System.out.println("Example of problematic code:");
        System.out.println("int i = 0;");
        System.out.println("while (i < 5) {");
        System.out.println("    if (someCondition) {");
        System.out.println("        continue;  // Infinite loop if i is not incremented before continue");
        System.out.println("    }");
        System.out.println("    i++;");
        System.out.println("}");
        System.out.println("Fix: Increment i before continue or use a for loop instead");

        // Gotcha 2: Unreachable code after break or continue
        System.out.println("\nGotcha 2: Unreachable code after break or continue");
        System.out.println("Example of problematic code:");
        System.out.println("for (int i = 0; i < 5; i++) {");
        System.out.println("    if (i == 3) {");
        System.out.println("        break;");
        System.out.println("        doSomething();  // Unreachable code - compiler error");
        System.out.println("    }");
        System.out.println("}");

        // Gotcha 3: Labeled break/continue with incorrect scope
        System.out.println("\nGotcha 3: Labeled break/continue with incorrect scope");
        System.out.println("Example of problematic code:");
        System.out.println("outerLoop:");
        System.out.println("for (int i = 0; i < 3; i++) {");
        System.out.println("    // Some code");
        System.out.println("}");
        System.out.println("");
        System.out.println("for (int j = 0; j < 3; j++) {");
        System.out.println("    break outerLoop;  // Error: can't break to a label outside current scope");
        System.out.println("}");

        // Gotcha 4: Break vs. return
        System.out.println("\nGotcha 4: Break vs. return");
        System.out.println("- break exits the current loop or switch");
        System.out.println("- return exits the entire method");
        System.out.println("Example:");
        System.out.println("void method() {");
        System.out.println("    for (int i = 0; i < 5; i++) {");
        System.out.println("        if (condition1) break;    // Exits only the for loop");
        System.out.println("        if (condition2) return;   // Exits the entire method");
        System.out.println("    }");
        System.out.println("    // Code here executes after break but not after return");
        System.out.println("}");

        // Gotcha 5: Switch without breaks
        System.out.println("\nGotcha 5: Switch without breaks (unintentional fall-through)");
        System.out.println("Example of problematic code:");
        System.out.println("switch (value) {");
        System.out.println("    case 1:");
        System.out.println("        doSomething();");
        System.out.println("        // Missing break - falls through to next case");
        System.out.println("    case 2:");
        System.out.println("        doSomethingElse();  // Executes for both case 1 and case 2");
        System.out.println("        break;");
        System.out.println("}");
    }
}