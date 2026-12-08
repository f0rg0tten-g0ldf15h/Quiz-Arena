
package com.backend.Quiz.Storage;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.Files;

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
}
