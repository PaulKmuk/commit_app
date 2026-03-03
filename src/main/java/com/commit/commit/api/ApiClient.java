package com.commit.commit.api;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class ApiClient {

    private final HttpClient http = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(10))
            .build();

    private final String baseUrl;

    public ApiClient(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    //  =========  METHODS  =========

    public String get(String path) throws Exception {
        return send("GET", path, null);
    }
    public String post(String path, String jsonBody) throws Exception {
        return send("POST", path, jsonBody);
    }
    public String put(String path, String jsonBody) throws Exception {
        return send("PUT", path, jsonBody);
    }
    public String delete(String path) throws Exception {
        return send("DELETE", path, null);
    }

    //  =========  SEND HTTP  =========

    private String send(String method, String path, String jsonBody) throws  Exception {
        HttpRequest.Builder builder = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl+path))
                .header("Content-Type", "application/json")
                .header("Accept", "application/json");

        switch (method) {
            case "GET" -> builder.GET();
            case "POST" -> builder.POST(HttpRequest.BodyPublishers.ofString(jsonBody == null ? "" : jsonBody));
            case "PUT" -> builder.PUT(HttpRequest.BodyPublishers.ofString(jsonBody == null ? "" : jsonBody));
            case "DELETE" -> builder.DELETE();
            default -> throw new IllegalArgumentException("Unsupported method: " + method);
        }

        HttpResponse<String> response =
                http.send(builder.build(), HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() >= 200 && response.statusCode() < 300) {
            return response.body();
        }

        throw new RuntimeException("HTTP " + response.statusCode() + ": " + response.body());
    }
}
