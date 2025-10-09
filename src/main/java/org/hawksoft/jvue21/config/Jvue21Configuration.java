package org.hawksoft.jvue21.config;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.dropwizard.Configuration;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

/**
 * Configuration class for the Jvue21 application.
 * Contains configuration for database connections and other application settings.
 */
public class Jvue21Configuration extends Configuration {

    @Valid
    @NotNull
    private DatabaseConfiguration database = new DatabaseConfiguration();

    @JsonProperty("database")
    public DatabaseConfiguration getDataSourceFactory() {
        return database;
    }

    @JsonProperty("database")
    public void setDataSourceFactory(DatabaseConfiguration database) {
        this.database = database;
    }
}
