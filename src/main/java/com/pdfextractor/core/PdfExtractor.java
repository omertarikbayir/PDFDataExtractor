package com.pdfextractor.core;

import com.pdfextractor.ocr.OcrProcessor;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.rendering.PDFRenderer;
import org.apache.pdfbox.text.PDFTextStripper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

@Component
/**
 * High-performance PDF text extraction with OCR fallback support.
 */
public class PdfExtractor {

    private static final Logger log = LoggerFactory.getLogger(PdfExtractor.class);
    private final OcrProcessor ocr = new OcrProcessor();

    public String extractText(File pdfFile) throws IOException {
        log.info("Starting PDF extraction: {}", pdfFile.getName());
        try (PDDocument document = PDDocument.load(pdfFile)) {
            PDFTextStripper stripper = new PDFTextStripper();
            String text = stripper.getText(document);
            if (text.trim().isEmpty()) {
                // OCR fallback for scanned PDFs
                PDFRenderer renderer = new PDFRenderer(document);
                BufferedImage image = renderer.renderImage(0);
                return ocr.performOcr(image);
            }
            return text;
        }
    }
}