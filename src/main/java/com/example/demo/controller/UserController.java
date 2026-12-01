package com.example.demo.controller;

import com.example.demo.dto.RegisterRequest;
import com.example.demo.dto.UserResponse;
import com.example.demo.entity.User;
import com.example.demo.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
@RequiredArgsConstructor
public class UserController
{
    private final UserService userService;

//    @PostMapping("/register")
//    public ResponseEntity<User> register(@RequestBody User user)
//    {
//        User created = userService.register(user);
//        return ResponseEntity.status(HttpStatus.CREATED).body(created);
//    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@RequestBody RegisterRequest user)
    {
        UserResponse created = userService.register(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/login/{email}/{password}")
    public ResponseEntity<User> login(@PathVariable String email,@PathVariable String password)
    {
        User found = userService.login(email, password);
        return ResponseEntity.status(HttpStatus.OK).body(found);
    }



}
