package com.devpilot.ai.dto;

public class SearchResultDto {

    private String content;
    private String fileName;
    private int chunkIndex;

    public SearchResultDto(
            String content,
            String fileName,
            int chunkIndex) {

        this.content = content;
        this.fileName = fileName;
        this.chunkIndex = chunkIndex;
    }

    public String getContent() {
        return content;
    }

    public String getFileName() {
        return fileName;
    }

    public int getChunkIndex() {
        return chunkIndex;
    }
}