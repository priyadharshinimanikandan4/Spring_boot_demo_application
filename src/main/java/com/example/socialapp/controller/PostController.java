package com.example.socialapp.controller;

import com.example.socialapp.model.Post;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/posts")
public class PostController {

    @PostMapping
    public String createPost(@RequestBody Post request) {
        // Optionally save to DB here
        return "POST CREATED SUCCESSFULLY: " + request.getTitle();
    }

    // Optional GET for testing in browser
    @GetMapping
    public String test() {
        return "POST endpoint alive! Use POST method to submit JSON.";
    }
}
