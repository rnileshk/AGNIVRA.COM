package com.agnivra.backend.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI openAPI() {

        return new OpenAPI()
                .info(
                        new Info()
                                .title("Agnivra Backend API")
                                .version("1.0")
                                .description(
                                        "Backend APIs for Agnivra Group"
                                )
                                .contact(
                                        new Contact()
                                                .name("Agnivra Group")
                                                .email("nileshkr117@gmail.com")
                                )
                );
    }
}