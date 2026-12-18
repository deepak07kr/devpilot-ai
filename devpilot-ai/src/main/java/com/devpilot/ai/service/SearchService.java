package com.devpilot.ai.service;

import com.devpilot.ai.dto.SearchResultDto;

import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class SearchService {

    private final VectorStore vectorStore;

    public SearchService(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    public List<SearchResultDto> search(String query, int topK) {

        SearchRequest searchRequest = SearchRequest.builder()
                .query(query)
                .topK(topK)
                .build();

        List<Document> documents =
                vectorStore.similaritySearch(searchRequest);

        return documents.stream()
                .map(document -> {

                    Map<String, Object> metadata =
                            document.getMetadata();

                    String fileName = String.valueOf(
                            metadata.getOrDefault("fileName", "Unknown")
                    );

                    Object indexValue = metadata.get("chunkIndex");

                    int chunkIndex = indexValue instanceof Number
                            ? ((Number) indexValue).intValue()
                            : -1;

                    return new SearchResultDto(
                            document.getText(),
                            fileName,
                            chunkIndex
                    );
                })
                .toList();
    }
}