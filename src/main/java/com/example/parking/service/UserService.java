package com.example.parking.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.parking.entity.User;
import com.example.parking.repository.UserRepository;

@Service
public class UserService
{
    @Autowired
    private UserRepository repo;

    public String signup(User user)
    {
        if(repo.findByUsername(user.getUsername()) != null)
            return "Username already exists";

        if(repo.findByEmail(user.getEmail()) != null)
            return "Email already registered";

        repo.save(user);
        return "Signup successful";
    }

    public String login(User user)
    {
        User u = repo.findByUsername(user.getUsername());

        if(u == null) return "User not found";

        if(u.getPassword().equals(user.getPassword()))
            return "Login success";

        return "Wrong password";
    }
}