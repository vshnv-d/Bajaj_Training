package com.training.org;

public class WageEmployee extends Employee {
	private String month;
	private int workingHours;
	private int noOfDays;
	private double netSalary;
	public WageEmployee() {
		super();
		this.month = "";
		this.workingHours = 0;
		this.netSalary=0;
	}

	public WageEmployee(String month,int workingHours, int empId, String name, double basicSalary) {
		super(empId, name, basicSalary);
		this.month=month;
		this.workingHours=workingHours;
		this.netSalary=0;
	}

	public String getMonth() {
		return month;
	}

	public void setMonth(String month) {
		this.month = month;
	}

	public int getWorkingHours() {
		return workingHours;
	}

	public void setWorkingHours(int workingHours) {
		this.workingHours = workingHours;
	}
	
	
	
	public double getNetSalary() {
		return netSalary;
	}

	public void setNetSalary(double netSalary) {
		this.netSalary = netSalary;
	}

	public void CalculatWage() {
		switch(this.month){
		case "jan","Mar", "May", "July","Aug", "Oct","Dec":
			noOfDays=31;
			break;
		case "Apr", "June", "Sep", "Nov":
			noOfDays=30;
			break;
		case "Feb":
			noOfDays=29;
			break;
		default:
			System.out.println("Enter Correct Month");
		}
		
		setNetSalary((super.getBasicSalary()/noOfDays)*this.workingHours);
		System.out.println("Wages: "+ this.netSalary);
	}

	@Override
	public String toString() {
		return "WageEmployee [month=" + month + ", workingHours=" + workingHours + "]";
	}

	

}
