package com.vikoba.vikoba_backend.entity;


import lombok.Data;

@Data
public class AuthRequest {
    private String username;
    private String password;
}
