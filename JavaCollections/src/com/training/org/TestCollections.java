package com.training.org;

import java.util.ArrayList;
import java.util.Iterator;

public class TestCollections {

	public static void main(String[] args) {
		ArrayList<String> a1 = new ArrayList<String>();
		a1.add("Sonu");
		a1.add("Hanumant");
		
		ArrayList<String> a2 = new ArrayList<>();
		a2.addAll(a1);
		Iterator itr = a1.iterator();
		
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
	}

}
