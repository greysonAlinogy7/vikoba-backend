package com.vikoba.vikoba_backend.repository;

import com.vikoba.vikoba_backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
    User findUserByNidaNumber(String nidaNumber);
}


