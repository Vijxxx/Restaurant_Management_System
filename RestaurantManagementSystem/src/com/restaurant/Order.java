package com.restaurant;

import java.sql.*;
import java.util.Scanner;

public class Order {

    Scanner sc = new Scanner(System.in);
    public double foodBill = 0;

    public void orderFood() {
        try {
            Connection con = DBConnection.getConnection();

            while (true) {
                ResultSet rs =
                        con.prepareStatement("SELECT * FROM menu").executeQuery();

                System.out.println("\n--- SELECT FOOD ---");
                while (rs.next()) {
                    System.out.println(
                            rs.getInt("item_id") + ". " +
                                    rs.getString("item_name") +
                                    " - Rs." + rs.getDouble("price")
                    );
                }

                System.out.print("Select Item ID (0 to finish): ");
                int id = sc.nextInt();
                if (id == 0) break;

                System.out.print("Quantity: ");
                int qty = sc.nextInt();

                PreparedStatement ps =
                        con.prepareStatement("SELECT price FROM menu WHERE item_id=?");
                ps.setInt(1, id);
                ResultSet item = ps.executeQuery();

                if (item.next()) {
                    double price = item.getDouble("price");
                    double total = price * qty;
                    foodBill += total;
                    System.out.println("Added Rs." + total);
                }
            }

            System.out.println("Food ordering completed");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
