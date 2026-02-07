package com.loans.loans.Entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.Generated;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Loan extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO, generator = "native")
	public long loanId;

    private long loanNumber;
    private String loanType;
    private String mobileNumber;
    private double loanAmount;
    private double loanPaid;
    private double outStandingAmount;
	
	public Loan() {
		super();
	}

	public Loan(LocalDateTime createdAt, String createdBy, LocalDateTime updatedAt, String updatedBy, long loanId,
			long loanNumber, String loanType, String mobileNumber, double loanAmount, double loanPaid) {
		super(createdAt, createdBy, updatedAt, updatedBy);
		this.loanId = loanId;
		this.loanNumber = loanNumber;
		this.loanType = loanType;
		this.mobileNumber = mobileNumber;
		this.loanAmount = loanAmount;
		this.loanPaid = loanPaid;
	}

	public long getLoanId() {
		return loanId;
	}

	public void setLoanId(long loanId) {
		this.loanId = loanId;
	}

	public long getLoanNumber() {
		return loanNumber;
	}

	public void setLoanNumber(long loanNumber) {
		this.loanNumber = loanNumber;
	}

	public String getLoanType() {
		return loanType;
	}

	public void setLoanType(String loanType) {
		this.loanType = loanType;
	}

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public double getLoanAmount() {
		return loanAmount;
	}

	public void setLoanAmount(double loanAmount) {
		this.loanAmount = loanAmount;
	}

	public double getLoanPaid() {
		return loanPaid;
	}

	public void setLoanPaid(double loanPaid) {
		this.loanPaid = loanPaid;
	}

    public double getOutStandingAmount(){ return outStandingAmount; }

    public void setOutStandingAmount(double outStandingAmount){ this.outStandingAmount = outStandingAmount; }

}
