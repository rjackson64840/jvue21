package org.hawksoft.jvue21.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDateTime;

/**
 * Represents a user note for a Java 21 exam objective.
 */
public class Note {
    private long id;
    private long objectiveId;
    private String content;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    public Note() {
        // Jackson deserialization
    }
    
    public Note(long id, long objectiveId, String content, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.objectiveId = objectiveId;
        this.content = content;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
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
    public String getContent() {
        return content;
    }
    
    @JsonProperty
    public void setContent(String content) {
        this.content = content;
    }
    
    @JsonProperty
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    @JsonProperty
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    @JsonProperty
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    @JsonProperty
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}