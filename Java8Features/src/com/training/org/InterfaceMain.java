package com.training.org;

public class InterfaceMain {

	public static void main(String[] args) {
		Car c = new Car();
		c.start();
	}

}

interface Vehicle{
	default void start() {
		System.out.println("Vehicle is starting...");
	}
}

class Car implements Vehicle{
	//Noneed to override
}
