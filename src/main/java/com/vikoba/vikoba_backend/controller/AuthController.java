package com.vikoba.vikoba_backend.controller;


import com.vikoba.vikoba_backend.entity.AuthRequest;
import com.vikoba.vikoba_backend.entity.LoginResponse;
import com.vikoba.vikoba_backend.entity.User;
import com.vikoba.vikoba_backend.service.UserService;
import com.vikoba.vikoba_backend.service.impl.AuthServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {


    @Autowired  AuthServices authServices;
    @Autowired UserService userService;



    @PostMapping("/register")
    public User register(User user){
        return userService.saveUser(user);
    }


        @PostMapping("/login")
        public ResponseEntity<LoginResponse>
        login(@RequestBody AuthRequest auth) {
            return authServices.logIn(auth);
        }
    }

