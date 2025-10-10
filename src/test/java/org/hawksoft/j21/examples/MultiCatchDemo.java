package org.hawksoft.j21.examples;

import java.io.*;
import java.sql.SQLException;

/**
 * Demonstrates multi-catch blocks in Java.
 * This example covers different ways to catch multiple exception types.
 */
public class MultiCatchDemo {
    public static void main(String[] args) {
        // Traditional multiple catch blocks
        try {
            if (Math.random() > 0.5) {
                throw new IOException("IO Error");
            } else {
                throw new SQLException("SQL Error");
            }
        } catch (IOException e) {
            System.out.println("IO Exception: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("SQL Exception: " + e.getMessage());
        }

        // Multi-catch (Java 7+) - catch multiple exception types in one block
        try {
            if (Math.random() > 0.7) {
                throw new IOException("IO Error");
            } else if (Math.random() > 0.3) {
                throw new SQLException("SQL Error");
            } else {
                throw new IllegalArgumentException("Invalid argument");
            }
        } catch (IOException | SQLException e) {
            // Handles both IOException and SQLException
            System.out.println("Data access exception: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Validation exception: " + e.getMessage());
        }

        // Exception hierarchy and catch order
        try {
            if (Math.random() > 0.5) {
                throw new FileNotFoundException("File not found");
            } else {
                throw new IOException("General IO error");
            }
        } catch (FileNotFoundException e) {
            // More specific exception first
            System.out.println("Specific: " + e.getMessage());
        } catch (IOException e) {
            // More general exception last
            System.out.println("General: " + e.getMessage());
        }

        // Incorrect order would cause compile error:
        /*
        try {
            // Some code that throws exceptions
        } catch (IOException e) {
            // More general exception
        } catch (FileNotFoundException e) {
            // More specific exception - Compile error: exception already caught
        }
        */

        // Rethrowing exceptions
        try {
            processFile();
        } catch (IOException | SQLException e) {
            System.out.println("Error processing file: " + e.getMessage());
        }
    }

    public static void processFile() throws IOException, SQLException {
        if (Math.random() > 0.5) {
            throw new IOException("IO Error in processing");
        } else {
            throw new SQLException("Database error in processing");
        }
    }
}