package com.training.org;

public class TryCatchExample {

	public static void main(String[] args) {
		try {
			int a=10;
			int b=0;
			int result = a/b;
			System.out.println(result);
		} catch (ArithmeticException e) {
			System.out.println("Can not divide by zero"+e.getStackTrace());
			System.out.println("Can not divide by zero"+e.getMessage());
			e.printStackTrace();
		}catch (Exception e) {
			// syso: handle exception
			System.out.println(e.getMessage());
		}
		finally {
			System.out.println("ThankYou");

		}
		

	}

}
