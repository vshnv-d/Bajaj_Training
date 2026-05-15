package com.training.org;

public class StaticBlockExample {
	static int num;
	static {
		num=100;
		System.out.println("Calling static block before main function");
	}
	
	public static void main(String[] args) {
		System.out.println("Main Function called");
		System.out.println("Value of num: "+ num);
	}

}
