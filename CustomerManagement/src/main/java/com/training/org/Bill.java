package com.training.org;

import java.util.Date;

public class Bill {
	int billId;
	int custId;
	String product;
	int quantity;
	double totalAmount;
	
	
	public Bill(int billId, int custId, String product, int quantity, double totalAmount) {
		super();
		this.billId = billId;
		this.custId = custId;
		this.product = product;
		this.quantity = quantity;
		this.totalAmount = totalAmount;
	}
	
	
}
