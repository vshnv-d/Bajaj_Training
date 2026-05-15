package com.training.org;

abstract class Employee {
	protected String name;
	protected int id;
	public Employee(String name, int id) {
		super();
		this.name = name;
		this.id = id;
	}
	
	public abstract double calculateSalary();
	
	public void displayInfo() {
		System.out.println("Id: "+id+" Name: "+ name+ " Salary: "+ calculateSalary());
	}
}

class FullTimeEmployee extends Employee{
	private double MonthlySalary;

	public FullTimeEmployee(String name, int id,double monthlySalary) {
		super(name, id);
		MonthlySalary = monthlySalary;
	}

	@Override
	public double calculateSalary() {
		return MonthlySalary;
		
	}
	
	
	
}

class Intern extends Employee{

	private double hourlyRate;
	private double hoursWorked;
	
	
	
	public Intern(String name, int id, double hoursWorked, double hourlyRate) {
		super(name, id);
		this.hourlyRate = hourlyRate;
		this.hoursWorked = hoursWorked;
	}

	@Override
	public double calculateSalary() {
		return hourlyRate*hoursWorked;
	}
	
}

public class Main{
	
	public static void main(String[] args) {
		Employee ft = new FullTimeEmployee("vrd", 101, 10000);
		Employee intern1 = new Intern("BBB", 103, 10, 900);
		
		ft.calculateSalary();
		ft.displayInfo();
		intern1.calculateSalary();
		intern1.displayInfo();
	}
	
	
}
