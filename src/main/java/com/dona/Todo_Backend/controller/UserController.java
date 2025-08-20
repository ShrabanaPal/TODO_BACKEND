package com.dona.Todo_Backend.controller;

import com.dona.Todo_Backend.model.User;
import com.dona.Todo_Backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:5173")
public class UserController {

    @Autowired
    private UserService service;

    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody User user){
        return ResponseEntity.ok(service.register(user));
    }

    @PostMapping("/login")
    public ResponseEntity<Optional<User>> login(@RequestBody Map<String , String> loginData){
        return ResponseEntity.ok(service.login(loginData.get("email"), loginData.get("password")));
    }
}
