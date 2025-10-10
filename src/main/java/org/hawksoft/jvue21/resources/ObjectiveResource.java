package org.hawksoft.jvue21.resources;

import org.hawksoft.jvue21.config.DatabaseConfiguration;
import org.hawksoft.jvue21.db.NoteDAO;
import org.hawksoft.jvue21.db.ObjectiveDAO;
import org.hawksoft.jvue21.db.TopicDAO;
import org.hawksoft.jvue21.model.Note;
import org.hawksoft.jvue21.model.Objective;
import org.hawksoft.jvue21.model.Topic;
import org.hawksoft.jvue21.service.CodeExampleService;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;
import java.util.Optional;

/**
 * Resource for handling objectives and notes.
 */
@Path("/")
@Produces(MediaType.APPLICATION_JSON)
public class ObjectiveResource {
    private final ObjectiveDAO objectiveDAO;
    private final NoteDAO noteDAO;
    private final TopicDAO topicDAO;
    private final CodeExampleService codeExampleService;

    public ObjectiveResource(DatabaseConfiguration databaseConfiguration) {
        // Use a single DataSource for all DAOs to avoid connection pool duplication
        javax.sql.DataSource dataSource = databaseConfiguration.build();
        this.objectiveDAO = new ObjectiveDAO(dataSource);
        this.noteDAO = new NoteDAO(dataSource);
        this.topicDAO = new TopicDAO(dataSource);
        this.codeExampleService = new CodeExampleService();
    }

    // Objective endpoints

    /**
     * Get all objectives.
     */
    @GET
    @Path("/objectives")
    public List<Objective> getObjectives() {
        return objectiveDAO.findAll();
    }

    /**
     * Get a specific objective by ID.
     */
    @GET
    @Path("/objectives/{id}")
    public Objective getObjective(@PathParam("id") long id) {
        return objectiveDAO.findById(id)
            .orElseThrow(() -> new WebApplicationException("Objective not found", Response.Status.NOT_FOUND));
    }

    /**
     * Create a new objective.
     */
    @POST
    @Path("/objectives")
    @Consumes(MediaType.APPLICATION_JSON)
    public Objective createObjective(@NotNull @Valid Objective objective) {
        return objectiveDAO.create(objective);
    }

    /**
     * Update an existing objective.
     */
    @PUT
    @Path("/objectives/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    public Objective updateObjective(@PathParam("id") long id, @NotNull @Valid Objective objective) {
        if (objective.getId() != id) {
            throw new WebApplicationException("ID in path must match ID in objective", Response.Status.BAD_REQUEST);
        }

        if (!objectiveDAO.findById(id).isPresent()) {
            throw new WebApplicationException("Objective not found", Response.Status.NOT_FOUND);
        }

        objectiveDAO.update(objective);
        return objective;
    }

    /**
     * Delete an objective.
     */
    @DELETE
    @Path("/objectives/{id}")
    public Response deleteObjective(@PathParam("id") long id) {
        if (!objectiveDAO.findById(id).isPresent()) {
            throw new WebApplicationException("Objective not found", Response.Status.NOT_FOUND);
        }

        // Delete all notes for this objective first
        noteDAO.deleteByObjectiveId(id);

        // Delete all topics for this objective
        topicDAO.deleteByObjectiveId(id);

        // Then delete the objective
        objectiveDAO.delete(id);

        return Response.noContent().build();
    }

    // Note endpoints

    /**
     * Get all notes for an objective.
     */
    @GET
    @Path("/objectives/{objectiveId}/notes")
    public List<Note> getNotes(@PathParam("objectiveId") long objectiveId) {
        if (!objectiveDAO.findById(objectiveId).isPresent()) {
            throw new WebApplicationException("Objective not found", Response.Status.NOT_FOUND);
        }

        return noteDAO.findByObjectiveId(objectiveId);
    }

    /**
     * Get a specific note by ID.
     */
    @GET
    @Path("/notes/{id}")
    public Note getNote(@PathParam("id") long id) {
        return noteDAO.findById(id)
            .orElseThrow(() -> new WebApplicationException("Note not found", Response.Status.NOT_FOUND));
    }

    /**
     * Create a new note for an objective.
     */
    @POST
    @Path("/objectives/{objectiveId}/notes")
    @Consumes(MediaType.APPLICATION_JSON)
    public Note createNote(@PathParam("objectiveId") long objectiveId, @NotNull @Valid Note note) {
        if (!objectiveDAO.findById(objectiveId).isPresent()) {
            throw new WebApplicationException("Objective not found", Response.Status.NOT_FOUND);
        }

        note.setObjectiveId(objectiveId);
        return noteDAO.create(note);
    }

    /**
     * Update an existing note.
     */
    @PUT
    @Path("/notes/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    public Note updateNote(@PathParam("id") long id, @NotNull @Valid Note note) {
        if (note.getId() != id) {
            throw new WebApplicationException("ID in path must match ID in note", Response.Status.BAD_REQUEST);
        }

        Optional<Note> existingNote = noteDAO.findById(id);
        if (!existingNote.isPresent()) {
            throw new WebApplicationException("Note not found", Response.Status.NOT_FOUND);
        }

        // Preserve the original objective ID, created time
        note.setObjectiveId(existingNote.get().getObjectiveId());
        note.setCreatedAt(existingNote.get().getCreatedAt());

        noteDAO.update(note);
        return note;
    }

    /**
     * Delete a note.
     */
    @DELETE
    @Path("/notes/{id}")
    public Response deleteNote(@PathParam("id") long id) {
        if (!noteDAO.findById(id).isPresent()) {
            throw new WebApplicationException("Note not found", Response.Status.NOT_FOUND);
        }

        noteDAO.delete(id);
        return Response.noContent().build();
    }

    // Topic endpoints

    /**
     * Get all topics for an objective.
     */
    @GET
    @Path("/objectives/{objectiveId}/topics")
    public List<Topic> getTopics(@PathParam("objectiveId") long objectiveId) {
        if (!objectiveDAO.findById(objectiveId).isPresent()) {
            throw new WebApplicationException("Objective not found", Response.Status.NOT_FOUND);
        }

        List<Topic> topics = topicDAO.findByObjectiveId(objectiveId);

        // Load code examples from files for all topics
        for (Topic topic : topics) {
            if (topic.getExampleFile() != null && !topic.getExampleFile().isEmpty()) {
                String code = codeExampleService.loadCodeExample(topic.getExampleFile());
                if (code != null) {
                    topic.setExampleCode(code);
                }
            }
        }

        return topics;
    }

    /**
     * Get a specific topic by ID.
     */
    @GET
    @Path("/topics/{id}")
    public Topic getTopic(@PathParam("id") long id) {
        Topic topic = topicDAO.findById(id)
            .orElseThrow(() -> new WebApplicationException("Topic not found", Response.Status.NOT_FOUND));

        // If the topic has an example file, load the code from the file
        if (topic.getExampleFile() != null && !topic.getExampleFile().isEmpty()) {
            String code = codeExampleService.loadCodeExample(topic.getExampleFile());
            if (code != null) {
                topic.setExampleCode(code);
            }
        }

        return topic;
    }

    /**
     * Create a new topic for an objective.
     */
    @POST
    @Path("/objectives/{objectiveId}/topics")
    @Consumes(MediaType.APPLICATION_JSON)
    public Topic createTopic(@PathParam("objectiveId") long objectiveId, @NotNull @Valid Topic topic) {
        if (!objectiveDAO.findById(objectiveId).isPresent()) {
            throw new WebApplicationException("Objective not found", Response.Status.NOT_FOUND);
        }

        topic.setObjectiveId(objectiveId);
        return topicDAO.create(topic);
    }

    /**
     * Update an existing topic.
     */
    @PUT
    @Path("/topics/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    public Topic updateTopic(@PathParam("id") long id, @NotNull @Valid Topic topic) {
        if (topic.getId() != id) {
            throw new WebApplicationException("ID in path must match ID in topic", Response.Status.BAD_REQUEST);
        }

        Optional<Topic> existingTopic = topicDAO.findById(id);
        if (!existingTopic.isPresent()) {
            throw new WebApplicationException("Topic not found", Response.Status.NOT_FOUND);
        }

        // Preserve the original objective ID
        topic.setObjectiveId(existingTopic.get().getObjectiveId());

        topicDAO.update(topic);
        return topic;
    }

    /**
     * Delete a topic.
     */
    @DELETE
    @Path("/topics/{id}")
    public Response deleteTopic(@PathParam("id") long id) {
        if (!topicDAO.findById(id).isPresent()) {
            throw new WebApplicationException("Topic not found", Response.Status.NOT_FOUND);
        }

        topicDAO.delete(id);
        return Response.noContent().build();
    }
}
