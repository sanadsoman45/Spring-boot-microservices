package com.demo.firstjobapp;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@OpenAPIDefinition(
        info = @Info(
                title = "Demo API",
                version = "1.0",
                description = "API documentation for Demo Project"
        )
)
@SpringBootApplication
public class FirstJobAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(FirstJobAppApplication.class, args);
	}

}
