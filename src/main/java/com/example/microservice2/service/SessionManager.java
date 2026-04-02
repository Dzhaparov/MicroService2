package com.example.microservice2.service;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Slf4j
@Component
public class SessionManager {

    private static final String BASE_URL = "http://94.198.50.185:7081/api/users";
    private final RestTemplate restTemplate;
    private String sessionCookie;

    public SessionManager(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    //  Выполняет GET-запрос и сохраняет JSESSIONID из ответа.

    public void fetchAndStoreSession() {
        HttpHeaders headers = new HttpHeaders();
        HttpEntity<Void> request = new HttpEntity<>(headers);

        ResponseEntity<String> response = restTemplate.exchange(
                BASE_URL,
                HttpMethod.GET,
                request,
                String.class
        );

        List<String> cookies = response.getHeaders().get(HttpHeaders.SET_COOKIE);
        if (cookies != null && !cookies.isEmpty()) {
            for (String cookie : cookies) {
                if (cookie.startsWith("JSESSIONID=")) {
                    sessionCookie = cookie.split(";")[0];
                    log.info("Получен cookie: {}", sessionCookie);
                    break;
                }
            }
        }
    }

    // Возвращает сохранённую сессионную cookie.

    public String getSessionCookie() {
        return sessionCookie;
    }
}