package com.vedant.springsecurity.controller;

import com.vedant.springsecurity.model.Users;
import com.vedant.springsecurity.service.Userservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    @Autowired
    private Userservice service;
    @PostMapping("/login")
    public String login(@RequestBody Users user){
        return service.verify(user);
    }
    @PostMapping("/register")
    public Users registers(@RequestBody Users user){
        return service.register(user);
    }
}

