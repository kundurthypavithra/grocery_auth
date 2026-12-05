package com.example.grocery_auth;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class GroceryAuthApplication {

	public static void main(String[] args) {
		SpringApplication.run(GroceryAuthApplication.class, args);
	}

}
