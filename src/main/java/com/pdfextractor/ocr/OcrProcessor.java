package com.pdfextractor.ocr;

import net.sourceforge.tess4j.Tesseract;
import net.sourceforge.tess4j.TesseractException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.awt.image.BufferedImage;

@Component
public class OcrProcessor {

    private final Tesseract tesseract;

    public OcrProcessor(
            @Value("${tesseract.datapath:tessdata}") String datapath,
            @Value("${tesseract.language:tur+eng}") String language) {
        tesseract = new Tesseract();
        tesseract.setDatapath(datapath);
        tesseract.setLanguage(language);
    }

    public String performOcr(BufferedImage image) throws TesseractException {
        return tesseract.doOCR(image);
    }
}