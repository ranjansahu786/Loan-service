package com.loans.loans.utils;

import org.springframework.http.HttpStatus;

public class ErrorResponse {
	
	String responseMessage;
	HttpStatus responseCode;
	String apiPath;
	
	
	
	public ErrorResponse() {
		super();
	}

	public ErrorResponse(String responseMessage, HttpStatus responseCode) {
		super();
		this.responseMessage = responseMessage;
		this.responseCode = responseCode;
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

	public String getApiPath() {
		return apiPath;
	}

	public void setApiPath(String apiPath) {
		this.apiPath = apiPath;
	}
	



}
