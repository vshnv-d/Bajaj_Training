package com.training.org;


import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        CustomerDao dao = new CustomerDao();
       // ExcelReport report = new ExcelReport();

        while (true) {
            System.out.println("\n1 Add Customer");
            System.out.println("2 Display Customers");
            System.out.println("3 Find Customer");
            System.out.println("4 Generate Excel Report");
            System.out.println("5 Most Valuable Customers");
            System.out.println("6 Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Enter ID Name Address Mobile");
                    Customer c = new Customer(
                        sc.nextInt(),
                        sc.next(),
                        sc.next(),
                        sc.next()
                    );
                    dao.addCustomer(c);

                    System.out.println("Add Bill Details:");
                    Bill b = new Bill(
                        sc.nextInt(),
                        c.custId,
                        sc.next(),
                        sc.nextInt(),
                        sc.nextDouble()
                    );
                    dao.addBill(b);
                    break;

                case 2:
                    dao.displayCustomers();
                    break;

                case 3:
                    System.out.println("Enter ID:");
                    dao.findCustomer(sc.nextInt());
                    break;

                case 4:
                    //report.generateReport();
                    break;

                case 5:
                    dao.mostValuableCustomers();
                    break;

                case 6:
                    System.exit(0);
            }
        }
    }
}
