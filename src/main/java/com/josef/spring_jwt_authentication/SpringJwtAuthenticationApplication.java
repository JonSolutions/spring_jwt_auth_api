package com.josef.spring_jwt_authentication;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import static com.josef.spring_jwt_authentication.DotenvLoader.loadEnv;

@SpringBootApplication
public class SpringJwtAuthenticationApplication {

    public static void main(String[] args) {
        loadEnv();
        SpringApplication.run(SpringJwtAuthenticationApplication.class, args);
    }

}
