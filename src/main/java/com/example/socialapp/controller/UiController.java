package com.example.socialapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class UiController {

    @GetMapping("/login-ui")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/post-ui")
    public String postPage() {
        return "post";
    }
}
