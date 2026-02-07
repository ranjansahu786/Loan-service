package com.loans.loans.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.loans.loans.dto.Loandto;
import com.loans.loans.services.LoanServices;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RequestMapping("/api/loan")
@RestController

@Tag(
		name="CRUD Rest API For Loan Microservices",
		description="This Microservices is used to create , Update, Read & Delete the Loan related Data."
		)
public class LoanController {

	@Autowired
	LoanServices loanservice;

	@Operation(
			summary = "Create Loan api",
			description = "This api is for creating new loan for a customer. That will generate a loan by using the loan details"
			)
	@ApiResponses({
			@ApiResponse(
					responseCode = "201",
					description = "The Loan has been created successfully!!"
					),
			@ApiResponse(
					responseCode = "500",
					description = "if Any Error occurs inside the api")})
	@PostMapping("/createLoan")
	public ResponseEntity<Loandto> createLoan(@RequestBody Loandto loanDto) {

		return new ResponseEntity<Loandto>(loanservice.createLoan(loanDto), HttpStatus.CREATED);
	}

	
	@Operation(
			summary = "Get Loan Details for an Loan",
			description = "This api is used to get the Loan Details of given mobile number"
			)
	@ApiResponses({
			@ApiResponse(
					responseCode = "201",
					description = "The Loan has been created successfully!!"
					),
			@ApiResponse(
					responseCode = "500",
					description = "if Any Error occurs inside the api")})
	
	@GetMapping("/getLoanByMobileNumber")
	public ResponseEntity<Loandto> getLoanDetails(@RequestParam String mobileNumber) {

		Loandto loandto = loanservice.getLoan(mobileNumber);
		return new ResponseEntity<Loandto>(loandto, HttpStatus.ACCEPTED);

	}
	
	@Operation(
			summary = "Delete a Loan api",
			description = "This api is  to delete a loan from the  DB based on given mobile Number "
			)
	@ApiResponses({
			@ApiResponse(
					responseCode = "201",
					description = "The Loan has been created successfully!!"
					),
			@ApiResponse(
					responseCode = "500",
					description = "if Any Error occurs inside the api")})
	@DeleteMapping("/deleteLoanByMobileNumber")
	public ResponseEntity<Loandto> deleteLoan(@RequestParam String mobileNumber){
		Loandto loandto = loanservice.deleteLoan(mobileNumber);
		return new ResponseEntity<Loandto>(loandto, HttpStatus.ACCEPTED);
	}

}
