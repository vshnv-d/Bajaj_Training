package com.training.org;

import java.util.Arrays;
import java.util.List;

public class EmpSalary {

	public static void main(String[] args) {
		List<Integer> empSal = Arrays.asList(10000, 20000, 30000);
		
		int sum = empSal.stream()
				.reduce(0, (a, b)->a+b);
		
		System.out.println(sum);

	}

}
