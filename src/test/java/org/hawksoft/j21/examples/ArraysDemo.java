package org.hawksoft.j21.examples;

import java.util.Arrays;

/**
 * Demonstrates arrays in Java.
 * This example covers array creation, initialization, access, and common operations.
 */
public class ArraysDemo {
    public static void main(String[] args) {
        // Array declaration and initialization
        int[] numbers = new int[5]; // Creates an array of 5 integers initialized to 0

        // Initializing array elements
        numbers[0] = 10;
        numbers[1] = 20;
        numbers[2] = 30;
        numbers[3] = 40;
        numbers[4] = 50;

        // Array literal syntax
        String[] fruits = {"Apple", "Banana", "Orange", "Mango", "Grapes"};

        // Accessing array elements
        System.out.println("First number: " + numbers[0]);
        System.out.println("Third fruit: " + fruits[2]);

        // Array length
        System.out.println("Number of fruits: " + fruits.length);

        // Iterating through an array with for loop
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("numbers[" + i + "] = " + numbers[i]);
        }

        // Enhanced for loop (for-each)
        for (String fruit : fruits) {
            System.out.println("Fruit: " + fruit);
        }

        // Multidimensional arrays
        int[][] matrix = new int[3][3]; // 3x3 matrix

        // Initializing a 2D array
        matrix[0][0] = 1; matrix[0][1] = 2; matrix[0][2] = 3;
        matrix[1][0] = 4; matrix[1][1] = 5; matrix[1][2] = 6;
        matrix[2][0] = 7; matrix[2][1] = 8; matrix[2][2] = 9;

        // Alternative initialization of 2D array
        int[][] anotherMatrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        // Iterating through a 2D array
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println(); // New line after each row
        }

        // Enhanced for loop with 2D array
        for (int[] row : anotherMatrix) {
            for (int value : row) {
                System.out.print(value + " ");
            }
            System.out.println();
        }

        // Arrays utility class
        int[] numbersToSort = {5, 2, 9, 1, 3};
        
        // Sorting
        Arrays.sort(numbersToSort);
        System.out.println("Sorted array: " + Arrays.toString(numbersToSort));
        
        // Binary search (on sorted array)
        int index = Arrays.binarySearch(numbersToSort, 3);
        System.out.println("Index of 3: " + index);
        
        // Fill
        int[] filledArray = new int[5];
        Arrays.fill(filledArray, 7);
        System.out.println("Filled array: " + Arrays.toString(filledArray));
        
        // Copy
        int[] original = {1, 2, 3, 4, 5};
        int[] copy = Arrays.copyOf(original, original.length);
        System.out.println("Copied array: " + Arrays.toString(copy));
        
        // Partial copy
        int[] partialCopy = Arrays.copyOfRange(original, 1, 4); // elements at index 1, 2, 3
        System.out.println("Partial copy: " + Arrays.toString(partialCopy));
        
        // Compare
        boolean areEqual = Arrays.equals(original, copy);
        System.out.println("Arrays are equal: " + areEqual);
        
        // Convert array to string
        System.out.println("Array as string: " + Arrays.toString(original));
    }
}