package com.devpilot.ai.dto;

import java.util.List;

public class RagResponse {

    private String question;
    private String answer;
    private List<SearchResultDto> sources;

    public RagResponse(
            String question,
            String answer,
            List<SearchResultDto> sources) {

        this.question = question;
        this.answer = answer;
        this.sources = sources;
    }

    public String getQuestion() {
        return question;
    }

    public String getAnswer() {
        return answer;
    }

    public List<SearchResultDto> getSources() {
        return sources;
    }
}