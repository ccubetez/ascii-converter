package com.asciiconverter.dto;

public class ConversionResult {
    private String asciiArt;
    private int originalWidth;
    private int originalHeight;
    private int outputWidth;
    private int outputHeight;
    
    public ConversionResult(String asciiArt, int originalWidth, int originalHeight, 
                           int outputWidth, int outputHeight) {
        this.asciiArt = asciiArt;
        this.originalWidth = originalWidth;
        this.originalHeight = originalHeight;
        this.outputWidth = outputWidth;
        this.outputHeight = outputHeight;
    }
    
    // Getters
    public String getAsciiArt() {
        return asciiArt;
    }
    
    public int getOriginalWidth() {
        return originalWidth;
    }
    
    public int getOriginalHeight() {
        return originalHeight;
    }
    
    public int getOutputWidth() {
        return outputWidth;
    }
    
    public int getOutputHeight() {
        return outputHeight;
    }
}
