package com.loans.loans.DAO;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.loans.loans.Entity.Loan;

@Repository
public interface LoanRepo extends JpaRepository<Loan, Long>{

	Loan findByMobileNumber(String mobileNumber);
	

}
