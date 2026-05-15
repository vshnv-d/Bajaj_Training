package com.training.org;

import java.util.Arrays;
import java.util.Scanner;

public class assign1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		//1.write name starting with specific char
		//2.search for particular name
		//3. replace the name
		//4. find palindrome names in list
		//5.Display all names in ascending
		//6.Append new friend in list
		//7.Find names whose starting letter is not in capital letters and replace with InitCapital
		//8.Find name having minimum letters
		//9.Find name having maximum letters 
		
		String[] arr= {"vaishnavi", "Sahil", "roshan", "Yash", "VRV"};
		
//		//1
//		System.out.println("Enter char");
//		String ch=sc.next();
//		for(String s:arr) {
//			if(s.charAt(0)==ch.charAt(0)) {
//				System.out.println(s);
//			}
//		}
//		
//		//2
//		System.out.println("\nEnter Name: ");
//		String name=sc.next();
//		for(String s:arr) {
//			if(s.equals(name)) {
//				System.out.println(name+" Name Found!");
//			}
//		}
//		
//		//3
//		System.out.println("\nEnter name you want to replace");
//		String oldName=sc.next();
//		System.out.println("\nEnter new name: ");
//		String newName=sc.next();
//		
//		for(int i=0;i<arr.length;i++) {
//			if(arr[i].equals(oldName)) {
//				arr[i]=newName;
//			}
//		}
		
//		//4
//		for(String s:arr) {
//		
//			StringBuilder str=new StringBuilder(s);
//			str.reverse();
//			if(s.equals(str)) {
//				System.out.println(s);
//			}
//			
//		}
		
		
		//5
//		Arrays.sort(arr);
//		
//		//Print arr
//		for(String s:arr) {
//			System.out.println(s);
//		}
//
//		//6
//		String[] newArr=new String[arr.length+1];
//		
//		newArr = arr;
//		
//		System.out.println("Enter new friend");
//		String ss=sc.next();
//		newArr[arr.length+1]=ss;
//		
//		//Print arr
//		for(String s:newArr) {
//			System.out.println(s);
//		}
		
		
		//7
		for(String s:arr) {
			if(s.charAt(0)>=97) {
				
			}
		}
		
		
		//8
		String min=null;
		int len=arr[0].length();
		for(String s:arr) {
			
			
			if(s.length()<len) {
				min=s;
				len=min.length();
				
			}
			
		}
		System.out.println(min);
		
		
		
		//9
		String max=null;
		
		for(String s:arr) {
			
			
			if(s.length()>len) {
				max=s;
				len=max.length();
				
			}
			
		}
		System.out.println(max);
		
		
		
		
	}

}
