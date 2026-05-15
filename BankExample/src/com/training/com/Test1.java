package com.training.com;

import java.util.ArrayList;

public class Test1 {

	public static void main(String[] args) {
		
			ArrayList<Customer> custList = new ArrayList<Customer>();
			custList.add(new Customer("AAA", "Pune", "8498392729", 10000));
			custList.add(new Customer("BBB", "Mumbai", "978392729", 19000));
			custList.add(new Customer("CCC", "Nagpur", "789392729", 6000));
			custList.add(new Customer("DDD", "Latur", "889392729", 55000));
			
			
			for(Customer c: custList) {
				System.out.println(c);
			}
			

	}

}
