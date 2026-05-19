package com.pdfextractor.batch;

import com.pdfextractor.core.PdfExtractor;
import org.springframework.stereotype.Component;

import java.io.File;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

@Component
public class BatchProcessor {

    private final PdfExtractor extractor = new PdfExtractor();

    public List<String> processBatch(List<File> pdfFiles) {
        return pdfFiles.stream()
            .map(file -> CompletableFuture.supplyAsync(() -> {
                try {
                    return extractor.extractText(file);
                } catch (Exception e) {
                    return "Error: " + e.getMessage();
                }
            }))
            .map(CompletableFuture::join)
            .collect(Collectors.toList());
    }
}
                })
                .collect(Collectors.toList());
        } finally {
            executor.shutdown();
        }
    }
}