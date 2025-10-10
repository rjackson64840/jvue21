package org.hawksoft.j21.examples;

import java.io.*;

/**
 * Demonstrates resource handling in Java using try-with-resources.
 * This example covers automatic resource management and the AutoCloseable interface.
 */
public class ResourceHandlingDemo {
    public static void main(String[] args) {
        // Old way (pre-Java 7) - manual resource closing
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new FileReader("file.txt"));
            String line = reader.readLine();
            System.out.println(line);
        } catch (IOException e) {
            System.out.println("IO error: " + e.getMessage());
        } finally {
            // Need to close the resource in finally block
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                    System.out.println("Error closing reader: " + e.getMessage());
                }
            }
        }

        // New way (Java 7+) - try-with-resources
        // Resources are automatically closed when the try block exits
        try (BufferedReader autoReader = new BufferedReader(new FileReader("file.txt"))) {
            String line = autoReader.readLine();
            System.out.println(line);
        } catch (IOException e) {
            System.out.println("IO error: " + e.getMessage());
        }

        // Multiple resources
        try (
            FileInputStream input = new FileInputStream("input.txt");
            FileOutputStream output = new FileOutputStream("output.txt")
        ) {
            // Copy data from input to output
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = input.read(buffer)) != -1) {
                output.write(buffer, 0, bytesRead);
            }
        } catch (IOException e) {
            System.out.println("IO error: " + e.getMessage());
        }

        // Using custom AutoCloseable resources
        try (
            CustomResource resource1 = new CustomResource("Resource 1");
            CustomResource resource2 = new CustomResource("Resource 2")
        ) {
            resource1.doSomething();
            resource2.doSomething();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

// Custom resource that implements AutoCloseable
class CustomResource implements AutoCloseable {
    private String name;

    public CustomResource(String name) {
        this.name = name;
        System.out.println(name + " opened");
    }

    public void doSomething() {
        System.out.println("Using " + name);
    }

    @Override
    public void close() throws Exception {
        System.out.println(name + " closed");
    }
}