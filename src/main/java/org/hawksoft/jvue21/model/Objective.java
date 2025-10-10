package org.hawksoft.jvue21.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Represents a Java 21 exam objective.
 */
public class Objective {
    private long id;
    private String title;
    private String description;

    public Objective() {
        // Jackson deserialization
    }

    public Objective(long id, String title, String description) {
        this.id = id;
        this.title = title;
        this.description = description;
    }

    @JsonProperty
    public long getId() {
        return id;
    }

    @JsonProperty
    public void setId(long id) {
        this.id = id;
    }

    @JsonProperty
    public String getTitle() {
        return title;
    }

    @JsonProperty
    public void setTitle(String title) {
        this.title = title;
    }

    @JsonProperty
    public String getDescription() {
        return description;
    }

    @JsonProperty
    public void setDescription(String description) {
        this.description = description;
    }
}
