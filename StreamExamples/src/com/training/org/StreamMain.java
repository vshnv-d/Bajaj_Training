package com.training.org;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> list = Arrays.asList(1, 2, 3, 4, 5);
		
		//1
		list.stream()
		.map(n->n*n)
		.forEach(System.out::println);
		
		//2
		
		List<Integer> evenList = list.stream().filter(n->n%2==0).collect(Collectors.toList());
		System.out.println(evenList);
		
		//3
		long count = list.stream()
				.filter(n->n > 3)
				.count();
		System.out.println(count);
		
	}

}
