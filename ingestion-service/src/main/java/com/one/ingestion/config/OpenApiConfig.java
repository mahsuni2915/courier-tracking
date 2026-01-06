package com.one.ingestion.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI ingestionOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("Ingestion Service API")
                        .version("1.0.0")
                        .description("Accepts courier location updates and publishes events to Kafka."));
    }
}
