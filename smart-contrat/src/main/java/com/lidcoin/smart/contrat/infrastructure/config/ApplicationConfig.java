// Application Configuration
package com.lidcoin.smart.contrat.infrastructure.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.cloud.openfeign.EnableFeignClients;

@Configuration
@EnableFeignClients(basePackages = "com.lidcoin.smart.contrat.infrastructure.feign")
public class ApplicationConfig {
}