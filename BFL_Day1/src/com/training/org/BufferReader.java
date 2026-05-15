package com.training.org;

import java.io.IOException;

import javax.swing.JOptionPane;



public class BufferReader {

	public static void main(String[] args) throws NumberFormatException, IOException {
		// TODO Auto-generated method stub\\
		
		int empId;
		String empName;
		double salary;
		
		//1st Way BufferdReader
		
//		BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
//		System.out.println("Enter EmpId");
//		empId = Integer.parseInt(input.readLine());
//		System.out.println("Enter Emp Name");
//
//		empName = input.readLine();
//		
//		System.out.println("Enter salary");
//		salary=Double.parseDouble(input.readLine());
//		System.out.println("\nEmployee Details are \nempId: "+empId+"\nempName: "+empName+"\nSalary: "+salary);
		
		
		//2nd Way Scanner
		
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter EmpId ");
//		empId = sc.nextInt();
//		
//		System.out.println("Enter Emp Name ");
//		empName = sc.next();
//		
//		System.out.println("Enter Emp Salary ");
//		salary = sc.nextDouble();
//		System.out.println("\nEmployee Details are------ \nempId: "+empId+"\nempName: "+empName+"\nSalary: "+salary);
		
		
		//3rd Way JOptionPane
		
		empId = Integer.parseInt(JOptionPane.showInputDialog("Enter empId"));
		empName = JOptionPane.showInputDialog("Enter your Name ");
		salary = Double.parseDouble(JOptionPane.showInputDialog("Enter Salary"));
		
		JOptionPane.showMessageDialog(null, "Employee Details are------ \nempId: "+empId+"\nempName: "+empName+"\nSalary: "+salary);
		JOptionPane.showInternalMessageDialog(null, "Employee Details are------ \nempId: "+empId+"\nempName: "+empName+"\nSalary: "+salary);
	}

}
