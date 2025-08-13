package com.example.block6_api_gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class Block6ApiGatewayApplication {
	public static void main(String[] args) {
		SpringApplication.run(Block6ApiGatewayApplication.class, args);
	}

}
