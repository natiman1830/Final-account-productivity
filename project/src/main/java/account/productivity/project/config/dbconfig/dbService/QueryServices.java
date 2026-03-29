package account.productivity.project.config.dbconfig.dbService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;


@Repository
public class QueryServices {
//    @Autowired
//    private JdbcTemplate jdbcTemplate;

    @Autowired
    @Qualifier("primaryJdbcTemplate")
    private JdbcTemplate primaryJdbcTemplate;

    @Autowired
    @Qualifier("sourceJdbcTemplate")
    private JdbcTemplate sourceJdbcTemplate;
    @Autowired
    @Qualifier("targetJdbcTemplate")
    private JdbcTemplate targetJdbcTemplate;

    @Autowired
    @Qualifier("postgresJdbcTemplate")
    private JdbcTemplate postgresJdbcTemplate;

    private static final Logger logger = LoggerFactory.getLogger(QueryServices.class);
    public QueryServices(JdbcTemplate primaryJdbcTemplate, JdbcTemplate postgresJdbcTemplate,JdbcTemplate sourceJdbcTemplate,
     JdbcTemplate targetJdbcTemplate) {
        this.primaryJdbcTemplate = primaryJdbcTemplate;
        this.postgresJdbcTemplate = postgresJdbcTemplate;
        this.sourceJdbcTemplate = sourceJdbcTemplate;
        this.targetJdbcTemplate = targetJdbcTemplate;
    }
//    public List<String> getUserRolesfromQueryService(Long userId) {
//        String sql_getRole = "SELECT role_name FROM userrole_tbl WHERE role_id IN (SELECT role_id FROM users_roles WHERE user_id = ?);";
//        logger.info("Ready to Execute Query."+sql_getRole);
//        return primaryJdbcTemplate.query(sql_getRole, new Object[]{userId}, (rs, rowNum) -> rs.getString("role_name"));
//    }


}
