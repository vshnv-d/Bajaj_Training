package com.training.org;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Map<Integer, Order> orders = new HashMap<>();

        while (true) {
            System.out.println("\n===== E-Commerce Order System =====");
            System.out.println("1. Place Online Order");
            System.out.println("2. Place Store Order");
            System.out.println("3. Cancel Order");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            try {
                switch (choice) {

                    case 1:
                        System.out.print("Enter Order ID: ");
                        int oid1 = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Product Name: ");
                        String product1 = sc.nextLine();

                        System.out.print("Enter Amount: ");
                        double amount1 = sc.nextDouble();
                        sc.nextLine();

                        System.out.print("Enter Delivery Address: ");
                        String address = sc.nextLine();

                        Order onlineOrder = new OnlineOrder(oid1, product1, amount1, address);
                        onlineOrder.placeOrder();

                        orders.put(oid1, onlineOrder);
                        break;

                    case 2:
                        System.out.print("Enter Order ID: ");
                        int oid2 = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Product Name: ");
                        String product2 = sc.nextLine();

                        System.out.print("Enter Amount: ");
                        double amount2 = sc.nextDouble();
                        sc.nextLine();

                        System.out.print("Enter Store Location: ");
                        String location = sc.nextLine();

                        Order storeOrder = new StoreOrder(oid2, product2, amount2, location);
                        storeOrder.placeOrder();

                        orders.put(oid2, storeOrder);
                        break;

                    case 3:
                        System.out.print("Enter Order ID to cancel: ");
                        int cancelId = sc.nextInt();

                        if (!orders.containsKey(cancelId)) {
                            throw new InvalidOrderException("Order does not exist");
                        }

                        orders.get(cancelId).cancelOrder(cancelId);
                        break;

                    case 4:
                        System.out.println("Exiting...");
                        System.exit(0);

                    default:
                        System.out.println("Invalid choice");
                }

            } catch (InvalidOrderException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}