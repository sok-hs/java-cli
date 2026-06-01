package com.project.cli.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @GetMapping
    public ResponseEntity<String> index() {
        return ResponseEntity.ok("Hello from UserController");
    }
}
