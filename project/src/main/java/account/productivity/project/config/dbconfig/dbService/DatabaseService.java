package account.productivity.project.config.dbconfig.dbService;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Service
public class DatabaseService {

    private final JdbcTemplate primaryJdbcTemplate;
    private final JdbcTemplate postgresJdbcTemplate;
    private final JdbcTemplate sourceJdbcTemplate;
    private final JdbcTemplate targetJdbcTemplate;

    public DatabaseService(
            @Qualifier("primaryJdbcTemplate") JdbcTemplate primaryJdbcTemplate,
            @Qualifier("postgresJdbcTemplate") JdbcTemplate postgresJdbcTemplate,
            @Qualifier("sourceJdbcTemplate") JdbcTemplate sourceJdbcTemplate,
            @Qualifier("targetJdbcTemplate") JdbcTemplate targetJdbcTemplate) {
        this.primaryJdbcTemplate = primaryJdbcTemplate;
        this.postgresJdbcTemplate = postgresJdbcTemplate;
        this.sourceJdbcTemplate = sourceJdbcTemplate;
        this.targetJdbcTemplate = targetJdbcTemplate;
    }

    public boolean isPrimaryDatabaseConnected() {
        try { primaryJdbcTemplate.queryForObject("SELECT 1 FROM DUAL", Integer.class); return true; }
        catch (Exception e) { return false; }
    }

    public boolean isPostgresDatabaseConnected() {
        try { postgresJdbcTemplate.queryForObject("SELECT 1", Integer.class); return true; }
        catch (Exception e) { return false; }
    }

    public boolean isSourceDatabaseConnected() {
        try { sourceJdbcTemplate.queryForObject("SELECT 1", Integer.class); return true; }
        catch (Exception e) { return false; }
    }

    public boolean isTargetDatabaseConnected() {
        try { targetJdbcTemplate.queryForObject("SELECT 1", Integer.class); return true; }
        catch (Exception e) { return false; }
    }
}