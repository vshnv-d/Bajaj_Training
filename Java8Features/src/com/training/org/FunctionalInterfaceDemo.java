package com.training.org;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class FunctionalInterfaceDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Predicate
		Predicate<Integer> isEven = n-> n%2 == 0;
		
		System.out.println(isEven.test(10));
		System.out.println(isEven.test(7));
		
		//Function
		Function<String, Integer> length = str->str.length();
		System.out.println(length.apply("Java"));
		
		//Consumer
		Consumer<String> print = msg->System.out.println(msg);
		print.accept("Hello Java");
		
		//Supplier
		Supplier<Double> random = ()->Math.random();
		System.out.println(random.get());
	}

}
