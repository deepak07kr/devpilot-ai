
package com.devpilot.ai.service;

import com.devpilot.ai.dto.ChunkResponse;
import com.devpilot.ai.dto.DocumentResponse;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.rendering.PDFRenderer;
import org.apache.pdfbox.rendering.ImageType;
import org.apache.pdfbox.text.PDFTextStripper;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Service
public class DocumentService {

    private final ChunkingService chunkingService;
    private final DocumentStorageService documentStorageService;

    private static final String TESSERACT_PATH =
            "C:\\Program Files\\Tesseract-OCR\\tesseract.exe";

    private static final String TESSDATA_PATH =
            "C:\\Program Files\\Tesseract-OCR\\tessdata";

    public DocumentService(
            ChunkingService chunkingService,
            DocumentStorageService documentStorageService) {

        this.chunkingService = chunkingService;
        this.documentStorageService = documentStorageService;
    }

    public DocumentResponse extractText(MultipartFile file) throws IOException {

        if (file == null || file.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Please upload a valid file"
            );
        }

        String fileName = file.getOriginalFilename();

        if (fileName == null || fileName.isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "File name is missing"
            );
        }

        String extractedText;

        if (fileName.toLowerCase().endsWith(".pdf")) {
            extractedText = extractPdfText(file);
        } else if (fileName.toLowerCase().endsWith(".txt")) {
            extractedText = new String(
                    file.getBytes(),
                    StandardCharsets.UTF_8
            );
        } else {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Only PDF and TXT files are supported"
            );
        }

        extractedText = cleanText(extractedText);

        if (!hasUsableText(extractedText)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "No readable text found in the document"
            );
        }

        List<ChunkResponse> chunks =
                chunkingService.splitText(fileName, extractedText);

        List<String> chunkTexts = chunks.stream()
                .map(ChunkResponse::getContent)
                .toList();

        int storedChunks =
                documentStorageService.storeChunks(fileName, chunkTexts);

        System.out.println(
                "Successfully stored " + storedChunks + " chunks"
        );

        return new DocumentResponse(
                fileName,
                file.getContentType(),
                extractedText.length(),
                extractedText,
                chunks
        );
    }

    private String extractPdfText(MultipartFile file) throws IOException {

        StringBuilder extractedText = new StringBuilder();

        try (PDDocument document = Loader.loadPDF(file.getBytes())) {

            PDFTextStripper stripper = new PDFTextStripper();
            PDFRenderer renderer = new PDFRenderer(document);

            for (int page = 1; page <= document.getNumberOfPages(); page++) {

                stripper.setStartPage(page);
                stripper.setEndPage(page);

                String pageText = stripper.getText(document);

                extractedText.append("--- Page ")
                        .append(page)
                        .append(" ---\n");

                if (hasUsableText(pageText)) {

                    extractedText.append(pageText);

                } else {

                    System.out.println(
                            "Starting OCR for page " + page
                    );

                    BufferedImage image = renderer.renderImageWithDPI(
                            page - 1,
                            300,
                            ImageType.RGB
                    );

                    extractedText.append(
                            extractUsingTesseract(image)
                    );
                }

                extractedText.append("\n");
            }
        }

        return extractedText.toString();
    }

    private String extractUsingTesseract(
            BufferedImage image) throws IOException {

        File tesseract = new File(TESSERACT_PATH);
        File tessdata = new File(TESSDATA_PATH);

        if (!tesseract.exists()) {
            throw new IOException("Tesseract executable not found");
        }

        if (!new File(tessdata, "eng.traineddata").exists()) {
            throw new IOException("English OCR data not found");
        }

        Path tempDirectory = Files.createTempDirectory("devpilot-ocr-");

        try {

            Path imagePath = tempDirectory.resolve("page.png");
            Path outputBase = tempDirectory.resolve("ocr-output");
            Path errorLog = tempDirectory.resolve("tesseract.log");
            Path outputText = tempDirectory.resolve("ocr-output.txt");

            ImageIO.write(image, "png", imagePath.toFile());

            ProcessBuilder processBuilder = new ProcessBuilder(
                    TESSERACT_PATH,
                    imagePath.toString(),
                    outputBase.toString(),
                    "-l",
                    "eng+hin",
                    "--tessdata-dir",
                    TESSDATA_PATH
            );

            processBuilder.redirectErrorStream(true);
            processBuilder.redirectOutput(errorLog.toFile());

            Process process = processBuilder.start();

            boolean completed = process.waitFor(
                    2,
                    TimeUnit.MINUTES
            );

            if (!completed) {
                process.destroyForcibly();
                throw new IOException("OCR process timed out");
            }

            if (process.exitValue() != 0) {
                String error = Files.exists(errorLog)
                        ? Files.readString(errorLog)
                        : "Unknown Tesseract error";

                throw new IOException("OCR failed: " + error);
            }

            if (!Files.exists(outputText)) {
                throw new IOException("OCR output file was not created");
            }

            return Files.readString(outputText, StandardCharsets.UTF_8);

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
            throw new IOException("OCR process was interrupted", e);

        } finally {

            try (var paths = Files.walk(tempDirectory)) {
                paths.sorted(Comparator.reverseOrder())
                        .map(Path::toFile)
                        .forEach(File::delete);
            }
        }
    }

    private String cleanText(String text) {

        if (text == null) {
            return "";
        }

        return text.replaceAll("[\\p{Cc}&&[^\\n\\t\\r]]", "")
                .trim();
    }

    private boolean hasUsableText(String text) {

        if (text == null || text.isBlank()) {
            return false;
        }

        long count = text.codePoints()
                .filter(Character::isLetterOrDigit)
                .count();

        return count >= 10;
    }
}
