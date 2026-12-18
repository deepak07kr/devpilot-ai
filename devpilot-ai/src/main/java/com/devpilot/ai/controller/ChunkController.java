
package com.devpilot.ai.controller;

import com.devpilot.ai.dto.ChunkRequest;
import com.devpilot.ai.dto.ChunkResponse;
import com.devpilot.ai.service.ChunkingService;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/chunks")
public class ChunkController {

    private final ChunkingService chunkingService;

    public ChunkController(ChunkingService chunkingService) {
        this.chunkingService = chunkingService;
    }

    @PostMapping
    public List<ChunkResponse> createChunks(
            @RequestBody ChunkRequest request) {

        if (request.getText() == null || request.getText().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Document text cannot be empty"
            );
        }

        return chunkingService.splitText(
                request.getFileName(),
                request.getText()
        );
    }
}
