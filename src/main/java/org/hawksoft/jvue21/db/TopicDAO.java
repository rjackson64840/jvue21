package org.hawksoft.jvue21.db;

import org.hawksoft.jvue21.model.Topic;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;

import javax.sql.DataSource;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

/**
 * Data Access Object for Topic entities.
 * Uses Spring JDBCTemplate to interact with the database.
 */
public class TopicDAO {
    private final JdbcTemplate jdbcTemplate;
    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    public TopicDAO(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
        this.namedParameterJdbcTemplate = new NamedParameterJdbcTemplate(dataSource);
    }

    /**
     * Maps a database row to a Topic object.
     */
    private static final RowMapper<Topic> MAPPER = (ResultSet rs, int rowNum) -> {
        return new Topic(
            rs.getLong("id"),
            rs.getLong("objective_id"),
            rs.getString("letter"),
            rs.getString("name"),
            null,
            rs.getString("example_file")
        );
    };

    /**
     * Retrieves all topics for a specific objective.
     */
    public List<Topic> findByObjectiveId(long objectiveId) {
        return jdbcTemplate.query(
            "SELECT * FROM topics WHERE objective_id = ? ORDER BY letter",
            MAPPER,
            objectiveId
        );
    }

    /**
     * Retrieves a topic by its ID.
     */
    public Optional<Topic> findById(long id) {
        List<Topic> results = jdbcTemplate.query(
            "SELECT * FROM topics WHERE id = ?",
            MAPPER,
            id
        );
        return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
    }

    /**
     * Creates a new topic in the database.
     */
    public Topic create(Topic topic) {
        final String sql = "INSERT INTO topics (objective_id, letter, name, example_file) " +
                          "VALUES (:objectiveId, :letter, :name, :exampleFile)";

        MapSqlParameterSource parameters = new MapSqlParameterSource()
            .addValue("objectiveId", topic.getObjectiveId())
            .addValue("letter", topic.getLetter())
            .addValue("name", topic.getName())
            .addValue("exampleFile", topic.getExampleFile());

        KeyHolder keyHolder = new GeneratedKeyHolder();
        namedParameterJdbcTemplate.update(sql, parameters, keyHolder);

        long id = ((Number) keyHolder.getKeys().get("id")).longValue();
        topic.setId(id);

        return topic;
    }

    /**
     * Updates an existing topic in the database.
     */
    public void update(Topic topic) {
        jdbcTemplate.update(
            "UPDATE topics SET letter = ?, name = ?, example_file = ? WHERE id = ?",
            topic.getLetter(),
            topic.getName(),
            topic.getExampleFile(),
            topic.getId()
        );
    }

    /**
     * Deletes a topic from the database.
     */
    public void delete(long id) {
        jdbcTemplate.update("DELETE FROM topics WHERE id = ?", id);
    }

    /**
     * Deletes all topics for a specific objective.
     */
    public void deleteByObjectiveId(long objectiveId) {
        jdbcTemplate.update("DELETE FROM topics WHERE objective_id = ?", objectiveId);
    }
}
