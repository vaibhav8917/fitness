package com.project.fitness.security;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfing {
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Fitness Tracking API")
                        .version("v1.0")
                        .description("This is the Fitness Tracking API")
                        .contact(new Contact()
                                .name("Vaibhav More")
                                .email("morev8917@gmail.com")
                        )
                        .license(new License()
                                .name("Fitness 1.0")
                        )
                );
    }
}
