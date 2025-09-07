package com.vikoba.vikoba_backend.service.impl;

import com.vikoba.vikoba_backend.entity.Image;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

public interface IImageService {
    public Image saveImage(MultipartFile file);
    public Image getImage(UUID id);
}
