package com.restaurant;

import java.sql.*;
import java.util.Scanner;

public class Menu {

    Scanner sc = new Scanner(System.in);

    public void showMenu() {
        try {
            Connection con = DBConnection.getConnection();
            ResultSet rs = con.prepareStatement("SELECT * FROM menu").executeQuery();

            System.out.println("\n--- MENU ---");
            while (rs.next()) {
                System.out.println(
                        rs.getInt("item_id") + ". " +
                                rs.getString("item_name") +
                                " - Rs." + rs.getDouble("price")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void addItem() {
        try {
            System.out.print("Item name: ");
            String name = sc.next();

            System.out.print("Price: ");
            double price = sc.nextDouble();

            Connection con = DBConnection.getConnection();
            PreparedStatement ps =
                    con.prepareStatement("INSERT INTO menu(item_name,price) VALUES(?,?)");
            ps.setString(1, name);
            ps.setDouble(2, price);
            ps.executeUpdate();

            System.out.println("✅ Item added");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void removeItem() {
        try {
            showMenu();
            System.out.print("Enter Item ID to remove: ");
            int id = sc.nextInt();

            Connection con = DBConnection.getConnection();
            PreparedStatement ps =
                    con.prepareStatement("DELETE FROM menu WHERE item_id=?");
            ps.setInt(1, id);
            ps.executeUpdate();

            System.out.println("❌ Item removed");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
