package com.training.org;

class CounterClass{
	private static int counter=0;
	private String name;
	private int age;
	
	
	public CounterClass() {
		super();
		counter+=1;
		this.name = "Eshan";
		this.age = 16;
	}
	
	public static void count() {
		System.out.println("Counter : "+counter);
	}
}



public class StaticCounter {
	

	public static void main(String[] args) {
		CounterClass c1 = new CounterClass();
		CounterClass c2 = new CounterClass();
		CounterClass c3 = new CounterClass();
		CounterClass c4 = new CounterClass();
		
		CounterClass.count();
	}

}
