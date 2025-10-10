package org.hawksoft.j21.examples;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

/**
 * Demonstrates basic file I/O operations in Java.
 * This example covers using the File class, reading and writing text files,
 * reading and writing binary files, using Scanner for file input,
 * using PrintWriter for formatted output, and using try-with-resources
 * for automatic resource management.
 */
public class FileIOBasicsDemo {
    public static void main(String[] args) {
        // File class for file and directory operations
        demonstrateFileClass();

        // Reading and writing text files
        demonstrateTextIO();

        // Reading and writing binary files
        demonstrateBinaryIO();

        // Using Scanner for file input
        demonstrateScanner();

        // Using PrintWriter for formatted output
        demonstratePrintWriter();

        // Using try-with-resources for automatic resource management
        demonstrateTryWithResources();
    }

    // Demonstrate File class operations
    private static void demonstrateFileClass() {
        System.out.println("\nFile Class Operations:");

        // Create a File object
        File file = new File("example.txt");

        // Check if file exists
        System.out.println("File exists: " + file.exists());

        try {
            // Create a new file
            boolean created = file.createNewFile();
            System.out.println("File created: " + created);

            // Get file information
            System.out.println("File name: " + file.getName());
            System.out.println("Absolute path: " + file.getAbsolutePath());
            System.out.println("Canonical path: " + file.getCanonicalPath());
            System.out.println("Parent: " + file.getParent());
            System.out.println("Is directory: " + file.isDirectory());
            System.out.println("Is file: " + file.isFile());
            System.out.println("Is hidden: " + file.isHidden());
            System.out.println("Length (bytes): " + file.length());
            System.out.println("Last modified: " + file.lastModified());

            // File permissions
            System.out.println("Can read: " + file.canRead());
            System.out.println("Can write: " + file.canWrite());
            System.out.println("Can execute: " + file.canExecute());

            // Create a directory
            File dir = new File("example_dir");
            boolean dirCreated = dir.mkdir();
            System.out.println("Directory created: " + dirCreated);

            // Create multiple directory levels
            File nestedDir = new File("parent/child/grandchild");
            boolean nestedCreated = nestedDir.mkdirs();
            System.out.println("Nested directories created: " + nestedCreated);

            // List files in a directory
            File currentDir = new File(".");
            System.out.println("\nFiles in current directory:");
            File[] files = currentDir.listFiles();
            if (files != null) {
                for (File f : files) {
                    System.out.println(f.getName() + (f.isDirectory() ? " (dir)" : ""));
                }
            }

            // File filtering
            System.out.println("\nText files in current directory:");
            File[] textFiles = currentDir.listFiles((dir1, name) -> name.endsWith(".txt"));
            if (textFiles != null) {
                for (File f : textFiles) {
                    System.out.println(f.getName());
                }
            }

            // Rename a file
            File renamedFile = new File("renamed_example.txt");
            boolean renamed = file.renameTo(renamedFile);
            System.out.println("File renamed: " + renamed);

            // Delete files and directories
            boolean fileDeleted = renamedFile.delete();
            System.out.println("File deleted: " + fileDeleted);

            boolean dirDeleted = dir.delete();
            System.out.println("Directory deleted: " + dirDeleted);

            // Delete nested directories (must be empty)
            if (nestedDir.exists()) {
                nestedDir.delete();
                new File("parent/child").delete();
                new File("parent").delete();
                System.out.println("Nested directories deleted");
            }

        } catch (IOException e) {
            System.out.println("IO error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Demonstrate text file I/O
    private static void demonstrateTextIO() {
        System.out.println("\nText File I/O:");

        // Writing to a text file
        try (FileWriter writer = new FileWriter("text_example.txt")) {
            writer.write("Hello, world!\n");
            writer.write("This is a text file.\n");
            writer.write("It contains multiple lines.\n");
            System.out.println("Text written to file");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }

        // Reading from a text file
        try (FileReader reader = new FileReader("text_example.txt")) {
            char[] buffer = new char[100];
            int charsRead = reader.read(buffer);
            String content = new String(buffer, 0, charsRead);
            System.out.println("Read from file:\n" + content);
        } catch (IOException e) {
            System.out.println("Error reading from file: " + e.getMessage());
        }

        // Using BufferedReader and BufferedWriter for efficiency
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("buffered_example.txt"))) {
            writer.write("Line 1");
            writer.newLine();
            writer.write("Line 2");
            writer.newLine();
            writer.write("Line 3");
            System.out.println("Text written to buffered file");
        } catch (IOException e) {
            System.out.println("Error writing to buffered file: " + e.getMessage());
        }

        // Reading line by line
        try (BufferedReader reader = new BufferedReader(new FileReader("buffered_example.txt"))) {
            String line;
            System.out.println("\nReading line by line:");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading from buffered file: " + e.getMessage());
        }

        // Using specific character encoding
        try (OutputStreamWriter writer = new OutputStreamWriter(
                new FileOutputStream("utf8_example.txt"), StandardCharsets.UTF_8)) {
            writer.write("UTF-8 encoded text: こんにちは世界");
            System.out.println("UTF-8 text written to file");
        } catch (IOException e) {
            System.out.println("Error writing UTF-8 text: " + e.getMessage());
        }

        try (InputStreamReader reader = new InputStreamReader(
                new FileInputStream("utf8_example.txt"), StandardCharsets.UTF_8)) {
            char[] buffer = new char[100];
            int charsRead = reader.read(buffer);
            String content = new String(buffer, 0, charsRead);
            System.out.println("Read UTF-8 text: " + content);
        } catch (IOException e) {
            System.out.println("Error reading UTF-8 text: " + e.getMessage());
        }
    }

    // Demonstrate binary file I/O
    private static void demonstrateBinaryIO() {
        System.out.println("\nBinary File I/O:");

        // Writing binary data
        try (FileOutputStream fos = new FileOutputStream("binary_example.dat")) {
            // Write individual bytes
            fos.write(65);  // ASCII 'A'
            fos.write(66);  // ASCII 'B'
            fos.write(67);  // ASCII 'C'

            // Write byte array
            byte[] data = {68, 69, 70, 71, 72};  // ASCII 'D', 'E', 'F', 'G', 'H'
            fos.write(data);

            System.out.println("Binary data written to file");
        } catch (IOException e) {
            System.out.println("Error writing binary data: " + e.getMessage());
        }

        // Reading binary data
        try (FileInputStream fis = new FileInputStream("binary_example.dat")) {
            // Read individual bytes
            int byte1 = fis.read();
            int byte2 = fis.read();
            int byte3 = fis.read();

            System.out.println("First three bytes: " + 
                              (char)byte1 + (char)byte2 + (char)byte3);

            // Read into byte array
            byte[] buffer = new byte[5];
            int bytesRead = fis.read(buffer);

            System.out.print("Next " + bytesRead + " bytes: ");
            for (int i = 0; i < bytesRead; i++) {
                System.out.print((char)buffer[i]);
            }
            System.out.println();
        } catch (IOException e) {
            System.out.println("Error reading binary data: " + e.getMessage());
        }

        // Using BufferedInputStream and BufferedOutputStream for efficiency
        try (BufferedOutputStream bos = new BufferedOutputStream(
                new FileOutputStream("buffered_binary.dat"))) {
            // Write 1000 bytes
            for (int i = 0; i < 1000; i++) {
                bos.write(i % 256);
            }
            System.out.println("Buffered binary data written");
        } catch (IOException e) {
            System.out.println("Error writing buffered binary data: " + e.getMessage());
        }

        try (BufferedInputStream bis = new BufferedInputStream(
                new FileInputStream("buffered_binary.dat"))) {
            // Read first 10 bytes
            System.out.print("First 10 bytes: ");
            for (int i = 0; i < 10; i++) {
                System.out.print(bis.read() + " ");
            }
            System.out.println();

            // Skip 980 bytes
            long skipped = bis.skip(980);
            System.out.println("Skipped " + skipped + " bytes");

            // Read last 10 bytes
            System.out.print("Last 10 bytes: ");
            int b;
            while ((b = bis.read()) != -1) {
                System.out.print(b + " ");
            }
            System.out.println();
        } catch (IOException e) {
            System.out.println("Error reading buffered binary data: " + e.getMessage());
        }

        // Using DataInputStream and DataOutputStream for primitive types
        try (DataOutputStream dos = new DataOutputStream(
                new FileOutputStream("data_example.dat"))) {
            // Write primitive types
            dos.writeInt(12345);
            dos.writeDouble(123.45);
            dos.writeBoolean(true);
            dos.writeUTF("Hello, DataOutputStream!");

            System.out.println("Primitive data written");
        } catch (IOException e) {
            System.out.println("Error writing primitive data: " + e.getMessage());
        }

        try (DataInputStream dis = new DataInputStream(
                new FileInputStream("data_example.dat"))) {
            // Read primitive types (must read in same order as written)
            int intValue = dis.readInt();
            double doubleValue = dis.readDouble();
            boolean booleanValue = dis.readBoolean();
            String stringValue = dis.readUTF();

            System.out.println("Read primitive data:");
            System.out.println("Int: " + intValue);
            System.out.println("Double: " + doubleValue);
            System.out.println("Boolean: " + booleanValue);
            System.out.println("String: " + stringValue);
        } catch (IOException e) {
            System.out.println("Error reading primitive data: " + e.getMessage());
        }
    }

    // Demonstrate Scanner for file input
    private static void demonstrateScanner() {
        System.out.println("\nScanner for File Input:");

        // Create a file with mixed data types
        try (PrintWriter writer = new PrintWriter("scanner_example.txt")) {
            writer.println("John Doe 25");
            writer.println("Jane Smith 30");
            writer.println("42 3.14159 true");
            System.out.println("Data written for Scanner example");
        } catch (IOException e) {
            System.out.println("Error creating Scanner example file: " + e.getMessage());
        }

        // Read using Scanner
        try (Scanner scanner = new Scanner(new File("scanner_example.txt"))) {
            // Read first line as tokens
            String firstName = scanner.next();
            String lastName = scanner.next();
            int age = scanner.nextInt();
            System.out.println("Person: " + firstName + " " + lastName + ", Age: " + age);

            // Read second line as tokens
            firstName = scanner.next();
            lastName = scanner.next();
            age = scanner.nextInt();
            System.out.println("Person: " + firstName + " " + lastName + ", Age: " + age);

            // Read third line with different data types
            int number = scanner.nextInt();
            double pi = scanner.nextDouble();
            boolean flag = scanner.nextBoolean();
            System.out.println("Mixed data: " + number + ", " + pi + ", " + flag);
        } catch (IOException | java.util.InputMismatchException e) {
            System.out.println("Error reading with Scanner: " + e.getMessage());
        }

        // Using Scanner with delimiters
        try (Scanner scanner = new Scanner(new File("scanner_example.txt"))) {
            // Set custom delimiter
            scanner.useDelimiter("\\s+");  // One or more whitespace characters

            System.out.println("\nTokens with custom delimiter:");
            while (scanner.hasNext()) {
                System.out.println("Token: " + scanner.next());
            }
        } catch (IOException e) {
            System.out.println("Error using Scanner with delimiters: " + e.getMessage());
        }
    }

    // Demonstrate PrintWriter for formatted output
    private static void demonstratePrintWriter() {
        System.out.println("\nPrintWriter for Formatted Output:");

        try (PrintWriter writer = new PrintWriter("printwriter_example.txt")) {
            // Basic printing
            writer.println("Hello, PrintWriter!");
            writer.print("This is on the same line. ");
            writer.println("This is on the same line too.");

            // Formatted printing
            writer.printf("Formatted number: %d%n", 42);
            writer.printf("Formatted float: %.2f%n", 3.14159);
            writer.printf("Formatted string: %s%n", "Hello");
            writer.printf("Multiple values: %d, %s, %.1f%n", 10, "test", 5.5);

            // Check for errors
            boolean hasError = writer.checkError();
            System.out.println("PrintWriter has error: " + hasError);

            System.out.println("Formatted data written");
        } catch (IOException e) {
            System.out.println("Error using PrintWriter: " + e.getMessage());
        }

        // Read the formatted output
        try (BufferedReader reader = new BufferedReader(new FileReader("printwriter_example.txt"))) {
            String line;
            System.out.println("\nFormatted output:");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading formatted output: " + e.getMessage());
        }
    }

    // Demonstrate try-with-resources for automatic resource management
    private static void demonstrateTryWithResources() {
        System.out.println("\nTry-with-resources for Automatic Resource Management:");

        // Multiple resources in try-with-resources
        try (
            FileInputStream input = new FileInputStream("text_example.txt");
            FileOutputStream output = new FileOutputStream("copy_example.txt")
        ) {
            byte[] buffer = new byte[1024];
            int bytesRead;

            while ((bytesRead = input.read(buffer)) != -1) {
                output.write(buffer, 0, bytesRead);
            }

            System.out.println("File copied using try-with-resources");
        } catch (IOException e) {
            System.out.println("Error copying file: " + e.getMessage());
        }
        // Resources are automatically closed here, even if an exception occurs

        // Custom AutoCloseable resource
        try (CustomResource resource = new CustomResource("MyResource")) {
            resource.doSomething();
        } catch (Exception e) {
            System.out.println("Error using custom resource: " + e.getMessage());
        }
    }

    // Custom AutoCloseable class for try-with-resources
    static class CustomResource implements AutoCloseable {
        private final String name;

        public CustomResource(String name) {
            this.name = name;
            System.out.println("CustomResource " + name + " created");
        }

        public void doSomething() {
            System.out.println("CustomResource " + name + " doing something");
        }

        @Override
        public void close() throws Exception {
            System.out.println("CustomResource " + name + " closed");
        }
    }
}