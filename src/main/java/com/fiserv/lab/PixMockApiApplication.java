package com.fiserv.lab;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PixMockApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(PixMockApiApplication.class, args);
        System.out.println("\n========================================");
        System.out.println("🚀 PIX Mock API está rodando!");
        System.out.println("📍 URL: http://localhost:8080");
        System.out.println("📚 Swagger: http://localhost:8080/swagger-ui.html");
        System.out.println("🏥 Health: http://localhost:8080/actuator/health");
        System.out.println("========================================\n");
    }
}