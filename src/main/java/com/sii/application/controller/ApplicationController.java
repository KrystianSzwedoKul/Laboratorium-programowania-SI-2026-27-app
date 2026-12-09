package com.sii.application.controller;

import com.sii.application.service.ApplicationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
public class ApplicationController {

    private final ApplicationService service;

    public ApplicationController(ApplicationService service) {
        this.service = service;
    }

    @GetMapping("/")
    String getMessage() {
        return service.getMessage();
    }

    @GetMapping("/{message}")
    String getMessage(@PathVariable("message") String message) {
        return service.getMessage(message);
    }

    @GetMapping("/translate/{word}")
    ResponseEntity<String> translate(@PathVariable("word") String word) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(service.translate(word));
    }

    @GetMapping("/read/{filename}")
    ResponseEntity<String> read(@PathVariable("filename") String filename) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(service.readImage(filename));
    }
}
