package com.asciiconverter.dto;

import com.asciiconverter.model.CharacterSet;
import com.asciiconverter.model.GrayscaleMethod;

public class ConversionRequest {
    private int width = 80;
    private boolean invert = false;
    private CharacterSet characterSet = CharacterSet.STANDARD;
    private GrayscaleMethod grayscaleMethod = GrayscaleMethod.LUMINOSITY;
    private double aspectRatio = 0.5;
    
    // Getters and Setters
    public int getWidth() {
        return width;
    }
    
    public void setWidth(int width) {
        this.width = width;
    }
    
    public boolean isInvert() {
        return invert;
    }
    
    public void setInvert(boolean invert) {
        this.invert = invert;
    }
    
    public CharacterSet getCharacterSet() {
        return characterSet;
    }
    
    public void setCharacterSet(CharacterSet characterSet) {
        this.characterSet = characterSet;
    }
    
    public GrayscaleMethod getGrayscaleMethod() {
        return grayscaleMethod;
    }
    
    public void setGrayscaleMethod(GrayscaleMethod grayscaleMethod) {
        this.grayscaleMethod = grayscaleMethod;
    }
    
    public double getAspectRatio() {
        return aspectRatio;
    }
    
    public void setAspectRatio(double aspectRatio) {
        this.aspectRatio = aspectRatio;
    }
}
