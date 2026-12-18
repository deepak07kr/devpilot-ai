
package com.devpilot.ai.dto;

public class ChunkResponse {

    private int chunkIndex;
    private String fileName;
    private int characterCount;
    private String content;

    public ChunkResponse(int chunkIndex, String fileName,
                         int characterCount, String content) {
        this.chunkIndex = chunkIndex;
        this.fileName = fileName;
        this.characterCount = characterCount;
        this.content = content;
    }

    public int getChunkIndex() {
        return chunkIndex;
    }

    public String getFileName() {
        return fileName;
    }

    public int getCharacterCount() {
        return characterCount;
    }

    public String getContent() {
        return content;
    }
}
