package com.vikoba.vikoba_backend.service;

import com.vikoba.vikoba_backend.entity.User;
import com.vikoba.vikoba_backend.repository.UserRepository;
import com.vikoba.vikoba_backend.service.impl.IUserService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class UserService implements IUserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public List<User> getAllUser() {
        return userRepository.findAll();
    }

    @Override
    public Optional<User> findUserById(UUID id) {
        return userRepository.findById(id);
    }

    @Override
    public User saveUser(User user) {
        if (user.getId() != null && userRepository.existsById(user.getId())) {
            throw new RuntimeException("User with ID " + user.getId() + " already exists");
        }
        return userRepository.save(user);
    }

    @Override
    public User findUserByNidaNumber(String nidaNumber) {
        return userRepository.findUserByNidaNumber(nidaNumber);
    }

    @Override
    public void deleteUser(UUID id) {
        userRepository.deleteById(id);
    }

    @Override
    public User updateUser(String nidaNumber, User user) {
        User existingUser = userRepository.findUserByNidaNumber(nidaNumber);

        if (existingUser == null) {
            throw new RuntimeException("User with NIDA number " + nidaNumber + " not found");
        }
        existingUser.setEmail(user.getEmail());
        existingUser.setUsername(user.getUsername());
        existingUser.setPhone_number(user.getPhone_number());
        existingUser.setNidaNumber(user.getNidaNumber());
        existingUser.setRegistration_number(user.getRegistration_number());
        existingUser.setPassword(user.getPassword());
        return userRepository.save(existingUser);
    }
}