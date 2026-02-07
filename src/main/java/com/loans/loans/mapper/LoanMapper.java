package com.loans.loans.mapper;

import org.springframework.stereotype.Component;

import com.loans.loans.Entity.Loan;
import com.loans.loans.dto.Loandto;


@Component
public class LoanMapper {
	
	public Loan convertToLoan (Loandto loandto) {
		
		Loan loan = new Loan();
		loan.setLoanNumber(loandto.getLoanNumber());
		loan.setLoanType(loandto.getLoanType());
		loan.setMobileNumber(loandto.getMobileNumber());
		loan.setLoanAmount(loandto.getLoanAmount());
		loan.setLoanPaid(loandto.getLoanPaid());
		
		
		return loan;
	}
	
	
	public Loandto convertToLoanDto(Loan loan) {
		Loandto loandto =  new Loandto();
		loandto.setLoanAmount(loan.getLoanAmount());
		loandto.setLoanNumber(loan.getLoanNumber());
		loandto.setLoanType(loan.getLoanType());
		loandto.setMobileNumber(loan.getMobileNumber());
		loandto.setLoanPaid(loan.getLoanPaid());
		
		return loandto;
	}

}
