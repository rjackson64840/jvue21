package org.hawksoft.jvue21.service;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.stream.Collectors;

/**
 * Service for loading code examples from the resources/examples directory or test classes.
 */
public class CodeExampleService {

    /**
     * Loads a code example from the resources/examples directory or test classes.
     * The method tries to find the file in the following locations, in order:
     * 1. examples/org/hawksoft/j21/examples/{filename}
     * 2. examples/{filename}
     * 3. org/hawksoft/j21/examples/{filename}
     * 4. {filename}
     *
     * @param filename The name of the file to load, with or without the package path.
     *                 For example: "PrimitivesAndWrappersDemo.java" or "org/hawksoft/j21/examples/PrimitivesAndWrappersDemo.java"
     * @return The content of the file as a string, or null if the file could not be found.
     */
    public String loadCodeExample(String filename) {
        // First try to load from examples directory with the full path
        try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream("examples/org/hawksoft/j21/examples/" + filename)) {
            if (inputStream != null) {
                try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {
                    return reader.lines().collect(Collectors.joining("\n"));
                }
            }
        } catch (IOException e) {
            // Log the error
            System.err.println("Error loading code example from examples directory with full path: " + e.getMessage());
        }

        // If not found, try to load from examples directory without the path
        try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream("examples/" + filename)) {
            if (inputStream != null) {
                try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {
                    return reader.lines().collect(Collectors.joining("\n"));
                }
            }
        } catch (IOException e) {
            // Log the error
            System.err.println("Error loading code example from examples directory: " + e.getMessage());
        }

        // If not found in examples directory, try to load from test classes with the full path
        try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream("org/hawksoft/j21/examples/" + filename)) {
            if (inputStream != null) {
                try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {
                    return reader.lines().collect(Collectors.joining("\n"));
                }
            }
        } catch (IOException e) {
            // Log the error
            System.err.println("Error loading code example from test classes with full path: " + e.getMessage());
        }

        // If not found, try to load from test classes without the path
        try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream(filename)) {
            if (inputStream != null) {
                try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {
                    return reader.lines().collect(Collectors.joining("\n"));
                }
            }
        } catch (IOException e) {
            // Log the error
            System.err.println("Error loading code example from test classes: " + e.getMessage());
        }

        return null;
    }

    /**
     * Checks if a code example file exists in either the resources/examples directory
     * or in the test classes, with or without the full path.
     *
     * @param filename The name of the file to check, including the package path.
     * @return true if the file exists, false otherwise.
     */
    public boolean exampleExists(String filename) {
        // First check in examples directory with the full path
        try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream("examples/org/hawksoft/j21/examples/" + filename)) {
            if (inputStream != null) {
                return true;
            }
        } catch (IOException e) {
            // Ignore
        }

        // If not found, check in examples directory without the path
        try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream("examples/" + filename)) {
            if (inputStream != null) {
                return true;
            }
        } catch (IOException e) {
            // Ignore
        }

        // If not found in examples directory, check in test classes with the full path
        try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream("org/hawksoft/j21/examples/" + filename)) {
            if (inputStream != null) {
                return true;
            }
        } catch (IOException e) {
            // Ignore
        }

        // If not found, check in test classes without the path
        try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream(filename)) {
            return inputStream != null;
        } catch (IOException e) {
            return false;
        }
    }
}
