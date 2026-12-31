package com.project.fitness.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI customApi(){
        return new OpenAPI().info(new Info()
                .title("Fitness Management API")
                .version("1.0.0")
                .description("REST API for a Fitness Management System. "
                        + "Users can manage fitness activities, track progress, "
                        + "receive personalized recommendations, and manage their accounts.")
                .contact(new Contact()
                        .name("hasan naim")
                        .email("hasannaim007@gmail.com")
                )
                .license(new License()
                        .name("Apache 2.0")
                        .url("https://opensource.org/license/mit")

                )
                );
    }}
