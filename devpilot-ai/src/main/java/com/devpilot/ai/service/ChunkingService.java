
package com.devpilot.ai.service;

import com.devpilot.ai.dto.ChunkResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ChunkingService {

    private static final int CHUNK_SIZE = 1000;
    private static final int CHUNK_OVERLAP = 200;

    public List<ChunkResponse> splitText(String fileName, String text) {

        List<ChunkResponse> chunks = new ArrayList<>();

        if (text == null || text.isBlank()) {
            return chunks;
        }

        int start = 0;
        int chunkIndex = 0;

        while (start < text.length()) {

            int end = Math.min(
                    start + CHUNK_SIZE,
                    text.length()
            );

            if (end < text.length()) {

                int lastSpace = text.lastIndexOf(' ', end);

                if (lastSpace > start) {
                    end = lastSpace;
                }
            }

            String content = text.substring(start, end).trim();

            if (!content.isEmpty()) {

                chunks.add(
                        new ChunkResponse(
                                chunkIndex,
                                fileName,
                                content.length(),
                                content
                        )
                );

                chunkIndex++;
            }

            if (end >= text.length()) {
                break;
            }

            int nextStart = end - CHUNK_OVERLAP;

            if (nextStart <= start) {
                nextStart = end;
            }

            start = nextStart;
        }

        return chunks;
    }
}
