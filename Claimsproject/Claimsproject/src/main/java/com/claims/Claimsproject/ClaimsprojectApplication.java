package com.claims.Claimsproject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan(basePackages = {"com.claims.Claimsproject", "com.claim_search"})
@EnableJpaRepositories(basePackages = "com.claim_search.repository")
@EntityScan(basePackages = "com.claim_search.model")
public class ClaimsprojectApplication {
    public static void main(String[] args) {
        SpringApplication.run(ClaimsprojectApplication.class, args);
    }
}
