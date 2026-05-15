package com.training.org;

import java.util.Scanner;

public class Maxnum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter 4 num: ");
		int n1 = sc.nextInt();
		int n2 = sc.nextInt();
		int n3 = sc.nextInt();
		int n4 = sc.nextInt();
		
		if(n1>n2 && n1>n3 && n1>n4) {
			System.out.println(n1+" n1 is greatest");
		}
		else if(n2>n3 && n2>n4) {
			System.out.println(n2+" n2 is greatest");
		}
		else if(n3>n4) {
			System.out.println(n3+" n3 is greatest");
		}
		else {
			System.out.println(n4+" n4 is greatest");
		}

	}

}
