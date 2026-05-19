package com.pdfextractor.core;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIf;

import java.io.File;

import static org.junit.jupiter.api.Assertions.*;

class PdfExtractorTest {

    @Test
    @EnabledIf("samplePdfExists")
    void shouldExtractTextFromValidPdf() throws Exception {
        PdfExtractor extractor = new PdfExtractor();
        File sample = new File("src/test/resources/sample.pdf");

        String result = extractor.extractText(sample);
        assertNotNull(result);
        assertFalse(result.isBlank());
    }

    static boolean samplePdfExists() {
        return new File("src/test/resources/sample.pdf").exists();
    }
}