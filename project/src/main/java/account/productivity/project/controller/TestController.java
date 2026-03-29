package account.productivity.project.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/Api")
public class TestController {
    @GetMapping("/test")
    public String test() {
        return "  Running successfully!";
    }
}
