package account.productivity.project.model;


public class branchEngagement {

    String manager_name;
    String user_login;
    String job_position;
    String coach_name;
    String coach_user;
    String coach_position;
    String sol_id;
    String branch_name;
    String dist_sol_id;
    String dist_name;
    String gender;
    String  mobile_phone;
    String   email;

    public String getManager_name() {
        return manager_name;
    }

    public void setManager_name(String manager_name) {
        this.manager_name = manager_name;
    }

    public String getUser_login() {
        return user_login;
    }

    public void setUser_login(String user_login) {
        this.user_login = user_login;
    }

    public String getJob_position() {
        return job_position;
    }

    public void setJob_position(String job_position) {
        this.job_position = job_position;
    }

    public String getCoach_name() {
        return coach_name;
    }

    public void setCoach_name(String coach_name) {
        this.coach_name = coach_name;
    }

    public String getCoach_user() {
        return coach_user;
    }

    public void setCoach_user(String coach_user) {
        this.coach_user = coach_user;
    }

    public String getCoach_position() {
        return coach_position;
    }

    public void setCoach_position(String coach_position) {
        this.coach_position = coach_position;
    }

    public String getSol_id() {
        return sol_id;
    }

    public void setSol_id(String sol_id) {
        this.sol_id = sol_id;
    }

    public String getBranch_name() {
        return branch_name;
    }

    public void setBranch_name(String branch_name) {
        this.branch_name = branch_name;
    }

    public String getDist_sol_id() {
        return dist_sol_id;
    }

    public void setDist_sol_id(String dist_sol_id) {
        this.dist_sol_id = dist_sol_id;
    }

    public String getDist_name() {
        return dist_name;
    }

    public void setDist_name(String dist_name) {
        this.dist_name = dist_name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getMobile_phone() {
        return mobile_phone;
    }

    public void setMobile_phone(String mobile_phone) {
        this.mobile_phone = mobile_phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public branchEngagement(String manager_name, String user_login, String job_position, String coach_name, String coach_user, String coach_position, String sol_id, String branch_name, String dist_sol_id, String dist_name, String gender, String mobile_phone, String email) {
        this.manager_name = manager_name;
        this.user_login = user_login;
        this.job_position = job_position;
        this.coach_name = coach_name;
        this.coach_user = coach_user;
        this.coach_position = coach_position;
        this.sol_id = sol_id;
        this.branch_name = branch_name;
        this.dist_sol_id = dist_sol_id;
        this.dist_name = dist_name;
        this.gender = gender;
        this.mobile_phone = mobile_phone;
        this.email = email;
    }
}
