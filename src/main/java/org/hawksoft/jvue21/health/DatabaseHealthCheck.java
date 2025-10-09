package org.hawksoft.jvue21.health;

import com.codahale.metrics.health.HealthCheck;
import org.hawksoft.jvue21.config.DatabaseConfiguration;

import java.sql.Connection;
import java.sql.Statement;

/**
 * Health check for the database connection.
 * Verifies that the application can connect to the database and execute a simple query.
 */
public class DatabaseHealthCheck extends HealthCheck {
    private final DatabaseConfiguration databaseConfiguration;

    public DatabaseHealthCheck(DatabaseConfiguration databaseConfiguration) {
        this.databaseConfiguration = databaseConfiguration;
    }

    @Override
    protected Result check() throws Exception {
        try (Connection connection = databaseConfiguration.build().getConnection();
             Statement statement = connection.createStatement()) {
            statement.execute("SELECT 1");
            return Result.healthy();
        } catch (Exception e) {
            return Result.unhealthy("Cannot connect to database: " + e.getMessage());
        }
    }
}
