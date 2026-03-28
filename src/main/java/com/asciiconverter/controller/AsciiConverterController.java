package com.asciiconverter.controller;

import com.asciiconverter.dto.ConversionRequest;
import com.asciiconverter.dto.ConversionResult;
import com.asciiconverter.service.AsciiConverterService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@Controller
public class AsciiConverterController {
    
    private final AsciiConverterService converterService;
    
    public AsciiConverterController(AsciiConverterService converterService) {
        this.converterService = converterService;
    }
    
    @GetMapping("/")
    public String index() {
        return "index";
    }
    
    @PostMapping("/api/convert")
    @ResponseBody
    public ResponseEntity<?> convertImage(
            @RequestParam("file") MultipartFile file,
            @ModelAttribute ConversionRequest request) {
        
        try {
            if (file.isEmpty()) {
                return ResponseEntity.badRequest().body(createError("Please select an image file"));
            }
            
            ConversionResult result = converterService.convert(file, request);
            return ResponseEntity.ok(result);
            
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(createError(e.getMessage()));
        } catch (IOException e) {
            return ResponseEntity.badRequest().body(createError("Error processing image: " + e.getMessage()));
        }
    }
    
    private Map<String, String> createError(String message) {
        Map<String, String> error = new HashMap<>();
        error.put("error", message);
        return error;
    }
}
