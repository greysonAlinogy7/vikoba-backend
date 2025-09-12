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

            user.setPassword(passwordEncoder.encode(user.getPassword()));



        return userRepository.save(user);
    }

    @Override
    @Transactional(readOnly = true)
    public User findUserByNidaNumber(String nidaNumber) {
        return userRepository.findUserByNida(nidaNumber);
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
        User existingUser = userRepository.findUserByNida(nidaNumber);
        if (existingUser != null) {
            existingUser.setId(user.getId());
            existingUser.setEmail(user.getEmail());
            existingUser.setUsername(user.getUsername());
            existingUser.setPhone(user.getPhone());
            existingUser.setNida(user.getNida());
            existingUser.setRegistration(user.getRegistration());
            existingUser.setPassword(user.getPassword());

        }
        return existingUser;

    }


}
