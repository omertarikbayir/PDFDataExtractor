# PDF Data Extractor | PDF Veri Çıkarıcı

[![Java](https://img.shields.io/badge/Java-21-blue.svg)](https://openjdk.java.net/projects/jdk/21/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2-green.svg)](https://spring.io/projects/spring-boot)
[![PDFBox](https://img.shields.io/badge/PDFBox-3.0-orange.svg)](https://pdfbox.apache.org/)
[![Tesseract](https://img.shields.io/badge/Tesseract-OCR-red.svg)](https://github.com/tesseract-ocr/tesseract)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)

> 🇹🇷 Türkçe | 🇬🇧 English | Java 21 | Spring Boot 3.2 | PDFBox | Tesseract OCR

---

## 🇹🇷 Türkçe

### Proje Özeti

**PDF Data Extractor**, yüksek performanslı PDF ayrıştırma ve veri çıkarma platformudur. PDFBox ile metin ve tablo çıkarma, form alanı tanıma, taranmış PDF'ler için Tesseract OCR desteği ve paralel toplu işleme özellikleri sunar.

### Kullanım Senaryoları

- Fatura ve irsaliyelerden otomatik veri çıkarma
- Form doldurma sistemleri için PDF form alanı okuma
- Arşiv belgelerinden metin çıkarma ve indeksleme
- Taranmış evrakların OCR ile dijitalleştirilmesi
- Toplu PDF işleme ve veri aktarımı

### Kullanılan Teknolojiler

| Teknoloji | Amaç | Sürüm |
|-----------|------|-------|
| Java | Programlama dili | 21 (LTS) |
| Spring Boot | Çekirdek framework | 3.2 |
| PDFBox | PDF ayrıştırma | 3.0 |
| Tesseract | OCR (taranmış PDF'ler) | - |
| Maven | Bağımlılık yönetimi | - |
| JUnit | Test | 5.x |
| Docker | Konteynerleştirme | - |

### Proje Yapısı

```
PDFDataExtractor/
│   .gitignore
│   docker-compose.yml
│   Dockerfile
│   LICENSE
│   pom.xml
│   README.md
│
├───.github/
│   └───workflows/
│           ci.yml                     # CI/CD pipeline
│
├───.vscode/
│       settings.json
│
├───src/
│   ├───main/
│   │   ├───java/
│   │   │   └───com/pdfextractor/
│   │   │       ├───api/               # REST endpoint'leri
│   │   │       │       ExtractionController.java
│   │   │       │       GlobalExceptionHandler.java
│   │   │       │       PdfExtractorApplication.java
│   │   │       │       SecurityConfig.java
│   │   │       │
│   │   │       ├───batch/             # Paralel toplu işleme
│   │   │       │       BatchProcessor.java
│   │   │       │
│   │   │       ├───core/              # PDF ayrıştırma çekirdeği
│   │   │       │       FormExtractor.java
│   │   │       │       PdfExtractor.java
│   │   │       │       TableExtractor.java
│   │   │       │
│   │   │       ├───exporter/          # Dışa aktarma (JSON/XML/CSV)
│   │   │       │       CsvExporter.java
│   │   │       │       JsonExporter.java
│   │   │       │       XmlExporter.java
│   │   │       │
│   │   │       └───ocr/               # Tesseract OCR işlemcisi
│   │   │               OcrProcessor.java
│   │   │
│   │   └───resources/
│   │           application.properties
│   │
│   └───test/                          # Test katmanı
│       ├───java/.../core/
│       │       FormExtractorTest.java
│       │       PdfExtractorTest.java
│       │
│       └───resources/
│               sample.pdf
│
├───target/                            # Derleme çıktısı (.gitignore ile dışarıda)
│
└───tessdata/                          # Tesseract dil verileri (.gitignore ile dışarıda)
```

### Özellikler

| Özellik | Açıklama |
|---------|----------|
| ✅ **Metin ve Tablo Çıkarma** | PDFBox ile sayfalardan metin ve tablo yapısı çıkarma |
| ✅ **Form Alanı Tanıma** | PDF formlarındaki alanları ve değerleri okuma |
| ✅ **OCR Desteği** | Tesseract ile taranmış PDF'lerden metin çıkarma |
| ✅ **Paralel Toplu İşleme** | Birden fazla PDF'i aynı anda işleme |
| ✅ **Çoklu Dışa Aktarım** | JSON, XML, CSV formatlarında çıktı |
| ✅ **REST API** | OpenAPI (Swagger) dokümantasyonlu endpoint'ler |
| ✅ **Global Hata Yönetimi** | Merkezi exception handling |
| ✅ **Docker Desteği** | docker-compose ile tek komutta ayağa kaldırma |
| ✅ **CI/CD Pipeline** | GitHub Actions ile otomatik test ve build |

### Hızlı Başlangıç

#### 1. Projeyi Klonla

```bash
git clone https://github.com/omertarikbayir/PDFDataExtractor.git
cd PDFDataExtractor
```

#### 2. Maven ile Derle

```bash
mvn clean install
```

#### 3. Uygulamayı Çalıştır

**JAR olarak:**
```bash
java -jar target/pdf-data-extractor-1.0.0.jar
```

**Docker ile:**
```bash
docker-compose up --build
```

#### 4. API'ye Eriş

- API: `http://localhost:8080/api/v1/pdf/extract`
- Swagger UI: `http://localhost:8080/swagger-ui.html`

### API Kullanımı

**PDF gönderme (curl ile):**
```bash
curl -F "file=@ornek.pdf" http://localhost:8080/api/v1/pdf/extract
```

**Toplu PDF gönderme:**
```bash
curl -F "files=@dosya1.pdf" -F "files=@dosya2.pdf" http://localhost:8080/api/v1/pdf/batch-extract
```

**Yanıt formatı (JSON):**
```json
{
  "fileName": "ornek.pdf",
  "text": "Çıkarılan metin içeriği...",
  "tables": [
    {
      "rowCount": 5,
      "colCount": 3,
      "data": [["Hücre1", "Hücre2", "Hücre3"]]
    }
  ],
  "formFields": {
    "adi": "Ahmet",
    "soyadi": "Yılmaz",
    "tcNo": "12345678901"
  },
  "metadata": {
    "author": "John Doe",
    "creationDate": "2024-01-01"
  }
}
```

### Yapılandırma

`src/main/resources/application.properties`:

```properties
server.port=8080

# Tesseract OCR ayarları
tesseract.language=tur+eng
tesseract.datapath=./tessdata

# PDF işleme ayarları
pdf.max-file-size=10MB
pdf.batch-size=5
```

### Testleri Çalıştırma

```bash
mvn test
```

### Kullanım Örneği (Java)

```java
// PDF ayrıştırma servisi
@Service
public class ExtractionService {
    
    @Autowired
    private PdfExtractor pdfExtractor;
    
    @Autowired
    private TableExtractor tableExtractor;
    
    @Autowired
    private OcrProcessor ocrProcessor;
    
    public ExtractionResult extractPdf(MultipartFile file) {
        // Normal PDF ayrıştırma
        String text = pdfExtractor.extractText(file);
        List<Table> tables = tableExtractor.extractTables(file);
        
        // Taranmış PDF ise OCR ile dene
        if (text.isBlank()) {
            text = ocrProcessor.process(file);
        }
        
        return new ExtractionResult(text, tables);
    }
}
```

---

## 🇬🇧 English

### Project Summary

**PDF Data Extractor** is a high-performance PDF parsing and data extraction platform. It features text and table extraction with PDFBox, form field recognition, Tesseract OCR fallback for scanned PDFs, and parallel batch processing.

### Use Cases

- Automatic data extraction from invoices and dispatch notes
- PDF form field reading for form-filling systems
- Text extraction and indexing from archive documents
- Digitization of scanned documents with OCR
- Batch PDF processing and data transfer

### Technologies Used

| Technology | Purpose | Version |
|------------|---------|---------|
| Java | Programming language | 21 (LTS) |
| Spring Boot | Core framework | 3.2 |
| PDFBox | PDF parsing | 3.0 |
| Tesseract | OCR for scanned PDFs | - |
| Maven | Dependency management | - |
| JUnit | Testing | 5.x |
| Docker | Containerization | - |

### Features

| Feature | Description |
|---------|-------------|
| ✅ **Text & Table Extraction** | Extract text and table structures from PDFs |
| ✅ **Form Field Recognition** | Read PDF form fields and values |
| ✅ **OCR Support** | Tesseract-based text extraction from scanned PDFs |
| ✅ **Parallel Batch Processing** | Process multiple PDFs simultaneously |
| ✅ **Multi-format Export** | JSON, XML, CSV output formats |
| ✅ **REST API** | OpenAPI (Swagger) documented endpoints |
| ✅ **Global Error Handling** | Centralized exception handling |
| ✅ **Docker Support** | One-command startup with docker-compose |
| ✅ **CI/CD Pipeline** | Automated testing and building with GitHub Actions |

### Quick Start

```bash
# Clone repository
git clone https://github.com/omertarikbayir/PDFDataExtractor.git
cd PDFDataExtractor

# Build with Maven
mvn clean install

# Run with Docker
docker-compose up --build

# Run tests
mvn test
```

### API Usage

**Extract from single PDF:**
```bash
curl -F "file=@sample.pdf" http://localhost:8080/api/v1/pdf/extract
```

**Batch extraction:**
```bash
curl -F "files=@doc1.pdf" -F "files=@doc2.pdf" http://localhost:8080/api/v1/pdf/batch-extract
```

**Response (JSON):**
```json
{
  "fileName": "sample.pdf",
  "text": "Extracted text content...",
  "tables": [...],
  "formFields": {...},
  "metadata": {...}
}
```

---

## 📝 Notlar | Notes

- Bu proje **production-ready** seviyesinde tasarlanmıştır | This project is designed as **production-ready**
- OCR için `tessdata/` klasörüne **dil verileri** (ör: `tur.traineddata`, `eng.traineddata`) yerleştirilmelidir | Language data must be placed in `tessdata/` folder for OCR
- Büyük PDF'ler için **dosya boyutu limitlerini** yapılandırabilirsiniz | Configure file size limits for large PDFs

---

## 📄 Lisans | License

MIT License - detaylar için [LICENSE](LICENSE) dosyasına bakın | See [LICENSE](LICENSE) file for details.

---

**Ready for production use in document processing pipelines.**  
**Belge işleme hatlarında üretim kullanımına hazır.**