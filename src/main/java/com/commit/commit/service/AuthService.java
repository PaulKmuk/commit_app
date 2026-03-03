package com.commit.commit.service;

import com.commit.commit.api.ApiClient;
import com.commit.commit.dto.LoginRequest;
import com.fasterxml.jackson.databind.ObjectMapper;

public class AuthService {

    private final ApiClient apiClient;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public AuthService(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public String login(LoginRequest request) throws Exception {
        String json = objectMapper.writeValueAsString(request);
        return apiClient.post("/api/auth/login", json);
    }
}
