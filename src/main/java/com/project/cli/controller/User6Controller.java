package com.project.cli.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/api/user6")
public class User6Controller {

    @GetMapping
    public ResponseEntity<String> index() {
        return ResponseEntity.ok("Hello from User6Controller");
    }
}
