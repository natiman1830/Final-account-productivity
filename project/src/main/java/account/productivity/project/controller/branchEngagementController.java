package account.productivity.project.controller;


import account.productivity.project.model.branchEngagement;
import account.productivity.project.service.branchEngagementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/Api/All")
public class branchEngagementController {
    @Autowired
    private branchEngagementService branchEngagementService;
    @GetMapping("/BranchmanagerList")
    public ResponseEntity<List<branchEngagement>> getAllBranchEngagement() {
        List<branchEngagement>managerList=branchEngagementService.getBranchEngagement();
        return new ResponseEntity<>(managerList, HttpStatus.OK);
    }

}
