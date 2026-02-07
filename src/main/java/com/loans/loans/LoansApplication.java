package com.loans.loans;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@OpenAPIDefinition(
info = @Info(
		title="Loan Microservices",
		description = "This Service provide the loan related api to save and get Loan details",
		version="1.0.0",
		contact = @Contact(
				name = "Raghav Ranjan",
				email="raghav123@gmal.com",
				url="https://www.micreservices.loanAPI.com")
		))
@SpringBootApplication
@EnableDiscoveryClient
public class LoansApplication {

	public static void main(String[] args) {
		SpringApplication.run(LoansApplication.class, args);
	}

}
