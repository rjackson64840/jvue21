package org.hawksoft.jvue21.db;

import org.hawksoft.jvue21.model.Note;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;

import javax.sql.DataSource;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Data Access Object for Note entities.
 * Uses Spring JDBCTemplate to interact with the database.
 */
public class NoteDAO {
    private final JdbcTemplate jdbcTemplate;
    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    public NoteDAO(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
        this.namedParameterJdbcTemplate = new NamedParameterJdbcTemplate(dataSource);
    }
    
    /**
     * Maps a database row to a Note object.
     */
    private static final RowMapper<Note> MAPPER = (ResultSet rs, int rowNum) -> {
        return new Note(
            rs.getLong("id"),
            rs.getLong("objective_id"),
            rs.getString("content"),
            rs.getTimestamp("created_at").toLocalDateTime(),
            rs.getTimestamp("updated_at").toLocalDateTime()
        );
    };

    /**
     * Retrieves all notes for a specific objective.
     */
    public List<Note> findByObjectiveId(long objectiveId) {
        return jdbcTemplate.query(
            "SELECT * FROM notes WHERE objective_id = ?",
            MAPPER,
            objectiveId
        );
    }

    /**
     * Retrieves a note by its ID.
     */
    public Optional<Note> findById(long id) {
        List<Note> results = jdbcTemplate.query(
            "SELECT * FROM notes WHERE id = ?",
            MAPPER,
            id
        );
        return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
    }

    /**
     * Creates a new note in the database.
     */
    public Note create(Note note) {
        LocalDateTime now = LocalDateTime.now();

        final String sql = "INSERT INTO notes (objective_id, content, created_at, updated_at) " +
                          "VALUES (:objectiveId, :content, :createdAt, :updatedAt)";

        MapSqlParameterSource parameters = new MapSqlParameterSource()
            .addValue("objectiveId", note.getObjectiveId())
            .addValue("content", note.getContent())
            .addValue("createdAt", Timestamp.valueOf(now))
            .addValue("updatedAt", Timestamp.valueOf(now));

        KeyHolder keyHolder = new GeneratedKeyHolder();
        namedParameterJdbcTemplate.update(sql, parameters, keyHolder);

        long id = ((Number) keyHolder.getKeys().get("id")).longValue();
        note.setId(id);
        note.setCreatedAt(now);
        note.setUpdatedAt(now);

        return note;
    }

    /**
     * Updates an existing note in the database.
     */
    public void update(Note note) {
        LocalDateTime now = LocalDateTime.now();

        jdbcTemplate.update(
            "UPDATE notes SET content = ?, updated_at = ? WHERE id = ?",
            note.getContent(),
            Timestamp.valueOf(now),
            note.getId()
        );

        note.setUpdatedAt(now);
    }

    /**
     * Deletes a note from the database.
     */
    public void delete(long id) {
        jdbcTemplate.update("DELETE FROM notes WHERE id = ?", id);
    }

    /**
     * Deletes all notes for a specific objective.
     */
    public void deleteByObjectiveId(long objectiveId) {
        jdbcTemplate.update("DELETE FROM notes WHERE objective_id = ?", objectiveId);
    }
}
