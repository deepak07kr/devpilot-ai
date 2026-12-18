package com.devpilot.ai.service;

import com.devpilot.ai.dto.RagResponse;
import com.devpilot.ai.dto.SearchResultDto;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RagService {

    private final SearchService searchService;
    private final ChatClient chatClient;

    public RagService(
            SearchService searchService,
            ChatClient.Builder builder) {

        this.searchService = searchService;
        this.chatClient = builder.build();
    }

    public RagResponse generateAnswer(String question, int topK) {

        List<SearchResultDto> sources =
                searchService.search(question, topK);

        if (sources.isEmpty()) {
            return new RagResponse(
                    question,
                    "I could not find relevant information in your uploaded documents.",
                    sources
            );
        }

        String context = sources.stream()
                .map(SearchResultDto::getContent)
                .collect(Collectors.joining("\n\n"));

        String prompt = """
                You are DevPilot AI, a document-based AI assistant.

                Answer the user's question using only the context provided below.

                If the answer is not available in the context,
                clearly say that the uploaded documents do not contain the answer.

                Do not invent information.

                Context:
                %s

                Question:
                %s

                Answer:
                """.formatted(context, question);

        String answer = chatClient.prompt()
                .user(prompt)
                .call()
                .content();

        return new RagResponse(question, answer, sources);
    }
}