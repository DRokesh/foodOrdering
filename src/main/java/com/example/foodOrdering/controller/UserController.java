package com.example.foodOrdering.controller;


import com.example.foodOrdering.entity.Users;
import com.example.foodOrdering.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
//@RequiredArgsConstructor
public class UserController {

    private final UserService service;

    @Autowired
    public UserController(UserService service) {
        this.service = service;
    }


    @PostMapping
    public Users create(@RequestBody Users user) {
        return service.createUser(user);
    }

    @GetMapping("/{id}")
    public Users get(@PathVariable Long id) {
        return service.getUser(id);
    }
}