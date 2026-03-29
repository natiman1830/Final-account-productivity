package account.productivity.project.model;

public class StaffList {

    String name;
    String login;
    String coach_name;
    String coach_user;
    String sol_id;
    String branch_name;
    String dist_sol_id;
    String dist_name;
    String gender;
    String  coach_gender;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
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

    public String getCoach_gender() {
        return coach_gender;
    }

    public void setCoach_gender(String coach_gender) {
        this.coach_gender = coach_gender;
    }

    public StaffList(String name, String login, String coach_name, String coach_user, String sol_id, String branch_name, String dist_sol_id, String dist_name, String gender, String coach_gender) {
        this.name = name;
        this.login = login;
        this.coach_name = coach_name;
        this.coach_user = coach_user;
        this.sol_id = sol_id;
        this.branch_name = branch_name;
        this.dist_sol_id = dist_sol_id;
        this.dist_name = dist_name;
        this.gender = gender;
        this.coach_gender = coach_gender;
    }
}
