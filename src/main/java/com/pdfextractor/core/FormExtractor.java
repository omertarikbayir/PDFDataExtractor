package com.pdfextractor.core;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@Component
public class FormExtractor {

    public Map<String, String> extractFormFields(File pdfFile) throws IOException {
        Map<String, String> fields = new HashMap<>();
        try (PDDocument document = PDDocument.load(pdfFile)) {
            PDAcroForm acroForm = document.getDocumentCatalog().getAcroForm();
            if (acroForm != null) {
                acroForm.getFields().forEach(field -> 
                    fields.put(field.getFullyQualifiedName(), field.getValueAsString()));
            }
        }
        return fields;
    }
}