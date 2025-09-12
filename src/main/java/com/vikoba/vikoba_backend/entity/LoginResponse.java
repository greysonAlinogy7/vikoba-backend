package com.vikoba.vikoba_backend.entity;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class LoginResponse {
    private String token;     // JWT token
    private String message;   // Success or failure message
    private Long userId;      // Logged-in user’s ID
    private Boolean success;  // Whether login was successful
    private Boolean isAdmin;  // Whether the user is an admin

    // Constructor for failures (no token, no userId)
    public LoginResponse(String message, Boolean success) {
        this.message = message;
        this.success = success;
    }

    // Constructor for successful login
    public LoginResponse(String token, String message, Long userId, Boolean success, Boolean isAdmin) {
        this.token = token;
        this.message = message;
        this.userId = userId;
        this.success = success;
        this.isAdmin = isAdmin;
    }
}
