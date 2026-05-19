package com.pdfextractor.exporter;

import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonExporter {

    private final ObjectMapper mapper = new ObjectMapper();

    public String toJson(Object data) throws Exception {
        return mapper.writeValueAsString(data);
    }
}