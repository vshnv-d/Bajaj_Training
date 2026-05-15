package com.training.org;

public class StaticVariableExamples{
	public static void main(String[] args) {
		Player p1 = new Player("Virat");
		Player p2 = new Player("Rohit");

		System.out.println(p1);
		System.out.println(p2);
	}
}

class Player {

	static {
		System.out.println("Static block called first");
	}
	static String league = "IPL";
	String name;
	
	public Player(String name) {
		super();
		this.name = name;
	}

	@Override
	public String toString() {
		return "Player [name=" + name + "]";
	}
	
	
	
}


