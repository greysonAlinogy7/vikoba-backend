package com.vikoba.vikoba_backend.controller;


import com.vikoba.vikoba_backend.entity.AuthRequest;
import com.vikoba.vikoba_backend.entity.LoginResponse;
import com.vikoba.vikoba_backend.entity.User;
import com.vikoba.vikoba_backend.service.UserService;
import com.vikoba.vikoba_backend.service.impl.AuthServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@CrossOrigin("*")
@RestController
@RequestMapping("/auth")
public class AuthController {


    @Autowired  AuthServices authServices;
    @Autowired UserService userService;



    @PostMapping("/register")
    public User register(@RequestBody User user){
        return userService.saveUser(user);
    }


        @PostMapping("/login")
        public ResponseEntity<LoginResponse>
        login(@RequestBody AuthRequest auth) {
            return authServices.logIn(auth);
        }
    }

