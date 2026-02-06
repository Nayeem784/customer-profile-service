package com.logicoy.customerprofile.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

/**
 * Swagger / OpenAPI configuration class.
 *
 * This class defines high-level API documentation details such as
 * title, description, and version.
 * It does not affect API behavior or logic.
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customerProfileOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Customer Profile API")
                        .description("REST API for managing customer profile information")
                        .version("v1"));
    }
}
