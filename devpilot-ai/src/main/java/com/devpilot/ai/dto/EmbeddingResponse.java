package com.devpilot.ai.dto;

public class EmbeddingResponse {

    private String text;
    private int dimensions;
    private float[] embedding;

    public EmbeddingResponse(String text, float[] embedding) {
        this.text = text;
        this.dimensions = embedding.length;
        this.embedding = embedding;
    }

    public String getText() {
        return text;
    }

    public int getDimensions() {
        return dimensions;
    }

    public float[] getEmbedding() {
        return embedding;
    }
}