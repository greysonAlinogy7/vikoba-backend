package com.vikoba.vikoba_backend.service.impl;

import com.vikoba.vikoba_backend.entity.User;
import org.springframework.security.core.userdetails.UserDetailsService;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface IUserService extends UserDetailsService {
    public List<User> getAllUsers();
    public Optional<User> findUserById(UUID id);
    public User saveUser(User user);
    public User findUserByNidaNumber(String nidaNumber);
    public void deleteUser(UUID id);
    public User updateUser(String nidaNumber, User user);
}
