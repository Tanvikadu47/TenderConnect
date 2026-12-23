package com.Tender.Demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;

@SpringBootApplication
@EntityScan(basePackages = "com.Tender.Entites")
public class GovTenderApplication {

	public static void main(String[] args) {
		SpringApplication.run(GovTenderApplication.class, args);
	}

}
