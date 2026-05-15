package com.training.org;

import java.util.ArrayList;

public class ComplexMain {

	public static void main(String[] args) {
		Complex c1 = new Complex();
		System.out.println(c1);
		Complex c2 = new Complex(2, 4);
		System.out.println(c2);
		//c2.showValues();
		
		ArrayList<Complex> complexList= new ArrayList<Complex>();
		
		complexList.add(new Complex(10,30));
		complexList.add(new Complex(12,3));
		complexList.add(new Complex(1,3));
		complexList.add(new Complex(6,3));
		complexList.add(new Complex(4,10));
		
		for(Complex comp:complexList) {
//			comp.showValues();
			System.out.println(comp);
		}

	}

}
