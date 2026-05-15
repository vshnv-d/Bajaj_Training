package com.training.org;

public class CreditCardPayment implements Payment{

	@Override
	public void pay(double number) {
		if(Payment.validateAmount(number))
			System.out.println(number+" has been paid successfully!");
		else
			System.out.println("Invalid Amount");
		
	}

}
