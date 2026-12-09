package com.sii.application.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApplicationExceptionHandler {

    @ExceptionHandler(FileNotFoundException.class)
    ResponseEntity<String> handleFileNotFoundException(FileNotFoundException fnfe) {

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(fnfe.getMessage());
    }

    @ExceptionHandler(GeminiRequestException.class)
    ResponseEntity<String> handleGeminiRequestException(GeminiRequestException gre) {

        return ResponseEntity
                .status(HttpStatus.NOT_ACCEPTABLE)
                .body(gre.getMessage());
    }
}
