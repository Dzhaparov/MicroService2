package com.example.microservice2;

import com.example.microservice2.service.SessionManager;
import com.example.microservice2.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@Slf4j
@SpringBootApplication
@RequiredArgsConstructor
public class MicroService2Application implements CommandLineRunner {

    private final SessionManager sessionManager;
    private final UserService userService;

    public static void main(String[] args) {
        SpringApplication.run(MicroService2Application.class, args);
    }

    @Override
    public void run(String... args) {
        // 1. Получить сессию
        sessionManager.fetchAndStoreSession();

        StringBuilder resultCode = new StringBuilder();

        // 2. Выполнить операции с пользователем
        resultCode.append(userService.createUser());
        resultCode.append(userService.updateUser());
        resultCode.append(userService.deleteUser());

        log.info("Итоговый код: {}", resultCode);
        System.out.println("Итоговый код: " + resultCode);
    }
}
