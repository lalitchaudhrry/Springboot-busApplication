package com.busproject.bus_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication(exclude = {
		org.springframework.boot.autoconfigure.r2dbc.R2dbcAutoConfiguration.class
})
@EnableDiscoveryClient
public class BusServiceApplication {
	public static void main(String[] args) {
		SpringApplication.run(BusServiceApplication.class, args);
	}
}