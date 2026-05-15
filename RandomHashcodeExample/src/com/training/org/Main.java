package com.training.org;
//Write a program to generate some random hash code for users


import java.util.Random;

public class Main {
    public static String generateHash(int length) {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder hash = new StringBuilder();
        Random random = new Random();

        for (int i = 0; i < length; i++) {
            hash.append(chars.charAt(random.nextInt(chars.length())));
        }
        return hash.toString();
    }

    public static void main(String[] args) {
        System.out.println("Hash: " + generateHash(10));
        System.out.println("Hash: " + generateHash(10));
    }
}