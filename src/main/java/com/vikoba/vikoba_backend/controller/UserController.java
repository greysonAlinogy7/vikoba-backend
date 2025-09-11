package com.vikoba.vikoba_backend.controller;

import com.vikoba.vikoba_backend.entity.User;
import com.vikoba.vikoba_backend.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;



    public UserController(UserService userService

                         ) {
        this.userService = userService;


    }

    // ------------------ CRUD ------------------

    @GetMapping
    public List<User> getUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public Optional<User> findUserById(@PathVariable UUID id) {
        return userService.findUserById(id);
    }

    @GetMapping("/nida/{nidaNumber}")
    public ResponseEntity<User> findUserByNidaNumber(@PathVariable String nidaNumber) {
        User userId = userService.findUserByNidaNumber(nidaNumber);
        return ResponseEntity.ok(userId);
                 // if empty → 404 Not Found
    }


    @PostMapping
    public User createUser(@RequestBody User user) {
        return userService.saveUser(user);
    }

    @PutMapping("/{nidaNumber}")
    public ResponseEntity<User> updateUser(@PathVariable String nidaNumber,
                                           @RequestBody User user) {
        if (nidaNumber == null || nidaNumber.trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        User updatedUser = userService.updateUser(nidaNumber, user);
        return ResponseEntity.ok(updatedUser);
    }


}
