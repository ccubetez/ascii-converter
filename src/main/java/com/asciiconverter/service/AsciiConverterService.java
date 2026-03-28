package com.asciiconverter.service;

import com.asciiconverter.dto.ConversionRequest;
import com.asciiconverter.dto.ConversionResult;
import com.asciiconverter.model.CharacterSet;
import com.asciiconverter.model.GrayscaleMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.IOException;

@Service
public class AsciiConverterService {
    
    public ConversionResult convert(MultipartFile file, ConversionRequest request) throws IOException {
        BufferedImage originalImage = ImageIO.read(file.getInputStream());
        if (originalImage == null) {
            throw new IllegalArgumentException("Unsupported image format");
        }
        
        int originalWidth = originalImage.getWidth();
        int originalHeight = originalImage.getHeight();
        
        // Calculate output dimensions with aspect ratio correction
        int outputWidth = request.getWidth();
        int outputHeight = (int) ((originalHeight * outputWidth / (double) originalWidth) * request.getAspectRatio());
        
        // Resize image
        BufferedImage resizedImage = resizeImage(originalImage, outputWidth, outputHeight);
        
        // Convert to ASCII
        String asciiArt = imageToAscii(resizedImage, request);
        
        return new ConversionResult(asciiArt, originalWidth, originalHeight, outputWidth, outputHeight);
    }
    
    private BufferedImage resizeImage(BufferedImage original, int width, int height) {
        BufferedImage resized = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = resized.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g.drawImage(original, 0, 0, width, height, null);
        g.dispose();
        return resized;
    }
    
    private String imageToAscii(BufferedImage image, ConversionRequest request) {
        StringBuilder sb = new StringBuilder();
        CharacterSet charSet = request.getCharacterSet();
        
        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                int rgb = image.getRGB(x, y);
                int brightness = calculateBrightness(rgb, request.getGrayscaleMethod());
                
                if (request.isInvert()) {
                    brightness = 255 - brightness;
                }
                
                char c = charSet.getCharForBrightness(brightness);
                sb.append(c);
            }
            sb.append('\n');
        }
        
        return sb.toString();
    }
    
    private int calculateBrightness(int rgb, GrayscaleMethod method) {
        int r = (rgb >> 16) & 0xFF;
        int g = (rgb >> 8) & 0xFF;
        int b = rgb & 0xFF;
        
        return switch (method) {
            case AVERAGE -> (r + g + b) / 3;
            case LUMINOSITY -> (int) (0.299 * r + 0.587 * g + 0.114 * b);
            case LIGHTNESS -> (Math.max(Math.max(r, g), b) + Math.min(Math.min(r, g), b)) / 2;
        };
    }
}
