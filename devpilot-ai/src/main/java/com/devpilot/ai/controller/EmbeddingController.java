package com.devpilot.ai.controller;

import com.devpilot.ai.dto.EmbeddingRequest;
import com.devpilot.ai.dto.EmbeddingResponse;
import com.devpilot.ai.service.EmbeddingService;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/embeddings")
public class EmbeddingController {

    private final EmbeddingService embeddingService;

    public EmbeddingController(EmbeddingService embeddingService) {
        this.embeddingService = embeddingService;
    }

    @PostMapping
    public EmbeddingResponse generateEmbedding(
            @RequestBody EmbeddingRequest request) {

        if (request.getText() == null || request.getText().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Text cannot be empty"
            );
        }

        float[] embedding =
                embeddingService.generateEmbedding(request.getText());

        return new EmbeddingResponse(request.getText(), embedding);
    }
}