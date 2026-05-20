package com.agnivra.backend.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.Components;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    private static final String SECURITY_SCHEME_NAME = "bearerAuth";

    @Bean
    public OpenAPI agnivraOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Agnivra Group Backend API")
                        .description("Backend APIs for Agnivra Group website, admin panel, employee portal, client requests, OTP, email notifications and project management.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Agnivra Group")
                                .email("support@agnivra.com")
                                .url("https://agnivra.com")
                        )
                        .license(new License()
                                .name("Private API")
                        )
                )
                .addSecurityItem(new SecurityRequirement().addList(SECURITY_SCHEME_NAME))
                .components(new Components()
                        .addSecuritySchemes(
                                SECURITY_SCHEME_NAME,
                                new SecurityScheme()
                                        .name(SECURITY_SCHEME_NAME)
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")
                        )
                );
    }
}