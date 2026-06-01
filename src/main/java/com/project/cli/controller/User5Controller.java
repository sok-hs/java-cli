package com.project.cli.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/api/user5")
public class User5Controller {

    @GetMapping
    public ResponseEntity<String> index() {
        return ResponseEntity.ok("Hello from User5Controller");
    }
}
