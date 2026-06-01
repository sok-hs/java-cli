package com.project.cli.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/api/user3")
public class User3Controller {

    @GetMapping
    public ResponseEntity<String> index() {
        return ResponseEntity.ok("Hello from User3Controller");
    }
}
