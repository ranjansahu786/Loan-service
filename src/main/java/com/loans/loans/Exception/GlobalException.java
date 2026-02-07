package com.loans.loans.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import com.loans.loans.utils.ErrorResponse;

@ControllerAdvice
public class GlobalException {
	
	
	@ExceptionHandler(LoanNotFoundException.class)
	public ResponseEntity<ErrorResponse> LoanNotFoundExceptionHandler(LoanNotFoundException ex, WebRequest webRequest) {
		
		ErrorResponse res = new ErrorResponse();
		res.setResponseCode(HttpStatus.BAD_REQUEST);
		res.setResponseMessage(ex.getMessage());
		res.setApiPath(webRequest.getDescription(false));
		
		return new ResponseEntity<ErrorResponse>(res, HttpStatus.BAD_REQUEST);
		
	}
	
	
	@ExceptionHandler(LoanAlreadyExistException.class)
	public ResponseEntity<ErrorResponse> LoanAlreadyExistExceptionHandler(LoanAlreadyExistException ex, WebRequest webReqest){
		
		
		ErrorResponse res =  new ErrorResponse();
		res.setResponseMessage(ex.getMessage());
		res.setApiPath(webReqest.getDescription(false));
		res.setResponseCode(HttpStatus.BAD_REQUEST);
		
		return new ResponseEntity<ErrorResponse>(res, HttpStatus.BAD_REQUEST);
	}

}
