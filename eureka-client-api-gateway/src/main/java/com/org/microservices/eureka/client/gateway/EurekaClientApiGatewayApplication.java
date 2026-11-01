package com.org.microservices.eureka.client.gateway;

import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class EurekaClientApiGatewayApplication {
    public static void main(String[] args) {
        SpringApplication.run(EurekaClientApiGatewayApplication.class, args);
    }
    
    @Bean
    public ApplicationRunner testCorsBean() {
        return args ->
            System.out.println("CORS CONFIGURATION BEAN REGISTERED");
    }
}
