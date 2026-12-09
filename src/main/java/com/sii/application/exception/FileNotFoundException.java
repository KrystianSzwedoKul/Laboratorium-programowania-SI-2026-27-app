package com.sii.application.exception;

public class FileNotFoundException extends RuntimeException {
    public FileNotFoundException(String filename) {
        super("Nie znaleziono pliku: " + filename);
    }
}
