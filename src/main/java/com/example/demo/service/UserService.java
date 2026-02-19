package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.demo.dto.UserResponse;

@Service
public class UserService {

    public UserResponse getUser(Long id) {
        return new UserResponse(id, "User-" + id);
    }
}
