package com.training.org;

public class StaticExampleMain {

	public static void main(String[] args) {
		int result = MathUtils.add(10, 20);
		System.out.println("Result : "+ result);

	}

}

interface MathUtils{
	static int add(int a, int b) {
		return a+b;
	}
}
