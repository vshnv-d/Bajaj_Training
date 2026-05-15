package com.training.org;

import java.util.Enumeration;
import java.util.Vector;

public class EnumeratorMain {

	public static void main(String[] args) {
		Vector<String> v = new Vector<>();
		v.add("Umesh");
		v.addElement("Irfan");
		v.addElement("Kumar");
		
		
		Enumeration e = v.elements();
		while(e.hasMoreElements()) {
			System.out.println(e.nextElement());
		}

	}

}
