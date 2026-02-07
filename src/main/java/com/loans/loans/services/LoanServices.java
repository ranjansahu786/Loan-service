package com.loans.loans.services;

import org.springframework.stereotype.Service;

import com.loans.loans.Entity.Loan;
import com.loans.loans.dto.Loandto;


@Service
public interface LoanServices {
	
	public Loandto createLoan(Loandto loan);
	
	public Loandto getLoan(String mobileNumber);
	
	public Loandto deleteLoan(String monileNumer);

}
