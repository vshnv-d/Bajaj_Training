package com.training.com;

public class Bank {
	private String bankName;
	private String bankLoc;
	public Bank(String bankName, String bankLoc) {
		super();
		this.bankName = bankName;
		this.bankLoc = bankLoc;
	}
	public Bank() {
		super();
	}
	public String getBankName() {
		return bankName;
	}
	public void setBankName(String bankName) {
		this.bankName = bankName;
	}
	public String getBankLoc() {
		return bankLoc;
	}
	public void setBankLoc(String bankLoc) {
		this.bankLoc = bankLoc;
	}
	@Override
	public String toString() {
		return "Bank [bankName=" + bankName + ", bankLoc=" + bankLoc + "]";
	}
	
	
	
}
