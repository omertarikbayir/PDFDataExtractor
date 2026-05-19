package com.pdfextractor.exporter;

import com.opencsv.CSVWriter;

import java.io.StringWriter;
import java.util.List;

public class CsvExporter {

    public String toCsv(List<List<String>> data) {
        StringWriter writer = new StringWriter();
        try (CSVWriter csv = new CSVWriter(writer)) {
            data.forEach(csv::writeNext);
        }
        return writer.toString();
    }
}