
package com.devpilot.ai.controller;

import com.devpilot.ai.dto.DocumentResponse;
import com.devpilot.ai.service.DocumentService;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/documents")
public class DocumentController {

    private final DocumentService documentService;

    public DocumentController(DocumentService documentService) {
        this.documentService = documentService;
    }

    @PostMapping("/upload")
    public DocumentResponse uploadDocument(
            @RequestParam("file") MultipartFile file
    ) throws IOException {

        return documentService.extractText(file);
    }
}
