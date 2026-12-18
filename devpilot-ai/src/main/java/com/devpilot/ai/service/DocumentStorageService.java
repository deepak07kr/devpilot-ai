
package com.devpilot.ai.service;

import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class DocumentStorageService {

    private final VectorStore vectorStore;

    public DocumentStorageService(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    public int storeChunks(String fileName, List<String> chunks) {

        List<Document> documents = new ArrayList<>();

        for (int i = 0; i < chunks.size(); i++) {

            Document document = new Document(
                    chunks.get(i),
                    Map.of(
                            "fileName", fileName,
                            "chunkIndex", i
                    )
            );

            documents.add(document);
        }

        if (!documents.isEmpty()) {
            vectorStore.add(documents);
        }

        return documents.size();
    }
}
