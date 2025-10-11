package org.hawksoft.jvue21.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Represents a topic for a Java 21 exam objective.
 * Each objective can have multiple topics, each with its own example code.
 */
public class Topic {
    private long id;
    private long objectiveId;
    private String letter;
    private String name;
    private String exampleCode;
    private String exampleFile;

    public Topic() {
        // Jackson deserialization
    }

    public Topic(long id, long objectiveId, String letter, String name, String exampleCode, String exampleFile) {
        this.id = id;
        this.objectiveId = objectiveId;
        this.letter = letter;
        this.name = name;
        this.exampleCode = exampleCode;
        this.exampleFile = exampleFile;
    }

    // Constructor without exampleFile for backward compatibility
    public Topic(long id, long objectiveId, String letter, String name, String exampleCode) {
        this(id, objectiveId, letter, name, exampleCode, null);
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
    public long getObjectiveId() {
        return objectiveId;
    }

    @JsonProperty
    public void setObjectiveId(long objectiveId) {
        this.objectiveId = objectiveId;
    }

    @JsonProperty
    public String getLetter() {
        return letter;
    }

    @JsonProperty
    public void setLetter(String letter) {
        this.letter = letter;
    }

    @JsonProperty
    public String getName() {
        return name;
    }

    @JsonProperty
    public void setName(String name) {
        this.name = name;
    }

    @JsonProperty
    public String getExampleCode() {
        return exampleCode;
    }

    @JsonProperty
    public void setExampleCode(String exampleCode) {
        this.exampleCode = exampleCode;
    }

    @JsonProperty
    public String getExampleFile() {
        return exampleFile;
    }

    @JsonProperty
    public void setExampleFile(String exampleFile) {
        this.exampleFile = exampleFile;
    }
}
