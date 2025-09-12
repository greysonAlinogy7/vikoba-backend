package com.vikoba.vikoba_backend.service.impl;

import com.vikoba.vikoba_backend.entity.AuthRequest;
import com.vikoba.vikoba_backend.entity.LoginResponse;
import org.springframework.http.ResponseEntity;

    public interface AuthServices {


        ResponseEntity<LoginResponse> logIn(AuthRequest auth);
    }


