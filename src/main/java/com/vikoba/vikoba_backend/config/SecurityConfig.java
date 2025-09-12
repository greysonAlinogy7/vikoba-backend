package com.vikoba.vikoba_backend.config;

import java.util.List;
import com.vikoba.vikoba_backend.jwt.CustomerUserDetailService;
import com.vikoba.vikoba_backend.jwt.JwtFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

    @Configuration
    @EnableWebSecurity
    public class SecurityConfig {
        @Autowired private CustomerUserDetailService customUserDetailsService;

        @Autowired private JwtFilter jwtFilter;

        @Bean
        public static BCryptPasswordEncoder passwordEncoder() {
            return new BCryptPasswordEncoder();
        }

        @Bean
        public DaoAuthenticationProvider authenticationProvider() {
            DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
            authProvider.setUserDetailsService(customUserDetailsService);
            authProvider.setPasswordEncoder(passwordEncoder());
            return authProvider;
        }

        @Bean
        public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
            http.csrf(csrf -> csrf.disable())
                    .sessionManagement(session
                            -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                    .authorizeHttpRequests(auth
                            -> auth.requestMatchers("/login", "/add-admin", "/add-mobile-user")
                            .permitAll()
                            .anyRequest()
                            .authenticated());
            http.cors(Customizer.withDefaults());

            http.authenticationProvider(authenticationProvider());

            http.addFilterBefore(
                    this.jwtFilter, UsernamePasswordAuthenticationFilter.class);

            return http.build();
        }

        @Bean
        public AuthenticationManager authenticationManager(
                AuthenticationConfiguration authConfig) throws Exception {
            return authConfig.getAuthenticationManager();
        }

        @Bean
        CorsConfigurationSource corsConfigurationSource() {
            CorsConfiguration configuraton = new CorsConfiguration();
            configuraton.setAllowedOrigins(List.of("http://localhost:3000",
                    "https://surprises.world")); // allows React to access the API from
            // origin on port 3000. Change accordingly
            configuraton.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE"));
            configuraton.setAllowCredentials(true);
            configuraton.addAllowedHeader("*");
            UrlBasedCorsConfigurationSource source =
                    new UrlBasedCorsConfigurationSource();
            source.registerCorsConfiguration("/**", configuraton);
            return source;
        }
    }

