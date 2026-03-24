package com.example.parking.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.parking.entity.User;

public interface UserRepository extends JpaRepository<User, Long>
{
    User findByUsername(String username);
    User findByEmail(String email);
}