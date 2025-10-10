package org.hawksoft.j21.examples;

/**
 * Demonstrates exception handling in Java.
 * This example covers try/catch/finally blocks, multiple catch blocks, and exception handling best practices.
 */
public class ExceptionHandlingDemo {
    public static void main(String[] args) {
        // Basic try-catch
        try {
            int result = divide(10, 0);
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic error: " + e.getMessage());
        }

        // try-catch-finally
        try {
            int[] numbers = {1, 2, 3};
            System.out.println(numbers[5]); // ArrayIndexOutOfBoundsException
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index error: " + e.getMessage());
        } finally {
            System.out.println("This always executes");
        }
    }

    private static int divide(int a, int b) {
        return a / b;
    }
}