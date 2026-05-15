package com.training.org;

abstract class BankAccount{
	protected double balance;
	
	public BankAccount() {
		
	}
	
	public void deposit(double amount) {
		balance+=amount;
		System.out.println(amount + " Deposited");
	}
	public abstract void withdraw(double amount);

	@Override
	public String toString() {
		return "BankAccount [balance=" + balance + "]";
	}
	
}

class SavingAccount extends BankAccount{

	
	
	@Override
	public void withdraw(double amount) {
	if(balance<amount) {
		System.out.println("Balance is Low");
	}else {
		balance-=amount;
		System.out.println(amount+" Withdrawn");
	}
	}
	
}

class CurrentAccount extends BankAccount{
	private double overdraft=500.0;
	
	
	@Override
	public void withdraw(double amount) {
		
		if(balance+overdraft<amount) {
			System.out.println("Balance is Low");
		}else {
			balance-=amount;
			System.out.println(amount+" Withdrawn");
		}
	}
	
}



public class MainExample {

	public static void main(String[] args) {
		BankAccount sa = new SavingAccount();
		BankAccount ca = new CurrentAccount();
		sa.deposit(5000);
		ca.deposit(5000);
		System.out.println(sa);
		System.out.println(ca);
		sa.withdraw(3000);
		ca.withdraw(2000);
		System.out.println(sa);
		System.out.println(ca);
		

	}

}
