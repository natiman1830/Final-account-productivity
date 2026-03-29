package account.productivity.project.service;

import account.productivity.project.model.StaffList;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public interface StaffListService {
    public List<StaffList> getStaffList();
    void transferStaffList();

}
