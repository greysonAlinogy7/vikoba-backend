package com.vikoba.vikoba_backend.repository;

import com.vikoba.vikoba_backend.entity.Profile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ProfileRepository extends JpaRepository<Profile, UUID> {
    Optional<Profile> findProfileById(UUID id);
}
