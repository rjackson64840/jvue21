package org.hawksoft.jvue21.db;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.sql.DataSource;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * Manages database migrations by executing SQL scripts in the db/migration directory.
 * Scripts are executed in version order (V1, V2, etc.).
 */
public class DatabaseMigrationManager {
    private static final Logger LOGGER = LoggerFactory.getLogger(DatabaseMigrationManager.class);
    private static final String MIGRATION_PATH = "db/migration";
    private static final Pattern MIGRATION_FILE_PATTERN = Pattern.compile("V(\\d+)__.*\\.sql");

    private final DataSource dataSource;

    public DatabaseMigrationManager(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    /**
     * Executes all migration scripts in the db/migration directory.
     * Scripts are executed in version order.
     */
    public void migrateDatabase() {
        LOGGER.info("Starting database migration...");
        
        try {
            List<String> migrationFiles = getMigrationFiles();
            
            if (migrationFiles.isEmpty()) {
                LOGGER.warn("No migration files found in {}", MIGRATION_PATH);
                return;
            }
            
            LOGGER.info("Found {} migration files", migrationFiles.size());
            
            for (String migrationFile : migrationFiles) {
                executeMigrationScript(migrationFile);
            }
            
            LOGGER.info("Database migration completed successfully");
        } catch (Exception e) {
            LOGGER.error("Database migration failed", e);
            throw new RuntimeException("Database migration failed", e);
        }
    }

    /**
     * Gets a list of migration files sorted by version number.
     */
    private List<String> getMigrationFiles() throws IOException {
        List<String> migrationFiles = new ArrayList<>();
        
        // Get the classloader to access resources
        ClassLoader classLoader = getClass().getClassLoader();
        
        // List all files in the migration directory
        try (InputStream in = classLoader.getResourceAsStream(MIGRATION_PATH)) {
            if (in == null) {
                LOGGER.warn("Migration directory not found: {}", MIGRATION_PATH);
                return migrationFiles;
            }
            
            // Read the directory listing
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(in))) {
                migrationFiles = reader.lines()
                    .filter(file -> MIGRATION_FILE_PATTERN.matcher(file).matches())
                    .collect(Collectors.toList());
            }
        }
        
        // Sort files by version number
        migrationFiles.sort(Comparator.comparingInt(this::extractVersionNumber));
        
        return migrationFiles;
    }

    /**
     * Extracts the version number from a migration filename.
     */
    private int extractVersionNumber(String filename) {
        Matcher matcher = MIGRATION_FILE_PATTERN.matcher(filename);
        if (matcher.find()) {
            return Integer.parseInt(matcher.group(1));
        }
        return 0;
    }

    /**
     * Executes a single migration script.
     */
    private void executeMigrationScript(String migrationFile) {
        LOGGER.info("Executing migration script: {}", migrationFile);
        
        String scriptContent = readMigrationScript(migrationFile);
        
        try (Connection connection = dataSource.getConnection();
             Statement statement = connection.createStatement()) {
            
            // Execute the script
            statement.execute(scriptContent);
            
            LOGGER.info("Migration script executed successfully: {}", migrationFile);
        } catch (SQLException e) {
            LOGGER.error("Error executing migration script: {}", migrationFile, e);
            throw new RuntimeException("Error executing migration script: " + migrationFile, e);
        }
    }

    /**
     * Reads the content of a migration script.
     */
    private String readMigrationScript(String migrationFile) {
        ClassLoader classLoader = getClass().getClassLoader();
        String resourcePath = MIGRATION_PATH + "/" + migrationFile;
        
        try (InputStream in = classLoader.getResourceAsStream(resourcePath)) {
            if (in == null) {
                throw new RuntimeException("Migration script not found: " + resourcePath);
            }
            
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8))) {
                return reader.lines().collect(Collectors.joining("\n"));
            }
        } catch (IOException e) {
            LOGGER.error("Error reading migration script: {}", resourcePath, e);
            throw new RuntimeException("Error reading migration script: " + resourcePath, e);
        }
    }
}