package com.jobportal;

import java.sql.*;
import java.util.Scanner;

public class UserOperations {

    Scanner sc = new Scanner(System.in);

    // Register
    public void register() {
        try {
            Connection con = DBConnection.getConnection();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            System.out.print("Enter Password: ");
            String password = sc.nextLine();

            String query = "INSERT INTO users(name,email,password) VALUES(?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password);

            ps.executeUpdate();
            System.out.println("✅ Registered Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Login
    public int login() {
        int userId = -1;

        try {
            Connection con = DBConnection.getConnection();

            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            System.out.print("Enter Password: ");
            String password = sc.nextLine();

            String query = "SELECT * FROM users WHERE email=? AND password=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                userId = rs.getInt("user_id");
                System.out.println("✅ Login Successful!");
            } else {
                System.out.println("❌ Invalid Credentials!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return userId;
    }
}
