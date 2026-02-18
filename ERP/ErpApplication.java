package com.example.ERP;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
@EntityScan(basePackages = "com.example.ERP")
@EnableJpaRepositories(basePackages = "com.example.ERP")
public class ErpApplication {

	public static void main(String[] args) {

        SpringApplication.run(ErpApplication.class, args);

    }

}
