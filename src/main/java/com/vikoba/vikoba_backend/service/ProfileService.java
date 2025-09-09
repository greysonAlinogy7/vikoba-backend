package com.vikoba.vikoba_backend.service;

import com.vikoba.vikoba_backend.entity.Image;
import com.vikoba.vikoba_backend.entity.Profile;
import com.vikoba.vikoba_backend.repository.ImageRepository;
import com.vikoba.vikoba_backend.repository.ProfileRepository;

import com.vikoba.vikoba_backend.service.impl.IProfile;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ProfileService implements IProfile {
    private final ProfileRepository profileRepository;
    private final ImageRepository imageRepository;

    public ProfileService(ProfileRepository profileRepository, ImageRepository imageRepository) {
        this.profileRepository = profileRepository;
        this.imageRepository = imageRepository;
    }


    @Override
    public Profile saveProfile(UUID id, Profile profile) {
        if (profile == null) {
            throw new IllegalArgumentException("profile can not be null");
        }


        Optional<Image> imageOptional = imageRepository.findById(id);
        Image image = imageOptional.orElse(null);
        profile.setImage(image);

        try {
            return  profileRepository.save(profile);

        } catch (DataAccessException e) {
            throw new RuntimeException("Failed to save profile" + e.getMessage());
        }

    }

    @Override
    public List<Profile> getAll() {
        return profileRepository.findAll();
    }


    @Transactional(readOnly = true)
    @Override
    public Optional<Profile> getProfileById(UUID id) {
        return profileRepository.findProfileById(id);
    }
}
