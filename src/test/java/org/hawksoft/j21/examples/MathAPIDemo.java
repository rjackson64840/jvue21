package org.hawksoft.j21.examples;

import java.util.Random;

/**
 * Demonstrates the Math API for mathematical operations in Java.
 * This example covers common mathematical functions, constants, and operations.
 */
public class MathAPIDemo {
    public static void main(String[] args) {
        // Basic Math operations
        demonstrateBasicMathOperations();
        
        // Trigonometric functions
        demonstrateTrigonometricFunctions();
        
        // Exponential and logarithmic functions
        demonstrateExponentialAndLogarithmic();
        
        // Rounding functions
        demonstrateRoundingFunctions();
        
        // Random number generation
        demonstrateRandomNumbers();
        
        // Math constants
        demonstrateMathConstants();
    }
    
    private static void demonstrateBasicMathOperations() {
        System.out.println("\n=== Basic Math Operations ===");
        
        // Absolute value
        int absInt = Math.abs(-10);       // 10
        double absDouble = Math.abs(-10.5); // 10.5
        
        System.out.println("Math.abs(-10) = " + absInt);
        System.out.println("Math.abs(-10.5) = " + absDouble);
        
        // Maximum and minimum
        int max = Math.max(10, 20);       // 20
        int min = Math.min(10, 20);       // 10
        
        System.out.println("Math.max(10, 20) = " + max);
        System.out.println("Math.min(10, 20) = " + min);
        
        // Power
        double power = Math.pow(2, 3);    // 8.0 (2^3)
        double squareRoot = Math.sqrt(25); // 5.0
        double cubeRoot = Math.cbrt(27);  // 3.0
        
        System.out.println("Math.pow(2, 3) = " + power);
        System.out.println("Math.sqrt(25) = " + squareRoot);
        System.out.println("Math.cbrt(27) = " + cubeRoot);
        
        // Hypotenuse (Pythagorean theorem)
        double hypotenuse = Math.hypot(3, 4); // 5.0
        System.out.println("Math.hypot(3, 4) = " + hypotenuse);
    }
    
    private static void demonstrateTrigonometricFunctions() {
        System.out.println("\n=== Trigonometric Functions ===");
        
        // Convert degrees to radians
        double degrees = 45;
        double radians = Math.toRadians(degrees);
        
        System.out.println(degrees + " degrees = " + radians + " radians");
        
        // Basic trigonometric functions (input in radians)
        double sin = Math.sin(radians);   // sine
        double cos = Math.cos(radians);   // cosine
        double tan = Math.tan(radians);   // tangent
        
        System.out.println("Math.sin(" + degrees + "°) = " + sin);
        System.out.println("Math.cos(" + degrees + "°) = " + cos);
        System.out.println("Math.tan(" + degrees + "°) = " + tan);
        
        // Inverse trigonometric functions (output in radians)
        double asin = Math.toDegrees(Math.asin(sin)); // arc sine
        double acos = Math.toDegrees(Math.acos(cos)); // arc cosine
        double atan = Math.toDegrees(Math.atan(tan)); // arc tangent
        
        System.out.println("Math.asin(" + sin + ") = " + asin + "°");
        System.out.println("Math.acos(" + cos + ") = " + acos + "°");
        System.out.println("Math.atan(" + tan + ") = " + atan + "°");
        
        // atan2 - computes the angle in the plane between the positive x-axis and the point (y, x)
        double atan2 = Math.toDegrees(Math.atan2(3, 3)); // arc tangent of y/x
        System.out.println("Math.atan2(3, 3) = " + atan2 + "°");
    }
    
    private static void demonstrateExponentialAndLogarithmic() {
        System.out.println("\n=== Exponential and Logarithmic Functions ===");
        
        // Exponential (e^x)
        double exp = Math.exp(1);  // e^1 = e ≈ 2.718
        double exp2 = Math.exp(2); // e^2 ≈ 7.389
        
        System.out.println("Math.exp(1) = " + exp);
        System.out.println("Math.exp(2) = " + exp2);
        
        // Natural logarithm (base e)
        double ln = Math.log(exp);  // ln(e) = 1
        double ln10 = Math.log(10); // ln(10) ≈ 2.303
        
        System.out.println("Math.log(e) = " + ln);
        System.out.println("Math.log(10) = " + ln10);
        
        // Base 10 logarithm
        double log10 = Math.log10(100); // log10(100) = 2
        double log10_1000 = Math.log10(1000); // log10(1000) = 3
        
        System.out.println("Math.log10(100) = " + log10);
        System.out.println("Math.log10(1000) = " + log10_1000);
        
        // Expm1 and log1p (more accurate for values close to 0)
        double expm1 = Math.expm1(0.01); // e^0.01 - 1
        double log1p = Math.log1p(0.01); // ln(1 + 0.01)
        
        System.out.println("Math.expm1(0.01) = " + expm1);
        System.out.println("Math.log1p(0.01) = " + log1p);
    }
    
    private static void demonstrateRoundingFunctions() {
        System.out.println("\n=== Rounding Functions ===");
        
        double value = 3.75;
        
        // Ceiling - rounds up
        double ceiling = Math.ceil(value);  // 4.0
        System.out.println("Math.ceil(" + value + ") = " + ceiling);
        
        // Floor - rounds down
        double floor = Math.floor(value);   // 3.0
        System.out.println("Math.floor(" + value + ") = " + floor);
        
        // Round - rounds to nearest integer
        long round = Math.round(value);     // 4
        System.out.println("Math.round(" + value + ") = " + round);
        
        // Truncate - removes decimal part (can use cast or floor)
        int truncate = (int) value;         // 3
        System.out.println("(int) " + value + " = " + truncate);
        
        // Rounding to specific decimal places (not directly in Math)
        double roundToTwoDecimals = Math.round(value * 100) / 100.0; // 3.75
        System.out.println("Round to 2 decimals: " + roundToTwoDecimals);
        
        // Handling negative numbers
        double negValue = -3.75;
        System.out.println("\nNegative value: " + negValue);
        System.out.println("Math.ceil(" + negValue + ") = " + Math.ceil(negValue));   // -3.0
        System.out.println("Math.floor(" + negValue + ") = " + Math.floor(negValue)); // -4.0
        System.out.println("Math.round(" + negValue + ") = " + Math.round(negValue)); // -4
    }
    
    private static void demonstrateRandomNumbers() {
        System.out.println("\n=== Random Number Generation ===");
        
        // Random value between 0.0 (inclusive) and 1.0 (exclusive)
        double random = Math.random();
        System.out.println("Math.random() = " + random);
        
        // Generate random integer between min (inclusive) and max (inclusive)
        int min = 1;
        int max = 100;
        int randomInt = (int) (Math.random() * (max - min + 1)) + min;
        System.out.println("Random integer between " + min + " and " + max + ": " + randomInt);
        
        // Generate multiple random numbers
        System.out.println("\nFive random numbers between 0 and 1:");
        for (int i = 0; i < 5; i++) {
            System.out.println("Random " + (i + 1) + ": " + Math.random());
        }
        
        // Note: For more advanced random number generation, use java.util.Random or java.security.SecureRandom
        System.out.println("\nNote: For more advanced random number generation,");
        System.out.println("use java.util.Random or java.security.SecureRandom classes.");

        Random r = new Random(44);
        System.out.println(r.nextDouble());
        System.out.println(r.nextInt(100));
    }
    
    private static void demonstrateMathConstants() {
        System.out.println("\n=== Mathematical Constants ===");
        
        // Pi (π)
        System.out.println("Math.PI = " + Math.PI);
        
        // Euler's number (e)
        System.out.println("Math.E = " + Math.E);
        
        // Other constants
        System.out.println("Math.sqrt(2) = " + Math.sqrt(2) + " (square root of 2)");
        
        // Calculating area of a circle
        double radius = 5;
        double area = Math.PI * Math.pow(radius, 2);
        System.out.println("\nArea of circle with radius " + radius + " = " + area);
        
        // Calculating circumference of a circle
        double circumference = 2 * Math.PI * radius;
        System.out.println("Circumference of circle with radius " + radius + " = " + circumference);
    }
}