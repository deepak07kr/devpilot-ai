
package com.devpilot.ai.dto;

import java.util.List;

public class DocumentResponse {

    private String fileName;
    private String contentType;
    private int characterCount;
    private String extractedText;
    private List<ChunkResponse> chunks;

    public DocumentResponse(
            String fileName,
            String contentType,
            int characterCount,
            String extractedText,
            List<ChunkResponse> chunks) {

        this.fileName = fileName;
        this.contentType = contentType;
        this.characterCount = characterCount;
        this.extractedText = extractedText;
        this.chunks = chunks;
    }

    public String getFileName() {
        return fileName;
    }

    public String getContentType() {
        return contentType;
    }

    public int getCharacterCount() {
        return characterCount;
    }

    public String getExtractedText() {
        return extractedText;
    }

    public List<ChunkResponse> getChunks() {
        return chunks;
    }
}
