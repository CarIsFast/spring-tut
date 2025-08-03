package com.example.studentManagement.controller;


import com.example.studentManagement.model.User;
import com.example.studentManagement.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody User user){
        return userService.register(user);
    }

    @GetMapping("/login")
    public ResponseEntity<User> login(@RequestBody User user){return  userService.login(user);}

//    @GetMapping("/getSubject")






}
