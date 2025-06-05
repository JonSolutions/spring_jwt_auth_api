package com.josef.spring_jwt_authentication.swagger;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI apiInfo() {
        return new OpenAPI()
                .info(new Info()
                        .title("JWT Auth API")
                        .description("Secure and Scalable JWT Authentication API")
                        .version("1.0")
                        .contact(new Contact()
                                .name("Josef De CodeCaptain")
                                .email("codecaptain@domain.com")
                        )
                );
    }
}


