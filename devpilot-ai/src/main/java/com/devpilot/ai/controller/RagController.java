package com.devpilot.ai.controller;

import com.devpilot.ai.dto.RagRequest;
import com.devpilot.ai.dto.RagResponse;
import com.devpilot.ai.service.RagService;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/rag")
public class RagController {

    private final RagService ragService;

    public RagController(RagService ragService) {
        this.ragService = ragService;
    }

    @PostMapping("/chat")
    public RagResponse chat(@RequestBody RagRequest request) {

        if (request.getQuestion() == null ||
                request.getQuestion().isBlank()) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Question cannot be empty"
            );
        }

        if (request.getTopK() < 1 || request.getTopK() > 20) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "topK must be between 1 and 20"
            );
        }

        return ragService.generateAnswer(
                request.getQuestion(),
                request.getTopK()
        );
    }
}