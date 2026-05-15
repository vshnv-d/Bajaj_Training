package com.training.org;

import java.util.HashMap;
import java.util.Map;

public class MapExample {

	public static void main(String[] args) {
		Map<Integer, String> map = new HashMap<>();
		map.put(1, "Java");
		map.put(2, "Python");
		
		map.forEach((key, value)-> System.out.println(key + "=>"+value));

	}

}
