package com.vikoba.vikoba_backend.service;

import com.vikoba.vikoba_backend.entity.User;
import com.vikoba.vikoba_backend.repository.UserRepository;
import com.vikoba.vikoba_backend.service.impl.IUserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class UserService implements IUserService {

    private static final Logger logger = LoggerFactory.getLogger(UserService.class);

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional(readOnly = true)
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<User> findUserById(UUID id) {
        return userRepository.findById(id);
    }

    @Override
    @Transactional
    public User saveUser(User user) {
        if (user.getId() != null && userRepository.existsById(user.getId())) {
            throw new RuntimeException("User with ID " + user.getId() + " already exists");
        }
        if (user.getPassword() != null) {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
        }
        logger.info("Saving new user: {}", user.getEmail());
        return userRepository.save(user);
    }

    @Override
    @Transactional(readOnly = true)
    public User findUserByNidaNumber(String nidaNumber) {
        return userRepository.findUserByNidaNumber(nidaNumber);
    }

    @Override
    @Transactional
    public void deleteUser(UUID id) {
        if (!userRepository.existsById(id)) {
            throw new RuntimeException("User with ID " + id + " not found");
        }
        logger.info("Deleting user with ID: {}", id);
        userRepository.deleteById(id);
    }

    @Override
    @Transactional
    public User updateUser(String nidaNumber, User user) {
        User existingUser = userRepository.findUserByNidaNumber(nidaNumber);
        if (existingUser == null) {
            throw new RuntimeException("User with NIDA number " + nidaNumber + " not found");
        }
        if (user.getEmail() != null) existingUser.setEmail(user.getEmail());
        if (user.getUsername() != null) existingUser.setUsername(user.getUsername());
        if (user.getPhone_number() != null) existingUser.setPhone_number(user.getPhone_number());
        if (user.getNidaNumber() != null) existingUser.setNidaNumber(user.getNidaNumber());
        if (user.getRegistration_number() != null) existingUser.setRegistration_number(user.getRegistration_number());
        if (user.getPassword() != null) {
            existingUser.setPassword(passwordEncoder.encode(user.getPassword()));
        }
        logger.info("Updating user with NIDA: {}", nidaNumber);
        return userRepository.save(existingUser);
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<User> userOpt = userRepository.findByEmail(username);
        if (userOpt.isEmpty()) {
            throw new UsernameNotFoundException("User not found with email: " + username);
        }

        User userInfo = userOpt.get();

        // Convert comma-separated roles into authorities
        Collection<GrantedAuthority> authorities = Arrays.stream(userInfo.getRoles().split(","))
                .map(String::trim)
                .filter(role -> !role.isEmpty())
                .map(SimpleGrantedAuthority::new)  // ✅ No "ROLE_" prefix
                .collect(Collectors.toList());

        return new org.springframework.security.core.userdetails.User(
                userInfo.getEmail(),
                userInfo.getPassword(),
                true,  // enabled
                true,  // accountNonExpired
                true,  // credentialsNonExpired
                true,  // accountNonLocked
                authorities
        );
    }
}
