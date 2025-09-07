package com.vikoba.vikoba_backend.controller;

import com.vikoba.vikoba_backend.entity.User;
import com.vikoba.vikoba_backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }


    @GetMapping
    public List<User> getUser(){
        return userService.getAllUser();
    }

    @DeleteMapping("/{id}")
    public  void deleteUser(@PathVariable UUID id){
        userService.deleteUser(id);

    }

    @PostMapping
    public User createUser(@RequestBody User user) {
        System.out.println("Received user: " + user);
        return userService.saveUser(user);
    }

    @GetMapping("/{id}")
    public Optional<User> findUserById(@PathVariable UUID id){
        return userService.findUserById(id);
    }

    @GetMapping("/nida/{nidaNumber}")
    public User findUserByNidaNumber(@PathVariable String nidaNumber){
        return userService.findUserByNidaNumber(nidaNumber);
    }


    @PutMapping("/{nidaNumber}")
    public ResponseEntity<User> updateUser(@PathVariable String nidaNumber,  @RequestBody User user) {
        if (nidaNumber == null || nidaNumber.trim().isEmpty()) {
            return ResponseEntity.badRequest().body(null);
        }
        User user1 = userService.updateUser(nidaNumber, user);
        return ResponseEntity.ok(user1);
    }
}