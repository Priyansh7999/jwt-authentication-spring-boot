package com.priyansh.authLearn.controller;
import com.priyansh.authLearn.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class DashboardController {

    @GetMapping("/dashboard")
    public ResponseEntity<Map<String, String>> getDashboard(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(Map.of(
                "name", user.getName(),
                "email", user.getEmail(),
                "message", "Welcome, " + user.getName() + "!"
        ));
    }
}