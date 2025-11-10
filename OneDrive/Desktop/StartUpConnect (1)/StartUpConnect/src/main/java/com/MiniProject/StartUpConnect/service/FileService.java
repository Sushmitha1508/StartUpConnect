package com.MiniProject.StartUpConnect.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
public class FileService {

    private static final String UPLOAD_DIR = "uploads/";

    public FileService() {
        try {
            Path uploadPath = Paths.get(UPLOAD_DIR);
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }
        } catch (IOException e) {
            throw new RuntimeException("Could not create upload directory: " + UPLOAD_DIR, e);
        }
    }

    public String uploadFile(MultipartFile file) throws IOException {
        // 1. Validate file
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("File is empty or null");
        }

        // 2. Sanitize filename (optional but safe)
        String originalName = file.getOriginalFilename();
        if (originalName == null || originalName.contains("..") || originalName.contains("/")) {
            throw new IllegalArgumentException("Invalid file name");
        }

        // 3. Generate unique filename
        String fileExtension = "";
        int dotIndex = originalName.lastIndexOf('.');
        if (dotIndex > 0 && dotIndex < originalName.length() - 1) {
            fileExtension = originalName.substring(dotIndex); // includes dot
        }

        String fileName = UUID.randomUUID().toString() + fileExtension;
        Path filePath = Paths.get(UPLOAD_DIR).resolve(fileName);

        // 4. Copy with REPLACE if exists
        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

        // 5. Return accessible URL
        return "/uploads/" + fileName;
    }
}