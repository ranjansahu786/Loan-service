package com.loans.loans.services;

import java.time.LocalDateTime;
import java.util.Random;

import com.loans.loans.constants.LoanConstants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.loans.loans.DAO.LoanRepo;
import com.loans.loans.Entity.Loan;
import com.loans.loans.dto.Loandto;
import com.loans.loans.mapper.LoanMapper;

import jakarta.transaction.Transactional;

@Service
public class LoanserviceImplementation implements LoanServices {

	@Autowired
	LoanRepo loanrepo;

	@Autowired
	LoanMapper mapper;

	@Override
	@Transactional
	public Loandto createLoan(Loandto loandtoinput) {

		Loan loan = mapper.convertToLoan(loandtoinput);
		long loanNumber = 1000000000L+new Random().nextInt(900000000);
		LocalDateTime dateTime = LocalDateTime.now();
		loan.setCreatedAt(dateTime);
		loan.setCreatedBy("RR83207");
        loan.setLoanType(LoanConstants.HOME_LOAN);
        loan.setLoanAmount(LoanConstants.NEW_LOAN_LIMIT);
        loan.setOutStandingAmount(LoanConstants.NEW_LOAN_LIMIT);
        loan.setLoanPaid(0);
        loan.setLoanNumber(loanNumber);
		Loan savedLoan = loanrepo.save(loan);
		Loandto loandto = mapper.convertToLoanDto(savedLoan);
		return loandto;

	}

	@Override
	public Loandto getLoan(String mobileNumber) {

		Loan loan = loanrepo.findByMobileNumber(mobileNumber);
		Loandto loandto = mapper.convertToLoanDto(loan);
		return loandto;
	}

	@Override
	@Transactional
	public Loandto deleteLoan(String mobileNumber) {

		Loan loan = loanrepo.findByMobileNumber(mobileNumber);
		loanrepo.delete(loan);
		Loandto deletedLoan = mapper.convertToLoanDto(loan);
		return deletedLoan;

	}

}
