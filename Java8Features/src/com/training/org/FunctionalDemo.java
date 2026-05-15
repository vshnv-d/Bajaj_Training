package com.training.org;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class FunctionalDemo {

	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(10,20,30,40,50);
		
		Predicate<Integer> isEven = n->n%2==0;
		
		Function<Integer, Integer> square = n->n*n;
		
		Consumer<Integer> print = n->System.out.println();
		
		Supplier<Integer> random = ()->new Random().nextInt(100);
		
		list.stream()
		.filter(isEven)//predicate
		.map(square)//Function
		.forEach(print);//Consumer
		
		System.out.println("Random Number "+ random.get());

	}

}
