package com.training.org;

class Example{

	public Example() {
		System.out.println("Example Constructor");
	}
	
	public void myMessage() {
		System.out.println("Welocome to debugging block");
	}
	
}

public class DebugExample {

	public static void main(String[] args) {
		
		System.out.println("First Line to Execute");
		Example e1 = new Example();
		e1.myMessage();
	}

}
