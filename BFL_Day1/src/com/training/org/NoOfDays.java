package com.training.org;

import java.util.Scanner;

public class NoOfDays {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		
		System.out.println("Enter name of month");
		String month = sc.next();
		char ch;
		
		do {
		switch(month) {
		
		case "jan","Mar", "May", "July","Aug", "Oct","Dec":
			System.out.println("31 days");
			break;
		case "Apr", "June", "Sep", "Nov":
			System.out.println("30 days");
			break;
		case "Feb":
			System.out.println("28 or 29 days");
			break;
		default:
			System.out.println("Enter Correct Month");
		}
		System.out.println("Do you want to continue...");
		ch=sc.next().charAt(0);
		}while(ch == 'y'|| ch=='Y');

	}

}
