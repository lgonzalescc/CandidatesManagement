package com.seek.infrastructure.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI candidateServiceOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Candidate Management API")
                        .description("API for managing candidates and recruitment metrics")
                        .version("1.0.0"));
    }
}
