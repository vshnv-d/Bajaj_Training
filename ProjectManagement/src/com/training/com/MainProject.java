package com.training.com;

import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;

public class MainProject {
	private static boolean b;

	public static void main(String[] args) {
		ArrayList<Project> listOfProject = new ArrayList<Project>();
		ArrayList<String> members = new ArrayList<String>();
		members.add("Anand");
		members.add("Pratik");
		members.add("Trisha");
		members.add("Eshan");

		listOfProject.add(new Project("Java Project", "Om Patil", members, new Date()));
		listOfProject.add(new Project("Python Project", "Shanti Patil", members, new Date()));
		listOfProject.add(new Project("AI Project", "Om Patil", members, new Date()));


		Iterator itr = listOfProject.iterator();
		
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
	}

}
