package com.ecom.product;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@EntityScan("com.ecom.commonEntity")
@EnableJpaRepositories("com.ecom.commonRepository.repository")
@ComponentScan(basePackages = {
		"com.ecom.product",
		"com.ecom.commonRepository.dao",
		"com.ecom.commonRepository.repository",
		"com.ecom.commonEntity"
})
@SpringBootApplication
public class ProductApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProductApplication.class, args);
	}

}
