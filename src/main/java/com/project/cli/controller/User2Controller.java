package com.project.cli.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/api/user2")
public class User2Controller {

    @GetMapping
    public ResponseEntity<String> index() {
        return ResponseEntity.ok("Hello from User2Controller");
    }
}
