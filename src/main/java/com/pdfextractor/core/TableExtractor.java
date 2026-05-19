package com.pdfextractor.core;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.stereotype.Component;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Component
public class TableExtractor {

    public List<List<String>> extractTables(File pdfFile) {
        List<List<String>> tables = new ArrayList<>();
        try (PDDocument doc = PDDocument.load(pdfFile)) {
            PDFTextStripper stripper = new PDFTextStripper();
            String fullText = stripper.getText(doc);
            
            String[] lines = fullText.split("\n");
            List<String> currentTable = new ArrayList<>();
            
            for (String line : lines) {
                if (line.trim().length() > 8 && line.split("\\s{2,}").length >= 3) {
                    currentTable.add(line.trim());
                } else if (!currentTable.isEmpty()) {
                    tables.add(new ArrayList<>(currentTable));
                    currentTable.clear();
                }
            }
            if (!currentTable.isEmpty()) {
                tables.add(currentTable);
            }
        } catch (Exception ignored) {}
        return tables;
    }
}