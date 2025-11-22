package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/users")
public class UserController {
    private List<String> users = new ArrayList<>(Arrays.asList("Ana", "Bruno"));

    @GetMapping public List<String> list() { return users; }
    @PostMapping public String add(@RequestBody String name) { users.add(name); return "Added"; }
}