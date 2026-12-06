package com.sii.application.service;

import org.springframework.stereotype.Component;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

@Component
public class GeminiParser {

    public String parse(String json) {

        ObjectMapper mapper = new ObjectMapper();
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
