package com.sii.application.service;

import org.springframework.stereotype.Service;

@Service
public class ApplicationService {

    private final GeminiService geminiService;

    public ApplicationService(GeminiService geminiService) {
        this.geminiService = geminiService;
    }

    public String getMessage(String message) {
        return message;
    }

    public String getMessage() {
        return "Message";
    }

    public String translate(String message) {
        return geminiService.translate(message);
    }

    public String readImage(String filename){
        return geminiService.readImage(filename + ".jpeg");
    }
}
