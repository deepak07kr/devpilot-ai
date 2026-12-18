
package com.devpilot.ai.dto;

public class ChunkRequest {

    private String fileName;
    private String text;

    public ChunkRequest() {
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}
