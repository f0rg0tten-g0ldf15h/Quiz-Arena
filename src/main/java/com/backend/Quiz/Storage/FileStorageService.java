
package com.backend.Quiz.Storage;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.Files;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.UUID;

@Service
public class FileStorageService {

    private final Path storageLocation;

    public FileStorageService(
            @Value("${app.storage.location}") String location) {

        this.storageLocation = Paths.get(location)
                .toAbsolutePath()
                .normalize();
    }

    public Resource loadFile(String filePath) throws Exception {

        Path file = storageLocation.resolve(filePath)
                .normalize();

        if (!file.startsWith(storageLocation)) {
            throw new SecurityException("Invalid file path");
        }

        if (!Files.exists(file) || !Files.isRegularFile(file)) {
            throw new RuntimeException("File not found");
        }

        Resource resource = new UrlResource(file.toUri());

        if (!resource.exists() || !resource.isReadable()) {
            throw new RuntimeException("File cannot be read");
        }
        return resource;
    }


    public String saveFile(MultipartFile file, String folder) throws IOException {

        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("File cannot be empty");
        }

        String originalName = file.getOriginalFilename();

        String extension = "";

        if (originalName != null && originalName.contains(".")) {
            extension = originalName.substring(originalName.lastIndexOf("."));
        }

        String filename = UUID.randomUUID() + extension;

        Path folderPath = storageLocation.resolve(folder).normalize();

        if (!folderPath.startsWith(storageLocation)) {
            throw new SecurityException("Invalid folder path");
        }

        Files.createDirectories(folderPath);

        Path destination = folderPath.resolve(filename).normalize();

        file.transferTo(destination);

        return folder + "/" + filename;
    }

    public void deleteFile(String filePath) throws IOException {

        Path file = storageLocation.resolve(filePath).normalize();

        if (!file.startsWith(storageLocation)) {
            throw new SecurityException("Invalid file path");
        }

        Files.deleteIfExists(file);
    }

    public String getContentType(String filePath) throws IOException {
        Path file = storageLocation.resolve(filePath).normalize();

        if (!file.startsWith(storageLocation)) {
            throw new SecurityException("Invalid file path");
        }

        return Files.probeContentType(file);
    }
}
