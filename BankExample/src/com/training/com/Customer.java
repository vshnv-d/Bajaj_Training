package com.training.com;

import java.util.Scanner;

public class Customer {
	private String custName;
	private String custAddress;
	private String custMobileNo;
	private double accBal;
	
	Scanner sc = new Scanner(System.in);
	
	public Customer() {
		this.custName = "";
		this.custAddress = "";
		this.custMobileNo="";
		this.accBal=0.0;
	}

	public Customer(String custName, String custAddress, String custMobileNo, double accBal) {
		super();
		this.custName = custName;
		this.custAddress = custAddress;
		this.custMobileNo = custMobileNo;
		this.accBal = accBal;
	}

	public String getCustName() {
		return custName;
	}

	public void setCustName(String custName) {
		this.custName = custName;
	}

	public String getCustAddress() {
		return custAddress;
	}

	public void setCustAddress(String custAddress) {
		this.custAddress = custAddress;
	}

	public String getCustMobileNo() {
		return custMobileNo;
	}

	public void setCustMobileNo(String custMobileNo) {
		this.custMobileNo = custMobileNo;
	}

	public double getAccBal() {
		return accBal;
	}

	public void setAccBal(double accBal) {
		this.accBal = accBal;
	}

	
	public void  deposit() {
		int amount;
		System.out.println("Enter amount to deposit ");
		amount = sc.nextInt();
		this.accBal = amount;
		System.out.println(amount + "has deposted to account!");
	}
	
	public void withdraw() {
		if(this.accBal!=0) {
			System.out.println("Enter amount");
			int amount = sc.nextInt();
			
			if(this.accBal>amount) {
				this.accBal-=amount;
				System.out.println(amount+" withdrawn from account");
			}
			else {
				System.out.println("Insufficient account balance");
			}
			
		}
	}
	
	
	@Override
	public String toString() {
		return "Customer [custName=" + custName + ", custAddress=" + custAddress + ", custMobileNo=" + custMobileNo
				+ ", accBal=" + accBal + "]";
	}
	
	
}
