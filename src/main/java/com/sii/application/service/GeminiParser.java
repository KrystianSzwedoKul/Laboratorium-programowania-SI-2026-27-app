package com.sii.application.service;

import org.springframework.stereotype.Component;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

@Component
public class GeminiParser {

    private final ObjectMapper mapper;

    public GeminiParser(ObjectMapper mapper) {
        this.mapper = mapper;
    }

    public String parse(String json) {

        JsonNode root = mapper.readTree(json);
        String result = root.path("candidates")
                .get(0)
                .path("content")
                .path("parts")
                .get(0)
                .path("text")
                .asString();
        return result;
    }
}
