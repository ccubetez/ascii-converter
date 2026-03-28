# ASCII Art Converter - Web Application

Spring Boot web application for converting images to ASCII art.

## Features

- 🖼️ Upload images (JPG, PNG, GIF, BMP)
- ⚡ Real-time conversion in browser
- 🎨 Multiple character sets (Standard, Reverse, Blocks, Detailed)
- 📐 Configurable output width
- 🔄 Grayscale methods (Luminosity, Average, Lightness)
- 💾 Copy to clipboard or download as TXT
- 📱 Responsive dark-themed UI

## Quick Start

### Local (Maven)
```bash
# Build and run
./mvnw spring-boot:run

# Or build JAR
./mvnw clean package
java -jar target/ascii-converter-web-1.0.0.jar
```

### Docker
```bash
# Build and run (port 8085)
docker-compose up --build

# Or manually
docker build -t ascii-converter .
docker run -p 8085:8080 ascii-converter
```

Open http://localhost:8085

## API

### POST /api/convert

Convert image to ASCII art.

**Parameters:**
- `file` (required) - Image file
- `width` (optional) - Output width in characters (default: 80)
- `characterSet` (optional) - STANDARD, REVERSE, BLOCKS, DETAILED
- `grayscaleMethod` (optional) - LUMINOSITY, AVERAGE, LIGHTNESS
- `invert` (optional) - true/false

**Response:**
```json
{
  "asciiArt": "...",
  "originalWidth": 1920,
  "originalHeight": 1080,
  "outputWidth": 80,
  "outputHeight": 22
}
```

## Tech Stack

- Java 21
- Spring Boot 3.2
- Thymeleaf
- Maven
