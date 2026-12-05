package com.sii.application.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Service
public class GeminiService {

    @Value("${api.key}")
    private final String API_KEY;
    private final GeminiParser parser;

    public GeminiService(String apiKey, GeminiParser parser) {
        API_KEY = apiKey;
        this.parser = parser;
    }

    public String translate(String words) {

        String jsonPayLoad =
                """
                      {
                      "contents": [
                        {
                            "parts": [
                                {
                                    "text": "Przetłumacz zdanie z polskiego na angielski. Zwróć tylko przetlumaczone zdanie. Zdaine: %s"
                                }
                            ]
                        }
                      ]
                      }  
                        """.formatted(words);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://generativelanguage.googleapis.com/v1beta/models/gemini-3.5-flash-lite:generateContent?key="+API_KEY))
                .header("Content-Type","application/json")
                .POST(HttpRequest.BodyPublishers.ofString(jsonPayLoad))
                .build();

        HttpClient client = HttpClient.newHttpClient();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            int count = 0;
            while (response.statusCode()!=200){
                System.out.println(count++);
                response = client.send(request, HttpResponse.BodyHandlers.ofString());
            }
            return parser.parse(response.body());
        } catch (Exception e) {
            return e.getMessage();
        }
    }
}
