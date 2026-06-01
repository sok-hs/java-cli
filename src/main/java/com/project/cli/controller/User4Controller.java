package com.project.cli.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/api/user4")
public class User4Controller {

    @GetMapping
    public ResponseEntity<String> index() {
        return ResponseEntity.ok("Hello from User4Controller");
    }
}
