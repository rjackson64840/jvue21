package org.hawksoft.j21.examples;

// Topic F: Labeled statements

public class LabeledStatementsDemo {
    public static void main(String[] args) {
        // Basic labeled break
        demonstrateBasicLabeledBreak();

        // Basic labeled continue
        demonstrateBasicLabeledContinue();

        // Labeled break with multiple nested loops
        demonstrateLabeledBreakWithMultipleLoops();

        // Labeled continue with multiple nested loops
        demonstrateLabeledContinueWithMultipleLoops();

        // Labeled statements with while and do-while loops
        demonstrateLabeledStatementsWithWhileLoops();

        // Practical use cases for labeled statements
        demonstratePracticalUseCases();

        // Common gotchas and edge cases
        demonstrateGotchas();
    }

    private static void demonstrateBasicLabeledBreak() {
        System.out.println("\n=== Basic Labeled Break ===");

        System.out.println("Breaking out of nested loops with labeled break:");

        // Labeled break to exit outer loop from inner loop
        outerLoop: for (int i = 0; i < 3; i++) {
            System.out.println("Outer loop i = " + i);

            for (int j = 0; j < 3; j++) {
                System.out.println("  Inner loop j = " + j);

                if (i == 1 && j == 1) {
                    System.out.println("  Found target at i = " + i + ", j = " + j);
                    System.out.println("  Breaking out of outer loop");
                    break outerLoop;  // Break out of both loops
                }
            }

            System.out.println("End of outer loop iteration");
        }

        System.out.println("After nested loops");

        // Comparison with regular break
        System.out.println("\nComparison with regular break:");

        for (int i = 0; i < 3; i++) {
            System.out.println("Outer loop i = " + i);

            for (int j = 0; j < 3; j++) {
                System.out.println("  Inner loop j = " + j);

                if (i == 1 && j == 1) {
                    System.out.println("  Found target at i = " + i + ", j = " + j);
                    System.out.println("  Breaking out of inner loop only");
                    break;  // Break out of inner loop only
                }
            }

            System.out.println("End of outer loop iteration");
        }
    }

    private static void demonstrateBasicLabeledContinue() {
        System.out.println("\n=== Basic Labeled Continue ===");

        System.out.println("Continuing outer loop with labeled continue:");

        // Labeled continue to skip to next iteration of outer loop
        outerLoop: for (int i = 0; i < 3; i++) {
            System.out.println("Outer loop i = " + i);

            for (int j = 0; j < 3; j++) {
                System.out.println("  Inner loop j = " + j);

                if (i == 1 && j == 1) {
                    System.out.println("  Found target at i = " + i + ", j = " + j);
                    System.out.println("  Continuing to next iteration of outer loop");
                    continue outerLoop;  // Skip to next iteration of outer loop
                }
            }

            System.out.println("End of outer loop iteration");
        }

        // Comparison with regular continue
        System.out.println("\nComparison with regular continue:");

        for (int i = 0; i < 3; i++) {
            System.out.println("Outer loop i = " + i);

            for (int j = 0; j < 3; j++) {
                System.out.println("  Inner loop j = " + j);

                if (i == 1 && j == 1) {
                    System.out.println("  Found target at i = " + i + ", j = " + j);
                    System.out.println("  Continuing to next iteration of inner loop only");
                    continue;  // Skip to next iteration of inner loop only
                }
            }

            System.out.println("End of outer loop iteration");
        }
    }

    private static void demonstrateLabeledBreakWithMultipleLoops() {
        System.out.println("\n=== Labeled Break with Multiple Nested Loops ===");

        // Triple nested loops with labeled break
        outerLoop: for (int i = 0; i < 3; i++) {
            System.out.println("Outer loop i = " + i);

            middleLoop: for (int j = 0; j < 3; j++) {
                System.out.println("  Middle loop j = " + j);

                for (int k = 0; k < 3; k++) {
                    System.out.println("    Inner loop k = " + k);

                    if (i == 1 && j == 1 && k == 1) {
                        System.out.println("    Found target at i = " + i + ", j = " + j + ", k = " + k);
                        
                        // Different break options:
                        
                        // Break out of innermost loop only
                        // break;
                        
                        // Break out of middle loop
                        // break middleLoop;
                        
                        // Break out of all loops
                        System.out.println("    Breaking out of all loops");
                        break outerLoop;
                    }
                }
            }
        }

        // Searching a 3D array with labeled break
        System.out.println("\nSearching a 3D array with labeled break:");
        int[][][] cube = {
            {{1, 2}, {3, 4}},
            {{5, 6}, {7, 8}},
            {{9, 10}, {11, 12}}
        };
        int target = 7;
        boolean found = false;
        int x = -1, y = -1, z = -1;

        searchLoop: for (int i = 0; i < cube.length; i++) {
            for (int j = 0; j < cube[i].length; j++) {
                for (int k = 0; k < cube[i][j].length; k++) {
                    if (cube[i][j][k] == target) {
                        found = true;
                        x = i;
                        y = j;
                        z = k;
                        break searchLoop;  // Exit all loops when found
                    }
                }
            }
        }

        if (found) {
            System.out.println("Found " + target + " at position [" + x + "][" + y + "][" + z + "]");
        } else {
            System.out.println(target + " not found in cube");
        }
    }

    private static void demonstrateLabeledContinueWithMultipleLoops() {
        System.out.println("\n=== Labeled Continue with Multiple Nested Loops ===");

        // Triple nested loops with labeled continue
        outerLoop: for (int i = 0; i < 3; i++) {
            System.out.println("Outer loop i = " + i);

            middleLoop: for (int j = 0; j < 3; j++) {
                System.out.println("  Middle loop j = " + j);

                for (int k = 0; k < 3; k++) {
                    // Skip specific combinations
                    if (j == 1 && k == 1) {
                        System.out.println("    Skipping j = 1, k = 1");
                        continue; // Skip current iteration of innermost loop
                    }
                    
                    if (i == 1 && k == 2) {
                        System.out.println("    Skipping to next iteration of middle loop at i = 1, k = 2");
                        continue middleLoop; // Skip to next iteration of middle loop
                    }
                    
                    if (i == 2 && j == 1 && k == 0) {
                        System.out.println("    Skipping to next iteration of outer loop at i = 2, j = 1, k = 0");
                        continue outerLoop; // Skip to next iteration of outer loop
                    }
                    
                    System.out.println("    Processing i = " + i + ", j = " + j + ", k = " + k);
                }
            }
        }
    }

    private static void demonstrateLabeledStatementsWithWhileLoops() {
        System.out.println("\n=== Labeled Statements with While and Do-While Loops ===");

        // Labeled break with while loops
        System.out.println("Labeled break with while loops:");
        
        int i = 0;
        outerWhile: while (i < 3) {
            System.out.println("Outer while i = " + i);
            
            int j = 0;
            while (j < 3) {
                System.out.println("  Inner while j = " + j);
                
                if (i == 1 && j == 1) {
                    System.out.println("  Breaking outer while at i = " + i + ", j = " + j);
                    break outerWhile;
                }
                
                j++;
            }
            
            i++;
        }
        
        // Labeled continue with do-while loops
        System.out.println("\nLabeled continue with do-while loops:");
        
        i = 0;
        outerDoWhile: do {
            System.out.println("Outer do-while i = " + i);
            
            int j = 0;
            do {
                System.out.println("  Inner do-while j = " + j);
                
                if (i == 1 && j == 1) {
                    System.out.println("  Continuing outer do-while at i = " + i + ", j = " + j);
                    i++;
                    continue outerDoWhile;
                }
                
                j++;
            } while (j < 3);
            
            i++;
        } while (i < 3);
    }

    private static void demonstratePracticalUseCases() {
        System.out.println("\n=== Practical Use Cases for Labeled Statements ===");

        // Use case 1: Early termination of complex algorithms
        System.out.println("Use case 1: Early termination of complex algorithms");
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        
        // Find first even number in each row, exit when found in any row
        boolean foundEven = false;
        searchEven: for (int i = 0; i < matrix.length; i++) {
            System.out.println("Checking row " + i);
            for (int j = 0; j < matrix[i].length; j++) {
                if (matrix[i][j] % 2 == 0) {
                    System.out.println("Found even number " + matrix[i][j] + " at position [" + i + "][" + j + "]");
                    foundEven = true;
                    break searchEven;
                }
            }
        }
        
        // Use case 2: Skipping specific iterations in complex nested loops
        System.out.println("\nUse case 2: Skipping specific iterations in complex nested loops");
        
        // Process a matrix but skip certain patterns
        processMatrix: for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                // Skip diagonal elements
                if (i == j) {
                    System.out.println("Skipping diagonal element at [" + i + "][" + j + "]");
                    continue;
                }
                
                // Skip processing rest of row if sum is too large
                if (i + j > 3) {
                    System.out.println("Sum too large, skipping rest of row " + i);
                    continue processMatrix;
                }
                
                System.out.println("Processing element at [" + i + "][" + j + "]");
            }
        }
    }

    private static void demonstrateGotchas() {
        System.out.println("\n=== Common Gotchas and Edge Cases ===");

        // Gotcha 1: Labeled statement scope
        System.out.println("Gotcha 1: Labeled statement scope");
        System.out.println("Labels must be in the same scope as the break/continue statement");
        System.out.println("Example of problematic code:");
        System.out.println("outerLoop:");
        System.out.println("for (int i = 0; i < 3; i++) {");
        System.out.println("    // Some code");
        System.out.println("}");
        System.out.println("");
        System.out.println("// In a different scope");
        System.out.println("void someMethod() {");
        System.out.println("    break outerLoop;  // Error: can't break to a label outside current scope");
        System.out.println("}");

        // Gotcha 2: Labeled statement placement
        System.out.println("\nGotcha 2: Labeled statement placement");
        System.out.println("Labels can only be applied to statements that can use break/continue");
        System.out.println("Example of problematic code:");
        System.out.println("label: int x = 10;  // Error: can't apply label to variable declaration");
        System.out.println("label: if (condition) { }  // Error: can't break/continue to an if statement");

        // Gotcha 3: Redundant labels
        System.out.println("\nGotcha 3: Redundant labels");
        System.out.println("Using labels when they're not needed makes code harder to read");
        System.out.println("Example of problematic code:");
        System.out.println("singleLoop:");
        System.out.println("for (int i = 0; i < 10; i++) {");
        System.out.println("    if (condition) {");
        System.out.println("        break singleLoop;  // Redundant label, simple break would suffice");
        System.out.println("    }");
        System.out.println("}");

        // Gotcha 4: Confusing labeled continue with labeled break
        System.out.println("\nGotcha 4: Confusing labeled continue with labeled break");
        System.out.println("- labeled break: exits the labeled statement completely");
        System.out.println("- labeled continue: skips to the next iteration of the labeled loop");
        System.out.println("This difference can lead to subtle bugs if confused");
    }
}