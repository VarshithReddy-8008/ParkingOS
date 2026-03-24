package com.example.parking.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.parking.entity.User;
import com.example.parking.service.UserService;

@RestController
@RequestMapping("/auth")
@CrossOrigin
public class UserController
{
    @Autowired
    private UserService service;

    @PostMapping("/signup")
    public String signup(@RequestBody User user)
    {
        return service.signup(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody User user)
    {
        return service.login(user);
    }
}