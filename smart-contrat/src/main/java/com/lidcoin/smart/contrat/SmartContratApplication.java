package com.lidcoin.smart.contrat;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class SmartContratApplication {

    public static void main(String[] args) {
        SpringApplication.run(SmartContratApplication.class, args);
        System.out.println("=================================================");
        System.out.println("Smart Contract Service démarré avec succès!");
        System.out.println("Port: 7070");
        System.out.println("H2 Console: http://localhost:7070/h2-console");
        System.out.println("Swagger UI: http://localhost:7070/swagger-ui.html");
        System.out.println("=================================================");
    }
}