package com.training.org;

import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

public class ZOrganization {

	public static void main(String[] args) {
		
		ArrayList<Employee> elist = new ArrayList<>();
		elist.add(new WageEmployee("jan", 8, 101, "v", 10000));
		
		ArrayList<String> techstack = new ArrayList<>();
		techstack.add("Java");
		techstack.add("MySql");
		techstack.add("Angular");
		
		Project p1 = new Project("Ecom App", "Fortis",techstack, elist, new Date(2026, 03, 13));
		System.out.println(p1);
		
		SalesEmployee se1=new SalesEmployee(6000,101,"Eshan", 10000);
		
		se1.calculateSalary(6000);
		System.out.println(se1);

		WageEmployee we1=new WageEmployee("jan",8,101,"Eshan", 10000);
		we1.CalculatWage();
		System.out.println(we1);
		
		
		ArrayList<Employee> empList = new ArrayList<Employee>();
		char ch;
		Scanner sc = new Scanner(System.in);

//		do {
//			System.out.println(
//					"\n1]Add\n2]Display\n3]Search\n4]Delete\n5]Update 10% extra salaryfor employee whose salary is less than 30000"
//							+ "\n6]Display all in ascending\n7]display records with salary more than average"
//							+ "\n8]Find highest paid employee\n9]calculate sum of salary\n");
//			System.out.println("Enter choice: ");
//			int choice = sc.nextInt();
//
//			switch (choice) {
//			case 1:
//				System.out.println("Enter empId");
//				int id = sc.nextInt();
//				System.out.println("Enter Name");
//				String name = sc.next();
//				System.out.println("Enter basic Salary");
//				double sal = sc.nextDouble();
//
//				empList.add(new Employee(id, name, sal));
//				System.out.println("Employee Added Successfully...");
//				break;
//
//			case 2:
//				for (Employee e : empList) {
//					System.out.println(e);
//				}
//				break;
//			case 3:
//				System.out.println("Enter Emp Id: ");
//				int empId = sc.nextInt();
//
//				for (Employee e : empList) {
//					if (e.getEmpId() == empId) {
//						System.out.println("Employee Found");
//						System.out.println(e);
//					} else {
//						System.out.println("Employee Not Found");
//					}
//				}
//				break;
//			case 4:
//				System.out.println("Enter emp Id:");
//				empId = sc.nextInt();
//				for (Employee e : empList) {
//					if (e.getEmpId() == empId) {
//						empList.remove(e);
//						System.out.println("Employee details deleted");
//						break;
//					}
//				}
//				break;
//
//			case 5:
//				for (Employee e : empList) {
//					if (e.getBasicSalary() < 30000) {
//						e.setBasicSalary(e.getBasicSalary() + (e.getBasicSalary() * 0.1));
//					}
//				}
//				break;
//
//			case 6:
//				empList.sort((e1, e2) -> e1.getName().compareToIgnoreCase(e2.getName()));
//				for (Employee e : empList) {
//					System.out.println(e);
//				}
//				break;
//
//			case 7:
//				double sum = 0;
//				double avg = 0;
//				int count = 0;
//				for (Employee e : empList) {
//					sum = sum + e.getBasicSalary();
//					count++;
//				}
//				avg = sum / count;
//				for (Employee e : empList) {
//					if (e.getBasicSalary() > avg) {
//						System.out.println(e);
//					}
//				}
//				break;
//			case 8:
//				
//				Employee e1 = new Employee();
//				for(Employee e:empList) {
//					if(e.getBasicSalary()>e1.getBasicSalary()) {
//						e1=e;
//					}
//				}
//				System.out.println(e1);
//				break;
//			
//			case 9:
//				sum=0;
//				for(Employee e: empList) {
//					sum+=e.getBasicSalary();
//				}
//				System.out.println("Sum of salary: "+sum);
//				break;
//			}
//			System.out.println("\nDo you want to continue...");
//			ch = sc.next().charAt(0);
//		} while (ch == 'y' || ch == 'Y');
	}

}
