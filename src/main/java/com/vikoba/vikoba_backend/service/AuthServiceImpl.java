package com.vikoba.vikoba_backend.service;

import com.vikoba.vikoba_backend.entity.AuthRequest;
import com.vikoba.vikoba_backend.entity.LoginResponse;
import com.vikoba.vikoba_backend.entity.User;
import com.vikoba.vikoba_backend.jwt.CustomerUserDetailService;
import com.vikoba.vikoba_backend.jwt.JwtService;
import com.vikoba.vikoba_backend.repository.UserRepository;
import com.vikoba.vikoba_backend.service.impl.AuthServices;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class AuthServiceImpl implements AuthServices {

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtUtil;

    @Autowired
    private CustomerUserDetailService userDetailsService;

    @Autowired
    private UserRepository userRepository;

    @Override
    public ResponseEntity<LoginResponse> logIn(AuthRequest auth) {
        long startTime = System.currentTimeMillis();
        try {
            User user = userRepository.findByUsername(auth.getUsername());
            if (user == null) {
                return new ResponseEntity<>(
                        new LoginResponse("User not found", Boolean.FALSE),
                        HttpStatus.NOT_FOUND
                );
            }

            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            auth.getUsername(), auth.getPassword()
                    )
            );

            final UserDetails userDetails =
                    userDetailsService.loadUserByUsername(auth.getUsername());
            final String token = jwtUtil.generateToken(userDetails);




            log.info("Login successful for user: {} ({} ms)", auth.getUsername(),
                    (System.currentTimeMillis() - startTime));


            return ResponseEntity.ok(

                    new LoginResponse(token, "Login successfully", null, true, false)
            );


        } catch (Exception e) {
            log.error("Login failed for user {}: {}", auth.getUsername(), e.getMessage());
            return new ResponseEntity<>(
                    new LoginResponse(e.getMessage(), Boolean.FALSE),
                    HttpStatus.BAD_REQUEST
            );
        }
    }
}
