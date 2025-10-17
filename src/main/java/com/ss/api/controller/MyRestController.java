package com.ss.api.controller;

import com.ss.api.entity.User;
import com.ss.api.service.MyService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class MyRestController {

    private final MyService myService;

    // Constructor Injection
    public MyRestController(MyService myService) {
        this.myService = myService;
    }

    // GET all users
    @GetMapping
    public List<User> getAllUsers() {
        return myService.getAllUsers();
    }

    // GET by ID
    @GetMapping("/{id}")
    public Optional<User> getUserById(@PathVariable int id) {
        return myService.getUserById(id);
    }

    // POST new user
    @PostMapping
    public User addUser(@RequestBody User user) {
        return myService.addUser(user);
    }

    // DELETE user by ID
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable int id) {
        boolean removed = myService.deleteUser(id);
        return removed ? "User deleted successfully." : "User not found.";
    }
}

