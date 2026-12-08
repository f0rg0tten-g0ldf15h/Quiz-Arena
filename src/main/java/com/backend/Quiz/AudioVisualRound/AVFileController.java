
package com.backend.Quiz.AudioVisualRound;

import com.backend.Quiz.Storage.FileStorageService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.file.Files;

@RestController
@RequestMapping("/api/audio-visual")
public class AVFileController {

    private final FileStorageService fileStorageService;

    public AVFileController(FileStorageService fileStorageService) {
        this.fileStorageService = fileStorageService;
    }

    @GetMapping("/file/**")
    public ResponseEntity<Resource> getFile(HttpServletRequest request) throws Exception {
        String filePath = request.getRequestURI()
                .substring(request.getRequestURI().indexOf("/file/") + 6);

        Resource resource = fileStorageService.loadFile(filePath);

        String contentType = Files.probeContentType(resource.getFile().toPath());

        if (contentType == null) {
            contentType = "application/octet-stream";
        }

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(contentType))
                .body(resource);
    }
}
