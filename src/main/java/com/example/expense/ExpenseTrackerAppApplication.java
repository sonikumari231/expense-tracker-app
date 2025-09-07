package com.example.expense;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@OpenAPIDefinition(
        info = @Info(
                title = "My Expense Tracker API",
                description = "API Documentation for My Expense Tracker Project",
                version = "1.0.0",
                contact = @Contact(
                        name = "Soni Kumari",
                        email = "sonikumari@example.com",
                        url = "https://www.example.com"
                ),
                license = @License(
                        name = "Apache 2.0",
                        url = "https://opensource.org/licenses/MIT"
                )
        ),
        externalDocs = @ExternalDocumentation(
                description = "Full API Reference",
                url = "https://www.example.com/docs"
        )
)
@SpringBootApplication
public class ExpenseTrackerAppApplication {

    public static void main(String[] args) {
        SpringApplication.run(ExpenseTrackerAppApplication.class, args);
    }

}