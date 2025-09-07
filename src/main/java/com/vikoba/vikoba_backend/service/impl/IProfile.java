package com.vikoba.vikoba_backend.service.impl;

import com.vikoba.vikoba_backend.entity.Profile;

import java.util.List;
import java.util.UUID;

public interface IProfile {
    public Profile saveProfile(UUID id, Profile profile);
    public List<Profile> getAll();
}
