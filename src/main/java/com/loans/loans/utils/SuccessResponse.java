package com.loans.loans.utils;

import org.springframework.http.HttpStatus;

public class SuccessResponse {
	
	String responseMessage;
	HttpStatus responseCode;
	
	
	public SuccessResponse(String responseMessage, HttpStatus responseCode) {
		super();
		this.responseMessage = responseMessage;
		this.responseCode = responseCode;
	}
	
	
	public SuccessResponse() {
		super();
	}


	public String getResponseMessage() {
		return responseMessage;
	}
	public void setResponseMessage(String responseMessage) {
		this.responseMessage = responseMessage;
	}
	public HttpStatus getResponseCode() {
		return responseCode;
	}
	public void setResponseCode(HttpStatus responseCode) {
		this.responseCode = responseCode;
	}
	
	
	

}
