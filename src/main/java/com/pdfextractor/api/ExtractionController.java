package com.pdfextractor.api;

import com.pdfextractor.batch.BatchProcessor;
import com.pdfextractor.core.PdfExtractor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/pdf")
public class ExtractionController {

    private final PdfExtractor extractor;
    private final BatchProcessor batchProcessor;

    public ExtractionController(PdfExtractor extractor, BatchProcessor batchProcessor) {
        this.extractor = extractor;
        this.batchProcessor = batchProcessor;
    }

    @PostMapping("/extract")
    public String extract(@RequestParam("file") MultipartFile file) throws IOException {
        File temp = File.createTempFile("upload", ".pdf");
        file.transferTo(temp);
        return extractor.extractText(temp);
    }

    @PostMapping("/batch")
    public List<String> batchExtract(@RequestParam("files") List<MultipartFile> files) {
        List<File> tempFiles = files.stream().map(f -> {
            try {
                File temp = File.createTempFile("batch", ".pdf");
                f.transferTo(temp);
                return temp;
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }).collect(Collectors.toList());
        return batchProcessor.processBatch(tempFiles);
    }
}