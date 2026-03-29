package account.productivity.project.service;

import account.productivity.project.model.branchEngagement;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface branchEngagementService {
    public List<branchEngagement>getBranchEngagement();
    void transferBranchEngagement();

}
