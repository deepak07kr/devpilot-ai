
package com.devpilot.ai.controller;

import com.devpilot.ai.dto.ChatRequest;
import com.devpilot.ai.dto.ChatResponse;
import com.devpilot.ai.service.ChatService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping
    public ChatResponse chat(@Valid @RequestBody ChatRequest request) {

        String answer = chatService.generateResponse(request.message());

        return new ChatResponse(answer);
    }
}
