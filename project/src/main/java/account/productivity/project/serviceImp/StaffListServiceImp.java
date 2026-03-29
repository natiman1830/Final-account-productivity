package account.productivity.project.serviceImp;

import account.productivity.project.model.StaffList;
import account.productivity.project.service.StaffListService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;

@Service
public class StaffListServiceImp implements StaffListService {

    @Autowired
    @Qualifier("sourceJdbcTemplate")
    private JdbcTemplate sourceJdbcTemplate;

    @Autowired
    @Qualifier("targetJdbcTemplate")
    private JdbcTemplate targetJdbcTemplate;

    private static final String GET_ALL_STAFF =
            "" +
                    " select he.name AS name,\n" +
                    "                   ru.login as login, \n" +
                    "                   he.gender,\n" +
                    "                   ou.code AS sol_id,\n" +
                    "                    ou.name AS branch_name,\n" +
                    "                     ou2.code AS dist_id,\n" +
                    "                     ou2.name AS dist_name,\n" +
                    "                    he3.name AS coach_name,\n" +
                    "                    ru2.login AS coach_user,\n" +
                    "                   he3.gender as  coach_gender\n" +
                    "                     FROM hr_employee he  \n" +
                    "                    JOIN hr_job hj ON he.job_position = hj.id  \n" +
                    "                    JOIN operating_unit ou ON he.default_operating_unit_id = ou.id  \n" +
                    "                    JOIN hr_employee he3 ON he.coach_id = he3.id  \n" +
                    "                    JOIN operating_unit ou2 ON ou.parent_unit = ou2.id  \n" +
                    "                    JOIN res_users ru ON he.user_id = ru.id  \n" +
                    "                    JOIN res_users ru2 ON he3.user_id = ru2.id  \n" +
                    "                    JOIN hr_job hj2 ON he3.job_position = hj2.id  \n" +
                    "                    WHERE he.department_id<>'655' and \n" +
                    "                          he.default_operating_unit_id not in(select id  from operating_unit ou \n" +
                    "                          where code in('951','952','953','954','955','956','957','958','959','960','961','990','991'))\n" +
                    "                            and  he.active = true;";

    private static final String INSERT_STAFF_LIST =
            "INSERT INTO employee_list (name, login, gender, sol_id, branch_name, " +
                    "dist_id, dist_name, coach_name, coach_user, coach_gender) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?) " +
                    "ON CONFLICT (name, sol_id, branch_name, coach_name) DO NOTHING";

    @Override
    public List<StaffList> getStaffList() {
        return sourceJdbcTemplate.query(GET_ALL_STAFF, (rs, rowNum) ->
                new StaffList(
                        rs.getString("name"),
                        rs.getString("login"),
                        rs.getString("gender"),
                        rs.getString("sol_id"),
                        rs.getString("branch_name"),
                        rs.getString("dist_id"),
                        rs.getString("dist_name"),
                        rs.getString("coach_name"),
                        rs.getString("coach_user"),
                        rs.getString("coach_gender")
                ));
    }

    @Override
    @Transactional
    public void transferStaffList() {
        List<StaffList> data = getStaffList();

        targetJdbcTemplate.batchUpdate(INSERT_STAFF_LIST,
                data,
                100,
                (ps, staff) -> {
                    ps.setString(1, staff.getName());
                    ps.setString(2, staff.getLogin());
                    ps.setString(3, staff.getCoach_name());
                    ps.setString(4, staff.getCoach_user());
                    ps.setString(5, staff.getSol_id());
                    ps.setString(6, staff.getBranch_name());
                    ps.setString(7, staff.getDist_sol_id());
                    ps.setString(8, staff.getDist_name());
                    ps.setString(9, staff.getGender());
                    ps.setString(10, staff.getCoach_gender());
                });
    }
}