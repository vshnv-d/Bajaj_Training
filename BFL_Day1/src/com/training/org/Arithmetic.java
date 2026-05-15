package com.training.org;

import java.util.Scanner;

class Calculation {
	public static void addition() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter num1 and num2");

		int n1 = sc.nextInt();
		int n2 = sc.nextInt();
		System.out.println("Addition " + (n1 + n2));
	}

	public static void Subtraction(int n1, int n2) {
		System.out.println("Subtraction " + (n1 - n2));
	}

	public static int Multiplication() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter num1 and num2");

		int n1 = sc.nextInt();
		int n2 = sc.nextInt();

		return n1 * n2;

	}

	public static double division(int n1, int n2) {
		return (double) n1 / n2;
	}

}

public class Arithmetic {
	public static void main(String[] args) {
		int num1;
		int num2;
		int choice;
		char ch;
		Scanner sc = new Scanner(System.in);

		do {
			System.out
					.println("1]Addition\n2]Subtraction\n3]Multiplication\n4]Division\n5]Exit\n\nEnter your choice\n");
			choice = sc.nextInt();
			switch (choice) {
			case 1:
				Calculation.addition();
				break;
			case 2:
				System.out.println("Enter num1 and num2");
				num1 = sc.nextInt();
				num2 = sc.nextInt();
				Calculation.Subtraction(num1, num2);
				break;
			case 3:
				System.out.println(Calculation.Multiplication());
				break;
			case 4:
				System.out.println("Enter num1 and num2");

				num1 = sc.nextInt();
				num2 = sc.nextInt();
				System.out.println(Calculation.division(num1, num2));
				break;

			}
			System.out.println("Do you want to continue...");
			ch = sc.next().charAt(0);
		} while (ch == 'y' || ch == 'Y');

	}
}
