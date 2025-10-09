package org.hawksoft.jvue21.config;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import javax.validation.constraints.NotEmpty;
import java.time.Duration;

/**
 * Configuration class for database settings.
 * This is a custom implementation to replace the Dropwizard DataSourceFactory.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class DatabaseConfiguration {

    @NotEmpty
    private String driverClass;

    @NotEmpty
    private String url;

    @NotEmpty
    private String user;

    private String password = "";

    private Duration maxWaitForConnection = Duration.ofSeconds(1);

    private String validationQuery = "SELECT 1";

    private Duration validationQueryTimeout = Duration.ofSeconds(3);

    private int minSize = 8;

    private int maxSize = 32;

    private boolean checkConnectionWhileIdle = false;

    private Duration evictionInterval = Duration.ofSeconds(10);

    private Duration minIdleTime = Duration.ofMinutes(1);

    @JsonProperty
    public String getDriverClass() {
        return driverClass;
    }

    @JsonProperty
    public void setDriverClass(String driverClass) {
        this.driverClass = driverClass;
    }

    @JsonProperty
    public String getUrl() {
        return url;
    }

    @JsonProperty
    public void setUrl(String url) {
        this.url = url;
    }

    @JsonProperty
    public String getUser() {
        return user;
    }

    @JsonProperty
    public void setUser(String user) {
        this.user = user;
    }

    @JsonProperty
    public String getPassword() {
        // Check for environment variable first, fall back to configured password
        String envPassword = System.getenv("JVUE21_DB_PASSWORD");
        String result = envPassword != null ? envPassword : password;

        // PostgreSQL with SCRAM authentication requires a non-empty password
        if (result.isEmpty() && driverClass.equals("org.postgresql.Driver")) {
            throw new IllegalStateException(
                "PostgreSQL password cannot be empty. Please set the JVUE21_DB_PASSWORD environment variable or provide a password in the configuration.");
        }

        return result;
    }

    @JsonProperty
    public void setPassword(String password) {
        this.password = password;
    }

    @JsonProperty
    public Duration getMaxWaitForConnection() {
        return maxWaitForConnection;
    }

    @JsonProperty
    public void setMaxWaitForConnection(Duration maxWaitForConnection) {
        this.maxWaitForConnection = maxWaitForConnection;
    }

    @JsonProperty
    public String getValidationQuery() {
        return validationQuery;
    }

    @JsonProperty
    public void setValidationQuery(String validationQuery) {
        this.validationQuery = validationQuery;
    }

    @JsonProperty
    public Duration getValidationQueryTimeout() {
        return validationQueryTimeout;
    }

    @JsonProperty
    public void setValidationQueryTimeout(Duration validationQueryTimeout) {
        this.validationQueryTimeout = validationQueryTimeout;
    }

    @JsonProperty
    public int getMinSize() {
        return minSize;
    }

    @JsonProperty
    public void setMinSize(int minSize) {
        this.minSize = minSize;
    }

    @JsonProperty
    public int getMaxSize() {
        return maxSize;
    }

    @JsonProperty
    public void setMaxSize(int maxSize) {
        this.maxSize = maxSize;
    }

    @JsonProperty
    public boolean isCheckConnectionWhileIdle() {
        return checkConnectionWhileIdle;
    }

    @JsonProperty
    public void setCheckConnectionWhileIdle(boolean checkConnectionWhileIdle) {
        this.checkConnectionWhileIdle = checkConnectionWhileIdle;
    }

    @JsonProperty
    public Duration getEvictionInterval() {
        return evictionInterval;
    }

    @JsonProperty
    public void setEvictionInterval(Duration evictionInterval) {
        this.evictionInterval = evictionInterval;
    }

    @JsonProperty
    public Duration getMinIdleTime() {
        return minIdleTime;
    }

    @JsonProperty
    public void setMinIdleTime(Duration minIdleTime) {
        this.minIdleTime = minIdleTime;
    }

    /**
     * Creates a new DataSource based on the configuration.
     */
    public javax.sql.DataSource build() {
        com.zaxxer.hikari.HikariConfig config = new com.zaxxer.hikari.HikariConfig();
        config.setDriverClassName(driverClass);
        config.setJdbcUrl(url);
        config.setUsername(user);
        config.setPassword(getPassword());
        config.setMaximumPoolSize(maxSize);
        config.setMinimumIdle(minSize);
        config.setConnectionTimeout(maxWaitForConnection.toMillis());
        config.setValidationTimeout(validationQueryTimeout.toMillis());
        config.setConnectionTestQuery(validationQuery);
        config.setIdleTimeout(minIdleTime.toMillis());

        return new com.zaxxer.hikari.HikariDataSource(config);
    }
}
