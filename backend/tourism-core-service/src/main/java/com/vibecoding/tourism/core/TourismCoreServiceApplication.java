package com.vibecoding.tourism.core;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.openfeign.EnableFeignClients;

import com.vibecoding.tourism.core.security.JwtProperties;

@SpringBootApplication
@EnableFeignClients(basePackages = "com.vibecoding.tourism.core.integration")
@EnableConfigurationProperties(JwtProperties.class)
public class TourismCoreServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(TourismCoreServiceApplication.class, args);
    }
}
