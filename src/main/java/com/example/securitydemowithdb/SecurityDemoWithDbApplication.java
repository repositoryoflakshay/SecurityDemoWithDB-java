package com.example.securitydemowithdb;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SecurityDemoWithDbApplication {

    public static void main(String[] args) {

        SpringApplication.run(SecurityDemoWithDbApplication.class, args);
        System.out.println("\nSecurityDemowithDbApplication started\nGoto http://localhost:8080/api\nOr type the same in postman\n");
    }

}
