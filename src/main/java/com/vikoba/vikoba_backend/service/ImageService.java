package com.vikoba.vikoba_backend.service;

import com.vikoba.vikoba_backend.entity.Image;
import com.vikoba.vikoba_backend.repository.ImageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.UUID;

@Service
public class ImageService {

    @Autowired
    private ImageRepository imageRepository;

    public Image saveImage(MultipartFile file) throws IOException {
        if (file.isEmpty()) {
            throw new IllegalArgumentException("No file uploaded");
        }
        byte[] data = file.getBytes();
        String name = file.getOriginalFilename();
        String type = file.getContentType();

        Image image = new Image(name, type, data);
        return imageRepository.save(image);
    }

    public Image getImage(UUID id) {
        return imageRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Image not found"));
    }
}