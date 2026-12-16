package com.eranga.supermarket.user.management.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("auth/user")
@RequiredArgsConstructor
public class UserController {

    @GetMapping()
    public String getUser(){
        return "Get User";
    }

    @GetMapping("/hello")
    public String hello(){
        return "Hello User";
    }

    @PostMapping()
    public String postUser(){
        return "Post User";
    }

    @PutMapping()
    public String putUser(){
        return "Put User";
    }

    @DeleteMapping()
    public String deleteUser(){
        return "Delete User";
    }
}
