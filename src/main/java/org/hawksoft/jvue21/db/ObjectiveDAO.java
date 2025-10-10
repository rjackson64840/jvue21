package org.hawksoft.jvue21.db;

import org.hawksoft.jvue21.model.Objective;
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
 * Data Access Object for Objective entities.
 * Uses Spring JDBCTemplate to interact with the database.
 */
public class ObjectiveDAO {
    private final JdbcTemplate jdbcTemplate;
    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    public ObjectiveDAO(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
        this.namedParameterJdbcTemplate = new NamedParameterJdbcTemplate(dataSource);
    }

    /**
     * Maps a database row to an Objective object.
     */
    private static final RowMapper<Objective> MAPPER = (ResultSet rs, int rowNum) -> {
        return new Objective(
            rs.getLong("id"),
            rs.getString("title"),
            rs.getString("description")
        );
    };

    /**
     * Retrieves all objectives from the database.
     */
    public List<Objective> findAll() {
        return jdbcTemplate.query("SELECT * FROM objectives", MAPPER);
    }

    /**
     * Retrieves an objective by its ID.
     */
    public Optional<Objective> findById(long id) {
        List<Objective> results = jdbcTemplate.query(
            "SELECT * FROM objectives WHERE id = ?",
            MAPPER,
            id
        );
        return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
    }

    /**
     * Creates a new objective in the database.
     */
    public Objective create(Objective objective) {
        final String sql = "INSERT INTO objectives (title, description) VALUES (:title, :description)";

        MapSqlParameterSource parameters = new MapSqlParameterSource()
            .addValue("title", objective.getTitle())
            .addValue("description", objective.getDescription());

        KeyHolder keyHolder = new GeneratedKeyHolder();
        namedParameterJdbcTemplate.update(sql, parameters, keyHolder);

        long id = keyHolder.getKey().longValue();
        objective.setId(id);

        return objective;
    }

    /**
     * Updates an existing objective in the database.
     */
    public void update(Objective objective) {
        jdbcTemplate.update(
            "UPDATE objectives SET title = ?, description = ? WHERE id = ?",
            objective.getTitle(),
            objective.getDescription(),
            objective.getId()
        );
    }

    /**
     * Deletes an objective from the database.
     */
    public void delete(long id) {
        jdbcTemplate.update("DELETE FROM objectives WHERE id = ?", id);
    }
}
