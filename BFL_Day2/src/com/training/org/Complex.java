package com.training.org;

public class Complex {

	private int real;
	private int imag;

	public Complex() {
		System.out.println("Default Constructor called!");
		this.real = 0;
		this.imag = 0;
	}

	public Complex(int real, int imag) {
		System.out.println("Parameterized Constructor called!");

		this.real = real;
		this.imag = imag;
	}

	public int getReal() {
		return real;
	}

	public void setReal(int real) {
		this.real = real;
	}

	public int getImag() {
		return imag;
	}

	public void setImag(int imag) {
		this.imag = imag;
	}

	@Override
	public String toString() {
		return "Complex [real=" + real + ", imag=" + imag + "]";
	}

//	public void showValues() {
//		System.out.println("Complex values are "+this.real+"+"+this.imag+"i");
//	}

	
	
}
