package com.app.teste.sso.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.app.teste.sso")
@EnableAutoConfiguration
public class AppTesteSsoApplication {

	public static void main(String[] args) {
		SpringApplication.run(AppTesteSsoApplication.class, args);
	}

}
