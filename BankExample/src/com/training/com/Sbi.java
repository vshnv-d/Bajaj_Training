package com.training.com;

import java.util.ArrayList;

public class Sbi extends Bank{
	
	private double savingBankInterestRate;
	private double FDRates;
	private double currentAccountRates;
	private ArrayList<Customer> custList;
	public Sbi() {
		this.savingBankInterestRate=0.0;
		this.FDRates=0.0;
		this.currentAccountRates=0.0;
		this.custList=new ArrayList<>();
	}
	public Sbi(String bankName, String bankLoc, double savingBankInterestRate, 
			double FDRates, double currentAccountRates, ArrayList<Customer> custList) {
		super(bankName, bankLoc);
		this.savingBankInterestRate=savingBankInterestRate;
		this.FDRates=0.0;
		this.currentAccountRates=currentAccountRates;
		this.custList=new ArrayList<>();
	}
	
	
	public void calcRateOfInterestRateForFD(int duration) {
		
	}
	
}
