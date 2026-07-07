package com.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.model.User;
import com.service.UserService;

import java.util.List;

@RestController

public class UserController {

    @Autowired
    private UserService service;

   
    @PostMapping("/users/login")
    public User login(@RequestBody User user) {
        return service.LoginUser(user);
    }

    // 📋 GET ALL USERS
    @GetMapping("/users/getAll")
    public List<User> getAllUsers() {
        return service.getAllUsers();
    }

    // ❌ DELETE USER
    @DeleteMapping("/users/{id}")
    public String deleteUser(@PathVariable Long id) {
        return service.deleteUser(id);
    }

    // 🔄 UPDATE USER
    @PutMapping("/users/{id}")
    public User updateUser(@PathVariable Long id, @RequestBody User user) {
        return service.updateUser(id, user);
    }
}