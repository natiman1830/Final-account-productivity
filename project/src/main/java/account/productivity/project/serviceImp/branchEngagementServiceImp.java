package account.productivity.project.serviceImp;

import account.productivity.project.model.branchEngagement;
import account.productivity.project.service.branchEngagementService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Service
public class branchEngagementServiceImp implements branchEngagementService {

    @Autowired
    @Qualifier("sourceJdbcTemplate")
    private JdbcTemplate sourceJdbcTemplate;

    @Autowired
    @Qualifier("targetJdbcTemplate")
    private JdbcTemplate targetJdbcTemplate;

    private static final String GET_ALL_BRANCH_MANAGERS =
            "SELECT he.\"name\" AS branch_manager_name, ru.login AS user_login, hj.\"name\" AS job_position, " +
                    "he3.\"name\" AS coach_name, ru2.login AS coach_user, hj2.\"name\" AS coach_job_position, " +
                    "ou.code AS sol_id, ou.\"name\" AS branch_name, ou2.code AS district_sol_id, " +
                    "ou2.\"name\" AS district, he.gender, he.personal_phone AS mobile_phone, he.personal_email AS email " +
                    "FROM hr_employee he " +
                    "JOIN hr_job hj ON he.job_position = hj.id " +
                    "JOIN operating_unit ou ON he.default_operating_unit_id = ou.id " +
                    "JOIN hr_employee he3 ON he.coach_id = he3.id " +
                    "JOIN operating_unit ou2 ON ou.parent_unit = ou2.id " +
                    "JOIN res_users ru ON he.user_id = ru.id " +
                    "JOIN res_users ru2 ON he3.user_id = ru2.id " +
                    "JOIN hr_job hj2 ON he3.job_position = hj2.id " +
                    "WHERE hj.name LIKE '%Branch Manager%' AND he.active = true";

    private static final String INSERT_BRANCH_ENGAGEMENT =
            "INSERT INTO branch_manager_detial (manager_name, user_login, job_position, coach_name, coach_user, " +
                    "coach_position, sol_id, branch_name, dist_sol_id, dist_name, gender, mobile_phone, email) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) " +
                    "ON CONFLICT (manager_name, sol_id, branch_name, coach_name) DO NOTHING";

    @Override
    public List<branchEngagement> getBranchEngagement() {
        return sourceJdbcTemplate.query(GET_ALL_BRANCH_MANAGERS, (rs, rowNum) ->
                new branchEngagement(
                        rs.getString("branch_manager_name"),
                        rs.getString("user_login"),
                        rs.getString("job_position"),
                        rs.getString("coach_name"),
                        rs.getString("coach_user"),
                        rs.getString("coach_job_position"),
                        rs.getString("sol_id"),
                        rs.getString("branch_name"),
                        rs.getString("district_sol_id"),
                        rs.getString("district"),
                        rs.getString("gender"),
                        rs.getString("mobile_phone"),
                        rs.getString("email")
                )
        );
    }

    @Override
    @Transactional
    public void transferBranchEngagement() {
        List<branchEngagement> data = getBranchEngagement();

        targetJdbcTemplate.batchUpdate(INSERT_BRANCH_ENGAGEMENT,
                data,
                100,
                (ps, be) -> {
                    ps.setString(1, be.getManager_name());
                    ps.setString(2, be.getUser_login());
                    ps.setString(3, be.getJob_position());
                    ps.setString(4, be.getCoach_name());
                    ps.setString(5, be.getCoach_user());
                    ps.setString(6, be.getCoach_position());
                    ps.setString(7, be.getSol_id());
                    ps.setString(8, be.getBranch_name());
                    ps.setString(9, be.getDist_sol_id());
                    ps.setString(10, be.getDist_name());
                    ps.setString(11, be.getGender());
                    ps.setString(12, be.getMobile_phone());
                    ps.setString(13, be.getEmail());
                });
    }
}