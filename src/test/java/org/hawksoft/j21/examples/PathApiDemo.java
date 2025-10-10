// Topic C: NIO.2 Path API

package org.hawksoft.j21.examples;

import java.io.*;
import java.net.URI;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.util.*;
import java.util.stream.Stream;

public class PathApiDemo {
    public static void main(String[] args) {
        // Creating and manipulating Path objects
        demonstratePathCreation();

        // Path information and operations
        demonstratePathOperations();

        // File operations with Files class
        demonstrateFilesOperations();

        // File attributes
        demonstrateFileAttributes();

        // Directory operations
        demonstrateDirectoryOperations();

        // File watching
        demonstrateFileWatching();

        // Walking file trees
        demonstrateFileTreeWalking();

        // File visiting
        demonstrateFileVisiting();
    }

    // Demonstrate creating Path objects
    private static void demonstratePathCreation() {
        System.out.println("\nCreating Path Objects:");

        // Create Path using Paths.get (pre-Java 11)
        Path path1 = Paths.get("example.txt");
        System.out.println("Path from string: " + path1);

        // Create Path using Path.of (Java 11+)
        Path path2 = Path.of("folder", "subfolder", "file.txt");
        System.out.println("Path from multiple strings: " + path2);

        // Create Path from URI
        try {
            Path path3 = Paths.get(new URI("file:///C:/temp/example.txt"));
            System.out.println("Path from URI: " + path3);
        } catch (Exception e) {
            System.out.println("Error creating path from URI: " + e.getMessage());
        }

        // Create Path from FileSystem
        Path path4 = FileSystems.getDefault().getPath("config", "settings.json");
        System.out.println("Path from FileSystem: " + path4);

        // Current directory
        Path currentDir = Paths.get(".");
        System.out.println("Current directory: " + currentDir);
        try {
            System.out.println("Current directory (absolute): " + currentDir.toAbsolutePath().normalize());
        } catch (Exception e) {
            System.out.println("Error getting absolute path: " + e.getMessage());
        }

        // Home directory
        Path homeDir = Paths.get(System.getProperty("user.home"));
        System.out.println("Home directory: " + homeDir);
    }

    // Demonstrate Path information and operations
    private static void demonstratePathOperations() {
        System.out.println("\nPath Information and Operations:");

        Path path = Paths.get("/home/user/documents/file.txt");

        // Path information
        System.out.println("Path: " + path);
        System.out.println("File name: " + path.getFileName());
        System.out.println("Parent: " + path.getParent());
        System.out.println("Root: " + path.getRoot());

        // Path components
        System.out.println("\nPath components:");
        for (int i = 0; i < path.getNameCount(); i++) {
            System.out.println("Component " + i + ": " + path.getName(i));
        }

        // Subpath
        System.out.println("\nSubpath (1,3): " + path.subpath(1, 3));

        // Path operations
        Path otherPath = Paths.get("/home/user/pictures");

        // Resolve - combines paths
        Path resolvedPath = otherPath.resolve("vacation/photo.jpg");
        System.out.println("\nResolved path: " + resolvedPath);

        // ResolveSibling - resolves against parent path
        Path siblingPath = path.resolveSibling("another-file.txt");
        System.out.println("Sibling path: " + siblingPath);

        // Relativize - creates relative path between two paths
        try {
            Path relativePath = otherPath.relativize(resolvedPath);
            System.out.println("Relative path: " + relativePath);
        } catch (Exception e) {
            System.out.println("Error relativizing path: " + e.getMessage());
        }

        // Normalize - removes redundancies
        Path redundantPath = Paths.get("/home/./user/../user/documents/../documents/file.txt");
        System.out.println("\nRedundant path: " + redundantPath);
        System.out.println("Normalized path: " + redundantPath.normalize());

        // toAbsolutePath - converts to absolute path
        Path relativePath = Paths.get("relative/path");
        System.out.println("\nRelative path: " + relativePath);
        System.out.println("Absolute path: " + relativePath.toAbsolutePath());

        // toRealPath - resolves symbolic links and returns canonical path
        try {
            Path realPath = relativePath.toRealPath();
            System.out.println("Real path: " + realPath);
        } catch (IOException e) {
            System.out.println("Error getting real path: " + e.getMessage());
        }
    }

    // Demonstrate Files class operations
    private static void demonstrateFilesOperations() {
        System.out.println("\nFiles Class Operations:");

        Path file = Paths.get("example.txt");
        Path copy = Paths.get("example-copy.txt");
        Path move = Paths.get("example-moved.txt");

        // Create a file
        try {
            Files.writeString(file, "Hello, NIO.2!");
            System.out.println("File created: " + file);
        } catch (IOException e) {
            System.out.println("Error creating file: " + e.getMessage());
        }

        // Check if file exists
        boolean exists = Files.exists(file);
        System.out.println("File exists: " + exists);

        // Read file content
        try {
            String content = Files.readString(file);
            System.out.println("File content: " + content);
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        // Copy file
        try {
            Files.copy(file, copy, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("File copied to: " + copy);
        } catch (IOException e) {
            System.out.println("Error copying file: " + e.getMessage());
        }

        // Move/rename file
        try {
            Files.move(copy, move, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("File moved to: " + move);
        } catch (IOException e) {
            System.out.println("Error moving file: " + e.getMessage());
        }

        // Delete file
        try {
            Files.delete(move);
            System.out.println("File deleted: " + move);
        } catch (IOException e) {
            System.out.println("Error deleting file: " + e.getMessage());
        }

        // Delete if exists
        try {
            boolean deleted = Files.deleteIfExists(file);
            System.out.println("File deleted: " + deleted);
        } catch (IOException e) {
            System.out.println("Error deleting file: " + e.getMessage());
        }

        // Create temporary file
        try {
            Path tempFile = Files.createTempFile("prefix-", "-suffix");
            System.out.println("Temporary file created: " + tempFile);
            Files.deleteIfExists(tempFile);
        } catch (IOException e) {
            System.out.println("Error with temporary file: " + e.getMessage());
        }

        // Create temporary directory
        try {
            Path tempDir = Files.createTempDirectory("tempdir-");
            System.out.println("Temporary directory created: " + tempDir);
            Files.deleteIfExists(tempDir);
        } catch (IOException e) {
            System.out.println("Error with temporary directory: " + e.getMessage());
        }
    }

    // Demonstrate file attributes
    private static void demonstrateFileAttributes() {
        System.out.println("\nFile Attributes:");

        Path file = Paths.get("attributes-example.txt");

        // Create a file for testing
        try {
            Files.writeString(file, "Testing file attributes");
        } catch (IOException e) {
            System.out.println("Error creating file: " + e.getMessage());
        }

        // Basic file attributes
        try {
            System.out.println("\nBasic attributes:");
            BasicFileAttributes attrs = Files.readAttributes(file, BasicFileAttributes.class);
            System.out.println("Creation time: " + attrs.creationTime());
            System.out.println("Last access time: " + attrs.lastAccessTime());
            System.out.println("Last modified time: " + attrs.lastModifiedTime());
            System.out.println("Is directory: " + attrs.isDirectory());
            System.out.println("Is regular file: " + attrs.isRegularFile());
            System.out.println("Is symbolic link: " + attrs.isSymbolicLink());
            System.out.println("Size: " + attrs.size() + " bytes");
        } catch (IOException e) {
            System.out.println("Error reading attributes: " + e.getMessage());
        }

        // DOS file attributes (Windows)
        try {
            if (System.getProperty("os.name").toLowerCase().contains("windows")) {
                System.out.println("\nDOS attributes:");
                DosFileAttributes dosAttrs = Files.readAttributes(file, DosFileAttributes.class);
                System.out.println("Is archive: " + dosAttrs.isArchive());
                System.out.println("Is hidden: " + dosAttrs.isHidden());
                System.out.println("Is read-only: " + dosAttrs.isReadOnly());
                System.out.println("Is system file: " + dosAttrs.isSystem());

                // Set DOS attributes
                Files.setAttribute(file, "dos:hidden", true);
                Files.setAttribute(file, "dos:readonly", true);

                // Read updated attributes
                dosAttrs = Files.readAttributes(file, DosFileAttributes.class);
                System.out.println("\nUpdated DOS attributes:");
                System.out.println("Is hidden: " + dosAttrs.isHidden());
                System.out.println("Is read-only: " + dosAttrs.isReadOnly());

                // Reset attributes for cleanup
                Files.setAttribute(file, "dos:hidden", false);
                Files.setAttribute(file, "dos:readonly", false);
            }
        } catch (IOException | UnsupportedOperationException e) {
            System.out.println("Error with DOS attributes: " + e.getMessage());
        }

        // POSIX file attributes (Unix/Linux)
        try {
            if (!System.getProperty("os.name").toLowerCase().contains("windows")) {
                System.out.println("\nPOSIX attributes:");
                PosixFileAttributes posixAttrs = Files.readAttributes(file, PosixFileAttributes.class);
                System.out.println("Owner: " + posixAttrs.owner().getName());
                System.out.println("Group: " + posixAttrs.group().getName());
                System.out.println("Permissions: " + posixAttrs.permissions());

                // Set POSIX permissions
                Set<PosixFilePermission> perms = EnumSet.of(
                    PosixFilePermission.OWNER_READ,
                    PosixFilePermission.OWNER_WRITE,
                    PosixFilePermission.GROUP_READ
                );
                Files.setPosixFilePermissions(file, perms);

                // Read updated permissions
                posixAttrs = Files.readAttributes(file, PosixFileAttributes.class);
                System.out.println("\nUpdated POSIX permissions: " + posixAttrs.permissions());
            }
        } catch (IOException | UnsupportedOperationException e) {
            System.out.println("Error with POSIX attributes: " + e.getMessage());
        }

        // File owner
        try {
            UserPrincipal owner = Files.getOwner(file);
            System.out.println("\nFile owner: " + owner.getName());
        } catch (IOException e) {
            System.out.println("Error getting file owner: " + e.getMessage());
        }

        // Last modified time
        try {
            FileTime lastModified = Files.getLastModifiedTime(file);
            System.out.println("Last modified time: " + lastModified);

            // Set last modified time
            FileTime newTime = FileTime.fromMillis(System.currentTimeMillis() - 86400000); // Yesterday
            Files.setLastModifiedTime(file, newTime);

            // Read updated time
            lastModified = Files.getLastModifiedTime(file);
            System.out.println("Updated last modified time: " + lastModified);
        } catch (IOException e) {
            System.out.println("Error with last modified time: " + e.getMessage());
        }

        // File size
        try {
            long size = Files.size(file);
            System.out.println("File size: " + size + " bytes");
        } catch (IOException e) {
            System.out.println("Error getting file size: " + e.getMessage());
        }

        // Clean up
        try {
            Files.deleteIfExists(file);
        } catch (IOException e) {
            System.out.println("Error deleting file: " + e.getMessage());
        }
    }

    // Demonstrate directory operations
    private static void demonstrateDirectoryOperations() {
        System.out.println("\nDirectory Operations:");

        Path dir = Paths.get("example-dir");
        Path subdir = dir.resolve("subdir");
        Path file1 = dir.resolve("file1.txt");
        Path file2 = dir.resolve("file2.txt");
        Path subdirFile = subdir.resolve("subfile.txt");

        // Create directory structure
        try {
            Files.createDirectories(subdir);
            Files.writeString(file1, "File 1 content");
            Files.writeString(file2, "File 2 content");
            Files.writeString(subdirFile, "Subdir file content");

            System.out.println("Directory structure created");
        } catch (IOException e) {
            System.out.println("Error creating directory structure: " + e.getMessage());
        }

        // List directory contents
        try {
            System.out.println("\nDirectory contents:");
            try (DirectoryStream<Path> stream = Files.newDirectoryStream(dir)) {
                for (Path entry : stream) {
                    System.out.println(entry.getFileName() + 
                                      (Files.isDirectory(entry) ? " (dir)" : " (file)"));
                }
            }
        } catch (IOException e) {
            System.out.println("Error listing directory: " + e.getMessage());
        }

        // Filtered directory stream
        try {
            System.out.println("\nFiltered directory contents (only .txt files):");
            try (DirectoryStream<Path> stream = Files.newDirectoryStream(dir, "*.txt")) {
                for (Path entry : stream) {
                    System.out.println(entry.getFileName());
                }
            }
        } catch (IOException e) {
            System.out.println("Error with filtered directory stream: " + e.getMessage());
        }

        // Custom filter
        try {
            System.out.println("\nCustom filtered directory contents (files > 10 bytes):");
            DirectoryStream.Filter<Path> filter = entry -> 
                !Files.isDirectory(entry) && Files.size(entry) > 10;

            try (DirectoryStream<Path> stream = Files.newDirectoryStream(dir, filter)) {
                for (Path entry : stream) {
                    System.out.println(entry.getFileName() + " (" + Files.size(entry) + " bytes)");
                }
            }
        } catch (IOException e) {
            System.out.println("Error with custom filtered directory stream: " + e.getMessage());
        }

        // Clean up
        try {
            Files.deleteIfExists(subdirFile);
            Files.deleteIfExists(subdir);
            Files.deleteIfExists(file1);
            Files.deleteIfExists(file2);
            Files.deleteIfExists(dir);

            System.out.println("\nDirectory structure cleaned up");
        } catch (IOException e) {
            System.out.println("Error cleaning up: " + e.getMessage());
        }
    }

    // Demonstrate file watching
    private static void demonstrateFileWatching() {
        System.out.println("\nFile Watching (WatchService):");

        // This is a simplified example since WatchService typically runs in a separate thread

        Path dir = Paths.get("watch-dir");

        try {
            // Create directory to watch
            Files.createDirectories(dir);

            // Create WatchService
            WatchService watchService = FileSystems.getDefault().newWatchService();

            // Register directory with WatchService
            dir.register(watchService, 
                StandardWatchEventKinds.ENTRY_CREATE,
                StandardWatchEventKinds.ENTRY_MODIFY,
                StandardWatchEventKinds.ENTRY_DELETE);

            System.out.println("WatchService registered for directory: " + dir);

            // Create a file to trigger events
            Path testFile = dir.resolve("test-file.txt");
            Files.writeString(testFile, "Initial content");

            // Modify the file
            Files.writeString(testFile, "Modified content");

            // Delete the file
            Files.delete(testFile);

            // Poll for events (non-blocking)
            WatchKey key = watchService.poll();
            if (key != null) {
                for (WatchEvent<?> event : key.pollEvents()) {
                    WatchEvent.Kind<?> kind = event.kind();

                    // Skip OVERFLOW events
                    if (kind == StandardWatchEventKinds.OVERFLOW) {
                        continue;
                    }

                    // Get the filename for the event
                    @SuppressWarnings("unchecked")
                    WatchEvent<Path> pathEvent = (WatchEvent<Path>) event;
                    Path filename = pathEvent.context();

                    System.out.println("Event: " + kind.name() + " for " + filename);
                }

                // Reset the key
                boolean valid = key.reset();
                if (!valid) {
                    System.out.println("Watch key no longer valid");
                }
            } else {
                System.out.println("No events detected (polling is non-blocking)");
            }

            // Close the WatchService
            watchService.close();

            // Clean up
            Files.deleteIfExists(dir);

            System.out.println("\nFile watching demonstration completed");
            System.out.println("Note: In a real application, WatchService would run in a separate thread");
            System.out.println("and use take() or poll(timeout) to wait for events");
        } catch (IOException e) {
            System.out.println("Error with file watching: " + e.getMessage());
        }
    }

    // Demonstrate walking file trees
    private static void demonstrateFileTreeWalking() {
        System.out.println("\nWalking File Trees:");

        Path dir = Paths.get("walk-dir");

        try {
            // Create directory structure
            Files.createDirectories(dir.resolve("subdir1/subsubdir"));
            Files.createDirectories(dir.resolve("subdir2"));

            Files.writeString(dir.resolve("file1.txt"), "File 1");
            Files.writeString(dir.resolve("file2.log"), "File 2");
            Files.writeString(dir.resolve("subdir1/file3.txt"), "File 3");
            Files.writeString(dir.resolve("subdir1/subsubdir/file4.txt"), "File 4");
            Files.writeString(dir.resolve("subdir2/file5.log"), "File 5");

            System.out.println("Directory structure created for walking");

            // Walk file tree with Files.walk
            System.out.println("\nWalking with Files.walk:");
            try (Stream<Path> paths = Files.walk(dir)) {
                paths.forEach(path -> {
                    String type = " (unknown)";
                    try {
                        if (Files.isDirectory(path)) {
                            type = " (dir)";
                        } else {
                            type = " (file)";
                        }
                    } catch (Exception e) {
                        type = " (error: " + e.getMessage() + ")";
                    }
                    System.out.println(path + type);
                });
            }

            // Walk with maximum depth
            System.out.println("\nWalking with maximum depth of 1:");
            try (Stream<Path> paths = Files.walk(dir, 1)) {
                paths.forEach(System.out::println);
            }

            // Walk and filter
            System.out.println("\nWalking and filtering for .txt files:");
            try (Stream<Path> paths = Files.walk(dir)) {
                paths.filter(path -> path.toString().endsWith(".txt"))
                     .forEach(System.out::println);
            }

            // Find files
            System.out.println("\nFinding .log files:");
            try (Stream<Path> paths = Files.find(dir, Integer.MAX_VALUE, 
                    (path, attrs) -> path.toString().endsWith(".log") && attrs.isRegularFile())) {
                paths.forEach(System.out::println);
            }

            // Clean up
            Files.walk(dir)
                 .sorted(Comparator.reverseOrder())
                 .forEach(path -> {
                     try {
                         Files.delete(path);
                     } catch (IOException e) {
                         System.out.println("Error deleting path: " + e.getMessage());
                     }
                 });

            System.out.println("\nDirectory structure cleaned up");
        } catch (IOException e) {
            System.out.println("Error with file tree walking: " + e.getMessage());
        }
    }

    // Demonstrate file visiting
    private static void demonstrateFileVisiting() {
        System.out.println("\nFile Visiting with FileVisitor:");

        Path dir = Paths.get("visit-dir");

        try {
            // Create directory structure
            Files.createDirectories(dir.resolve("subdir1/subsubdir"));
            Files.createDirectories(dir.resolve("subdir2"));

            Files.writeString(dir.resolve("file1.txt"), "File 1");
            Files.writeString(dir.resolve("file2.log"), "File 2");
            Files.writeString(dir.resolve("subdir1/file3.txt"), "File 3");
            Files.writeString(dir.resolve("subdir1/subsubdir/file4.txt"), "File 4");
            Files.writeString(dir.resolve("subdir2/file5.log"), "File 5");

            System.out.println("Directory structure created for visiting");

            // Create a custom FileVisitor
            FileVisitor<Path> visitor = new CustomFileVisitor();

            // Walk the file tree with the visitor
            Files.walkFileTree(dir, visitor);

            // Clean up
            Files.walkFileTree(dir, new SimpleFileVisitor<Path>() {
                @Override
                public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
                    Files.delete(file);
                    return FileVisitResult.CONTINUE;
                }

                @Override
                public FileVisitResult postVisitDirectory(Path dir, IOException exc) throws IOException {
                    Files.delete(dir);
                    return FileVisitResult.CONTINUE;
                }
            });

            System.out.println("\nDirectory structure cleaned up");
        } catch (IOException e) {
            System.out.println("Error with file visiting: " + e.getMessage());
        }
    }

    // Custom FileVisitor implementation
    static class CustomFileVisitor extends SimpleFileVisitor<Path> {
        private int level = 0;

        @Override
        public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs) throws IOException {
            System.out.println(indent() + "Directory: " + dir.getFileName());
            level++;
            return FileVisitResult.CONTINUE;
        }

        @Override
        public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
            System.out.println(indent() + "File: " + file.getFileName() + 
                              " (" + attrs.size() + " bytes)");

            // Skip .log files
            if (file.toString().endsWith(".log")) {
                System.out.println(indent() + "Skipping .log file");
                return FileVisitResult.SKIP_SIBLINGS;
            }

            return FileVisitResult.CONTINUE;
        }

        @Override
        public FileVisitResult visitFileFailed(Path file, IOException exc) throws IOException {
            System.out.println(indent() + "Failed to visit: " + file.getFileName());
            return FileVisitResult.CONTINUE;
        }

        @Override
        public FileVisitResult postVisitDirectory(Path dir, IOException exc) throws IOException {
            level--;
            if (exc != null) {
                System.out.println(indent() + "Error in directory: " + dir.getFileName() + 
                                  " - " + exc.getMessage());
            }
            return FileVisitResult.CONTINUE;
        }

        private String indent() {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < level; i++) {
                sb.append("  ");
            }
            return sb.toString();
        }
    }
}
