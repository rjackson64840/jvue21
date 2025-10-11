package org.hawksoft.jvue21;

import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import io.dropwizard.Application;
import io.dropwizard.assets.AssetsBundle;
import io.dropwizard.setup.Bootstrap;
import io.dropwizard.setup.Environment;
import io.dropwizard.views.ViewBundle;
import org.eclipse.jetty.rewrite.handler.RewriteHandler;
import org.eclipse.jetty.rewrite.handler.RewriteRegexRule;
import org.eclipse.jetty.server.Handler;
import org.flywaydb.core.Flyway;
import org.flywaydb.core.api.configuration.FluentConfiguration;
import org.hawksoft.jvue21.config.Jvue21Configuration;
import org.hawksoft.jvue21.health.DatabaseHealthCheck;
import org.hawksoft.jvue21.resources.HomeResource;
import org.hawksoft.jvue21.resources.ObjectiveResource;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Main application class for the Java 21 Exam Objectives application.
 * This Dropwizard application provides a Vue.js UI for viewing and editing
 * Java 21 exam objectives with example code and notes.
 */
public class Jvue21Application extends Application<Jvue21Configuration> {

    public static void main(String[] args) throws Exception {
        new Jvue21Application().run(args);
    }

    @Override
    public String getName() {
        return "jvue21";
    }

    @Override
    public void initialize(Bootstrap<Jvue21Configuration> bootstrap) {
        // Add bundles
        // Serve static assets from /assets/ to the root path
        bootstrap.addBundle(new AssetsBundle("/assets/", "/", "index.html"));
        bootstrap.addBundle(new ViewBundle<>());
    }

    @Override
    public void run(Jvue21Configuration configuration, Environment environment) {
        // Create DataSource
        javax.sql.DataSource dataSource = configuration.getDataSourceFactory().build();

        // Run database migrations using Flyway
        migrateWithFlyway(dataSource);

        // Register health checks
        final DatabaseHealthCheck healthCheck = new DatabaseHealthCheck(configuration.getDataSourceFactory());
        environment.healthChecks().register("database", healthCheck);

        // Configure Jackson for consistent date formatting
        environment.getObjectMapper().registerModule(new JavaTimeModule());
        environment.getObjectMapper().configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false);
        // ISO-8601 is the default format when WRITE_DATES_AS_TIMESTAMPS is false

        // Set Jersey to use /api/* path to avoid conflict with AssetsBundle
        environment.jersey().setUrlPattern("/api/*");

        // Register resources
        environment.jersey().register(new HomeResource());
        environment.jersey().register(new ObjectiveResource(configuration.getDataSourceFactory()));

        // SPA fallback: forward non-API, non-file paths to /index.html
        var rewrite = getRewriteHandler(environment);

        environment.getApplicationContext().setHandler(rewrite);
    }

    private static RewriteHandler getRewriteHandler(Environment environment) {
        Handler current = environment.getApplicationContext().getHandler();

        var rewrite = new RewriteHandler();
        rewrite.setHandler(current);

        // If path does NOT start with /api, /assets, /admin
        // AND does NOT look like a file (has a dot),
        // rewrite to /index.html so Vue Router (history mode) can take over.
        var spaRule = new RewriteRegexRule();
        spaRule.setRegex("^/(?!api/)(?!assets/)(?!admin/)(?!favicon\\.ico$)(?!.*\\.[A-Za-z0-9]+$).*$");
        spaRule.setReplacement("/index.html");

        rewrite.addRule(spaRule);
        return rewrite;
    }

    /**
     * Migrates the database using Flyway with configuration from flyway.config file.
     *
     * @param dataSource the DataSource to use for migrations
     */
    private void migrateWithFlyway(javax.sql.DataSource dataSource) {
        try {
            // Load Flyway configuration from flyway.config file
            Properties flywayProps = new Properties();
            File configFile = new File("flyway.config");

            if (!configFile.exists()) {
                throw new RuntimeException("Flyway configuration file not found: " + configFile.getAbsolutePath());
            }

            try (FileInputStream fis = new FileInputStream(configFile)) {
                flywayProps.load(fis);
            }

            // Handle password from environment variable
            String password = System.getenv("JVUE21_DB_PASSWORD");
            if (password != null && !password.isEmpty()) {
                flywayProps.setProperty("flyway.password", password);
            }

            // Create Flyway instance with configuration
            FluentConfiguration flywayConfig = Flyway.configure()
                .configuration(flywayProps)
                .dataSource(dataSource)
                // Configure placeholders to avoid conflicts with Java MessageFormat patterns
                .placeholderPrefix("$flyway{")
                .placeholderSuffix("}");

            // Execute migrations
            Flyway flyway = flywayConfig.load();
            flyway.migrate();
        } catch (IOException e) {
            throw new RuntimeException("Error loading Flyway configuration", e);
        }
    }
}
