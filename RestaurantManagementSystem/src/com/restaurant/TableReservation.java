package com.restaurant;

import java.sql.*;
import java.util.Scanner;

public class TableReservation {

    Scanner sc = new Scanner(System.in);
    public double tableCharge = 100;

    public void bookTable() {
        try {
            Connection con = DBConnection.getConnection();

            System.out.print("Date (YYYY-MM-DD): ");
            String date = sc.next();

            System.out.print("Time (HH:MM:SS): ");
            String time = sc.next();

            PreparedStatement ps = con.prepareStatement(
                    "SELECT table_number FROM tables WHERE table_number NOT IN " +
                            "(SELECT table_number FROM table_reservation WHERE reservation_date=? AND reservation_time=?)"
            );
            ps.setString(1, date);
            ps.setString(2, time);

            ResultSet rs = ps.executeQuery();
            boolean available = false;

            System.out.println("\n--- AVAILABLE TABLES ---");
            while (rs.next()) {
                available = true;
                System.out.println("Table " + rs.getInt("table_number"));
            }

            if (!available) {
                System.out.println("No tables available");
                return;
            }

            System.out.print("Select table number: ");
            int table = sc.nextInt();

            PreparedStatement insert =
                    con.prepareStatement(
                            "INSERT INTO table_reservation(table_number,reservation_date,reservation_time) VALUES(?,?,?)");
            insert.setInt(1, table);
            insert.setString(2, date);
            insert.setString(3, time);
            insert.executeUpdate();

            System.out.println("✅ Table booked");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
