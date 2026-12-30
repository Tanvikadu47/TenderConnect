
package com.Tender.Demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "com.Tender")
@EntityScan(basePackages = "com.Tender.Entites")
@EnableJpaRepositories(basePackages = "com.Tender.Repository")
public class GovTenderApplication {

    public static void main(String[] args) {
        SpringApplication.run(GovTenderApplication.class, args);
    }
}
