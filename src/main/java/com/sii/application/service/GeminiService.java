package com.sii.application.service;

import com.sii.application.exception.FileNotFoundException;
import com.sii.application.exception.GeminiRequestException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Base64;

@Service
public class GeminiService {

    private final String API_KEY;
    private final GeminiParser parser;
    private final HttpClient client;

    public GeminiService(@Value("${api.key}") String apiKey, GeminiParser parser, HttpClient client) {
        API_KEY = apiKey;
        this.parser = parser;
        this.client = client;
    }

    public String readImage(String path) {

        byte[] bytes = null;
        try {
            bytes = Files.readAllBytes(Path.of(path));
        } catch (IOException e) {
            throw new FileNotFoundException(path);
        }
        String base64Image = Base64.getEncoder().encodeToString(bytes);
        String jsonPayLoad =
                """
                        {
                        "contents": [
                          {
                              "parts": [
                                  {
                                      "text": "Jaki numer rejestracyjny znajduje się na zjęciu. W  podpowiedzi prześlij mi tylko numer rejestracyjny.
                                      Jeśli nie uda się rozczytać lub nie będzie numerów prześlij w odpowiedzi 'błąd gemini'"
                                  },
                                  {
                                      "inline_data" : {
                                          "mime_type" : "image/jpeg",
                                          "data" : "%s"
                                      }
                                  }
                              ]
                          }
                        ]
                        }  
                        """.formatted(base64Image);

        HttpRequest request = createHttpRequest(jsonPayLoad);
        try {
            return sendRequest(request);
        } catch (Exception e) {
            throw new GeminiRequestException(e.getMessage());
        }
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

        HttpRequest request = createHttpRequest(jsonPayLoad);
        try {
            return sendRequest(request);
        } catch (Exception e) {
            throw new GeminiRequestException(e.getMessage());
        }
    }

    private String sendRequest(HttpRequest request) throws IOException, InterruptedException {
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        int count = 0;
        while (response.statusCode() != 200) {
            System.out.println(count++);
            response = client.send(request, HttpResponse.BodyHandlers.ofString());
            Thread.sleep(5000);
        }
        return parser.parse(response.body());
    }

    private HttpRequest createHttpRequest(String jsonPayLoad) {

        return HttpRequest.newBuilder()
                .uri(URI.create("https://generativelanguage.googleapis.com/v1beta/models/gemini-3.5-flash-lite:generateContent?key=" + API_KEY))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(jsonPayLoad))
                .build();
    }
}
