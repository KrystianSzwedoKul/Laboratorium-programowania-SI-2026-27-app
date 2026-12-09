package com.sii.application.exception;

public class GeminiRequestException extends RuntimeException {
    public GeminiRequestException(String message) {
        super("Błąd komunikacji z gemini. Błąd:" + message);
    }
}
