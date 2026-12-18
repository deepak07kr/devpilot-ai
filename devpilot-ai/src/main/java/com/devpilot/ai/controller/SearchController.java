package com.devpilot.ai.controller;

import com.devpilot.ai.dto.SearchRequestDto;
import com.devpilot.ai.dto.SearchResultDto;
import com.devpilot.ai.service.SearchService;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/search")
public class SearchController {

    private final SearchService searchService;

    public SearchController(SearchService searchService) {
        this.searchService = searchService;
    }

    @PostMapping
    public List<SearchResultDto> search(
            @RequestBody SearchRequestDto request) {

        if (request.getQuery() == null ||
                request.getQuery().isBlank()) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Search query cannot be empty"
            );
        }

        if (request.getTopK() < 1 || request.getTopK() > 20) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "topK must be between 1 and 20"
            );
        }

        return searchService.search(
                request.getQuery(),
                request.getTopK()
        );
    }
}