package com.lidcoin.smart.contrat.infrastructure.feign;

import com.lidcoin.smart.contrat.infrastructure.config.CustomErrorDecoder;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

// UserServiceClient.java
@FeignClient(name = "user-service", url = "${user-service.url:http://localhost:8081}")
public interface UserServiceClient {

    @GetMapping("/api/users/{id}")
    Map<String, Object> getUserById(@PathVariable("id") Long id);

    @GetMapping("/api/users/username/{username}")
    Map<String, Object> getUserByUsername(@PathVariable("username") String username);

    @PostMapping("/api/auth/validate")
    Map<String, Object> validateToken(@RequestParam("token") String token);
}


