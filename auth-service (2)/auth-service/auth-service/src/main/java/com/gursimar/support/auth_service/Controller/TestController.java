package com.gursimar.support.auth_service.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
public class TestController {

    @GetMapping("/profile")
    public String profile() {
        return "Welcome user";
    }
    @GetMapping("/user")
    public String userAccess() {
        return "User Access";
    }

    @GetMapping("/agent")
    public String agentAccess() {
        return "Agent Access";
    }

    @GetMapping("/admin")
    public String adminAccess() {
        return "Admin Access";
    }
}

