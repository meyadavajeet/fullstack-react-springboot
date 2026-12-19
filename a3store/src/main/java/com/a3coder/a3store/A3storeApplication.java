package com.a3coder.a3store;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
//@EnableJpaRepositories
//@EntityScan
//@ComponentScan(basePackages = {"com.a3coder.a3store.controller"})
public class A3storeApplication {

	public static void main(String[] args) {
		SpringApplication.run(A3storeApplication.class, args);
	}

}
