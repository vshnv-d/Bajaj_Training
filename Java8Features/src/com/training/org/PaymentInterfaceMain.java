package com.training.org;

public class PaymentInterfaceMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Payment payObj = new CreditCardPayment();
//		payObj.logTransaction(10000);
//		payObj.pay(-34);
//		
//		
//		Calculate calc = new Calculate() {
//			
//			@Override
//			public int add(int a, int b) {
//				
//				return a+b;
//			}
//		};
//		
//		System.out.println(calc.add(100, 200));
		
		CustomerFilter custFilter = name->name.startsWith("A");
		System.out.println(custFilter.apply("Eshan"));
		System.out.println(custFilter.apply("Anish"));

		
		
		System.out.println("End");
		
	
	}

}






