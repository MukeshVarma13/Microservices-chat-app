package de.misfit.s3_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
public class S3ServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(S3ServiceApplication.class, args);
	}

}
