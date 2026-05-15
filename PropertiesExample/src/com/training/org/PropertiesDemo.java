package com.training.org;

import java.util.Enumeration;
import java.util.Properties;

public class PropertiesDemo {
	public static void main(String[] args) {
		
		Properties p = new Properties();
		
		p.put("Bawarchi", "Biryani");
		p.put("Blue Sea", "Tea");
		p.put("Niagara", "Haleem");
		
		System.out.println(p.getProperty("Bawarchi"));
		System.out.println(p.getProperty("Shivani"));
		
		System.out.println("\n\nTo print the values using Enumeration Interface");
		
		String str;
		
		Enumeration e = p.keys();
		while(e.hasMoreElements()) {
			str = (String) e.nextElement();
			System.out.println((str + " : "+p.getProperty(str)));
		}
	}
}
