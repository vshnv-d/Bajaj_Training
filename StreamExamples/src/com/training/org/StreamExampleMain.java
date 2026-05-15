package com.training.org;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class StreamExampleMain {
	public static void main(String[] args) {
		//Write a program to accept list of names and seperate according to initial letter
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of names: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        // Map to store names grouped by initial letter
        HashMap<Character, List<String>> map = new HashMap<>();

        // Accept names
        for (int i = 0; i < n; i++) {
            System.out.print("Enter name " + (i + 1) + ": ");
            String name = sc.nextLine();

            char initial = Character.toUpperCase(name.charAt(0));

            // If key not present, create new list
            map.putIfAbsent(initial, new ArrayList<>());

            // Add name to corresponding initial letter list
            map.get(initial).add(name);
        }

        // Display grouped names
        System.out.println("\nNames separated by initial letter:");
        for (Map.Entry<Character, List<String>> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        sc.close();
    }

		
	}

