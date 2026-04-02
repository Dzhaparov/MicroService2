package com.example.microservice2.service;

import com.example.microservice2.model.User;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Slf4j
@Service
public class UserService {

    private static final String BASE_URL = "http://94.198.50.185:7081/api/users";
    private final RestTemplate restTemplate;
    private final SessionManager sessionManager;

    public UserService(RestTemplate restTemplate, SessionManager sessionManager) {
        this.restTemplate = restTemplate;
        this.sessionManager = sessionManager;
    }

    public String createUser() {
        User user = new User(3L, "James", "Brown", (byte) 30);

        HttpHeaders headers = createHeadersWithCookie();
        HttpEntity<User> request = new HttpEntity<>(user, headers);
        ResponseEntity<String> response = restTemplate.exchange(
                BASE_URL,
                HttpMethod.POST,
                request,
                String.class
        );

        String body = response.getBody();
        log.info("POST ответ: {}", body);
        return body != null ? body : "";
    }

    public String updateUser() {
        User user = new User(3L, "Thomas", "Shelby", (byte) 30);

        HttpHeaders headers = createHeadersWithCookie();
        HttpEntity<User> request = new HttpEntity<>(user, headers);
        ResponseEntity<String> response = restTemplate.exchange(
                BASE_URL,
                HttpMethod.PUT,
                request,
                String.class
        );

        String body = response.getBody();
        log.info("PUT ответ: {}", body);
        return body != null ? body : "";
    }

    public String deleteUser() {
        HttpHeaders headers = createHeadersWithCookie();
        HttpEntity<Void> request = new HttpEntity<>(headers);
        ResponseEntity<String> response = restTemplate.exchange(
                BASE_URL + "/3",
                HttpMethod.DELETE,
                request,
                String.class
        );

        String body = response.getBody();
        log.info("DELETE ответ: {}", body);
        return body != null ? body : "";
    }

    /**
     * Формирует заголовки с сессионной cookie, полученной от SessionManager.
     */
    private HttpHeaders createHeadersWithCookie() {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        String cookie = sessionManager.getSessionCookie();
        if (cookie != null) {
            headers.add("Cookie", cookie);
        }
        return headers;
    }
}
