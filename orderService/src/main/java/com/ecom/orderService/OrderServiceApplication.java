package com.ecom.orderService;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@EnableAsync
@EntityScan("com.ecom.commonEntity")
@EnableJpaRepositories("com.ecom.commonRepository.repository")
@ComponentScan(basePackages = {
		"com.ecom.orderService",
		"com.ecom.commonRepository.dao",
		"com.ecom.commonRepository.repository",
		"com.ecom.commonEntity"
})
@SpringBootApplication
public class OrderServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(OrderServiceApplication.class, args);
	}

}
