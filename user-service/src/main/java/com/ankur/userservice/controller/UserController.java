package com.ankur.userservice.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @GetMapping
    public List<String> getUsers() {
        return List.of("Ankur", "Rahul", "Priya");
    }

    @GetMapping("/health")
    public String health() {
        return "USER SERVICE UP";
    }
}