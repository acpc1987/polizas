package com.segurosbolivar;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableAutoConfiguration
public class PolizasServiceApplication {
	public static final String PATH_SERVICE = "/api/V1.0.0/";


	public static void main(String[] args) {
		SpringApplication.run(PolizasServiceApplication.class, args);
	}

}
