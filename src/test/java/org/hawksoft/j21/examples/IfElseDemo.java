package org.hawksoft.j21.examples;

import java.util.Objects;

/**
 * Demonstrates if/else statements in Java.
 * This example covers basic if/else, nested if/else, ternary operators, logical operators, and common gotchas.
 */
public class IfElseDemo {
    public static void main(String[] args) {
        // Basic if/else statements
        demonstrateBasicIfElse();

        // Nested if/else statements
        demonstrateNestedIfElse();

        // Ternary operator (conditional expression)
        demonstrateTernaryOperator();

        // Logical operators in conditions
        demonstrateLogicalOperators();

        // Common gotchas and edge cases
        demonstrateGotchas();
    }

    private static void demonstrateBasicIfElse() {
        System.out.println("\n=== Basic if/else Statements ===");

        int score = 85;

        // Simple if statement
        if (score > 60) {
            System.out.println("You passed the exam!");
        }

        // if-else statement
        if (score > 60) {
            System.out.println("You passed the exam!");
        } else {
            System.out.println("You failed the exam.");
        }

        // if-else if-else statement (multiple conditions)
        if (score >= 90) {
            System.out.println("A grade");
        } else if (score >= 80) {
            System.out.println("B grade");
        } else if (score >= 70) {
            System.out.println("C grade");
        } else if (score >= 60) {
            System.out.println("D grade");
        } else {
            System.out.println("F grade");
        }

        // Using block statements vs. single statements
        if (score > 90)
            System.out.println("Excellent score!"); // Single statement, no braces needed

        if (score < 50) {
            System.out.println("Low score."); // Block with braces
            System.out.println("You need to study more.");
        }
    }

    private static void demonstrateNestedIfElse() {
        System.out.println("\n=== Nested if/else Statements ===");

        int age = 25;
        boolean hasLicense = true;

        // Nested if statements
        if (age >= 18) {
            System.out.println("You are an adult.");

            if (hasLicense) {
                System.out.println("You can drive a car.");
            } else {
                System.out.println("You need a license to drive.");
            }
        } else {
            System.out.println("You are a minor.");

            if (age >= 16) {
                System.out.println("You can apply for a learner's permit.");
            } else {
                System.out.println("You are too young to drive.");
            }
        }

        // Alternative using logical operators (flattening nested ifs)
        if (age >= 18 && hasLicense) {
            System.out.println("Adult with a license can drive.");
        } else if (age >= 18) {
            System.out.println("Adult without a license cannot drive.");
        } else if (age >= 16) {
            System.out.println("Minor can apply for a learner's permit.");
        } else {
            System.out.println("Too young to drive.");
        }
    }

    private static void demonstrateTernaryOperator() {
        System.out.println("\n=== Ternary Operator ===");

        int score = 75;

        // Basic ternary operator
        String result = (score >= 60) ? "Pass" : "Fail";
        System.out.println("Exam result: " + result);

        // Ternary operator with expressions
        int bonus = (score > 90) ? 10 : (score > 80) ? 5 : 0;
        System.out.println("Bonus points: " + bonus);

        // Ternary vs. if-else equivalent
        String grade;

        // Using if-else
        if (score >= 90) {
            grade = "A";
        } else if (score >= 80) {
            grade = "B";
        } else if (score >= 70) {
            grade = "C";
        } else if (score >= 60) {
            grade = "D";
        } else {
            grade = "F";
        }

        System.out.println("Grade (if-else): " + grade);

        // Using nested ternary (less readable but equivalent)
        String ternaryGrade = (score >= 90) ? "A" : 
                             (score >= 80) ? "B" : 
                             (score >= 70) ? "C" : 
                             (score >= 60) ? "D" : "F";

        System.out.println("Grade (ternary): " + ternaryGrade);
    }

    private static void demonstrateLogicalOperators() {
        System.out.println("\n=== Logical Operators in Conditions ===");

        int age = 25;
        double income = 50000.0;
        boolean hasDebt = false;

        // Logical AND (&&)
        if (age >= 21 && income > 30000) {
            System.out.println("Eligible for standard loan.");
        }

        // Logical OR (||)
        if (age < 21 || income < 30000) {
            System.out.println("May need a co-signer for loan.");
        }

        // Logical NOT (!)
        if (!hasDebt) {
            System.out.println("No existing debt.");
        }

        // Combining logical operators
        if ((age >= 21 && income > 40000) || (age >= 25 && income > 30000 && !hasDebt)) {
            System.out.println("Eligible for premium loan.");
        }

        // Short-circuit evaluation
        boolean isEligible = checkAge(age) && checkIncome(income);
        System.out.println("Loan eligibility: " + isEligible);
    }

    private static boolean checkAge(int age) {
        System.out.println("Checking age...");
        return age >= 21;
    }

    private static boolean checkIncome(double income) {
        System.out.println("Checking income...");
        return income > 30000;
    }

    private static void demonstrateGotchas() {
        System.out.println("\n=== Common Gotchas and Edge Cases ===");

        // GOTCHA 1: Missing braces for multi-statement blocks
        System.out.println("GOTCHA 1: Missing braces");

        int x = 10;

        if (x > 5)
            System.out.println("x is greater than 5");
            System.out.println("This always executes regardless of the condition!"); // Not part of the if block!

        // Correct version with braces
        if (x > 5) {
            System.out.println("x is greater than 5 (with braces)");
            System.out.println("This is part of the if block.");
        }

        // GOTCHA 2: Assignment (=) vs. equality (==) in conditions
        System.out.println("\nGOTCHA 2: Assignment vs. equality");

        boolean isValid = false;

        // This is a bug - assigns true to isValid and then evaluates isValid (which is now true)
        if (isValid = true) {
            System.out.println("This will always execute because of assignment in condition!");
        }

        isValid = false;

        // Correct comparison
        if (isValid == true) {
            System.out.println("This won't execute because isValid is false");
        }

        // GOTCHA 3: Dangling else problem
        System.out.println("\nGOTCHA 3: Dangling else");

        int a = 5, b = 10;

        // Which if does the else belong to?
        if (a > 0)
            if (b < 0)
                System.out.println("Both conditions are true");
        else
            System.out.println("At least one condition is false"); // This belongs to the inner if!

        // Clearer with braces
        if (a > 0) {
            if (b < 0) {
                System.out.println("Both conditions are true (with braces)");
            } else {
                System.out.println("a > 0 but b >= 0");
            }
        }

        // GOTCHA 4: Null checks
        System.out.println("\nGOTCHA 4: Null checks");

        String name = null;

        // This will throw NullPointerException
        try {
            if (name.equals("John")) { // NullPointerException if name is null
                System.out.println("Hello John!");
            }
        } catch (NullPointerException e) {
            System.out.println("Caught NullPointerException: " + e.getMessage());
        }

        // Safer version - check for null first
        if (name != null && name.equals("John")) {
            System.out.println("Hello John! (safe check)");
        }

        // Or use Objects.equals which handles null
        if (Objects.equals(name, "John")) {
            System.out.println("Hello John! (using Objects.equals)");
        }

        // GOTCHA 5: Floating-point comparisons
        System.out.println("\nGOTCHA 5: Floating-point comparisons");

        double d1 = 0.1 + 0.2;
        double d2 = 0.3;

        System.out.println("d1 = " + d1);
        System.out.println("d2 = " + d2);

        // Direct comparison may not work due to floating-point precision
        if (d1 == d2) {
            System.out.println("d1 equals d2 (direct comparison)");
        } else {
            System.out.println("d1 does not equal d2 (direct comparison)");
        }

        // Better approach: use an epsilon (small threshold)
        double epsilon = 0.0001;
        if (Math.abs(d1 - d2) < epsilon) {
            System.out.println("d1 approximately equals d2 (using epsilon)");
        }
    }
}