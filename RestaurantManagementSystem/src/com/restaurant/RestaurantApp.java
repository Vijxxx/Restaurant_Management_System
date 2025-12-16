package com.restaurant;

import java.util.Scanner;

public class RestaurantApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Menu menu = new Menu();
        Order order = new Order();
        TableReservation table = new TableReservation();

        while (true) {
            System.out.println("\n===== RESTAURANT SYSTEM =====");
            System.out.println("1. Order Food");
            System.out.println("2. Book Table");
            System.out.println("3. Add Food Item");
            System.out.println("4. Remove Food Item");
            System.out.println("5. Generate Bill & Exit");

            System.out.print("Choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    order.orderFood();
                    break;
                case 2:
                    table.bookTable();
                    break;
                case 3:
                    menu.addItem();
                    break;
                case 4:
                    menu.removeItem();
                    break;
                case 5:
                    System.out.println("\n----- FINAL BILL -----");
                    System.out.println("Food Bill: Rs." + order.foodBill);
                    System.out.println("Table Charge: Rs." + table.tableCharge);
                    System.out.println("TOTAL: Rs." + (order.foodBill + table.tableCharge));
                    System.out.println("Thank you!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
