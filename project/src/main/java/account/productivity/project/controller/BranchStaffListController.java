package account.productivity.project.controller;

import account.productivity.project.model.StaffList;
import account.productivity.project.service.StaffListService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequestMapping("/Api")
public class BranchStaffListController {
    @Autowired
    private StaffListService staffListService;
    @GetMapping("/Branch-managerList")
    public ResponseEntity<List<StaffList>> getAllStaffList() {
        List<StaffList>managerList=staffListService.getStaffList();
        return new ResponseEntity<>(managerList, HttpStatus.OK);
    }

}
