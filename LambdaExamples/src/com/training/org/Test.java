package com.training.org;

import java.util.Arrays;
import java.util.List;

public class Test {
	public static void main(String[] args) {
		
		List<Integer> list = Arrays.asList(5,2,5,1, 8);
//		Collections.sort(list, (a,b)->a - b);
//		System.out.println(list);
		
		list.stream()
		.filter(n-> n%2 ==0)
		.forEach(n -> System.out.println(n));
	}
}
