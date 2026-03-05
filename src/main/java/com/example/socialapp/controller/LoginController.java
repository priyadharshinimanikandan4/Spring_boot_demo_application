package com.example.socialapp.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.socialapp.model.LoginRequest;
@RestController
@RequestMapping("/login")
public class LoginController {

    @PostMapping
    public String login(@RequestBody LoginRequest request) {

        if ("test@test.com".equals(request.getEmail())
                && "1234".equals(request.getPassword())) {
            return "LOGIN SUCCESS";
        }
        return "LOGIN FAILED";
    }
}
