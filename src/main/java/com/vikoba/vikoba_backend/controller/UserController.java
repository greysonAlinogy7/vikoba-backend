package com.vikoba.vikoba_backend.controller;

import com.vikoba.vikoba_backend.entity.AuthRequest;
import com.vikoba.vikoba_backend.entity.User;
import com.vikoba.vikoba_backend.service.UserService;
import com.vikoba.vikoba_backend.service.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public UserController(UserService userService,
                          AuthenticationManager authenticationManager,
                          JwtService jwtService) {
        this.userService = userService;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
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

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable UUID id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    // ------------------ AUTH ------------------

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> authenticateAndGetToken(@RequestBody AuthRequest authRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(authRequest.getEmail(), authRequest.getPassword())
        );

        if (authentication.isAuthenticated()) {
            String token = jwtService.generateToken(authRequest.getEmail());
            return ResponseEntity.ok(Collections.singletonMap("token", token));
        } else {
            throw new BadCredentialsException("Invalid username or password");
        }
    }
}
