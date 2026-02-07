package com.loans.loans.dto;

import org.springframework.stereotype.Component;

import jakarta.persistence.Entity;


@Component
public class Loandto {
	
	String loanType;
	double loanAmount;
	double loanPaid;
	long loanNumber;
	String mobileNumber;
    private double outStandingAmount;
	
	public Loandto() {
		super();
	}
	
	
	public Loandto(String loanType, double loanAmount, double loanPaid, long loanNumber) {
		super();
		this.loanType = loanType;
		this.loanAmount = loanAmount;
		this.loanPaid = loanPaid;
		this.loanNumber = loanNumber;
	}
	
	
	public String getLoanType() {
		return loanType;
	}
	public void setLoanType(String loanType) {
		this.loanType = loanType;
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
	public long getLoanNumber() {
		return loanNumber;
	}
	public void setLoanNumber(long loanNumber) {
		this.loanNumber = loanNumber;
	}
	public String getMobileNumber() {
		return mobileNumber;
	}
	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}
	

}
	