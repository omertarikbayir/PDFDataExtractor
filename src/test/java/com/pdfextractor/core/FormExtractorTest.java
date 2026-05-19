package com.pdfextractor.core;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class FormExtractorTest {

    @Test
    void formExtractorShouldBeInstantiable() {
        FormExtractor extractor = new FormExtractor();
        assertNotNull(extractor);
    }
}