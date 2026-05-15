package com.training.org;

import java.util.ArrayList;
import java.util.List;

class Student{
	int id;
	String name;
	public Student(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	
	
}



public class SortingObjectsExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Student> list = new ArrayList<>();
		list.add(new Student(1, "Ram"));
		list.add(new Student(2, "Amit"));
		
		//list.sort((s1, s2)->s);
	}

}
