package com.example.shopowner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point for the ShopOwner Spring Boot application.
 * Running this class starts an embedded Tomcat server on port 8080
 * (as configured in application.properties) and initializes the
 * Spring application context (component scanning, JPA, etc.).
 */
@SpringBootApplication
public class ShopOwnerApplication {

    public static void main(String[] args) {
        SpringApplication.run(ShopOwnerApplication.class, args);
        System.out.println("=========================================");
        System.out.println(" ShopOwner Application Started Successfully");
        System.out.println(" API Base URL: http://localhost:8080/shopowner");
        System.out.println("=========================================");
    }

}
