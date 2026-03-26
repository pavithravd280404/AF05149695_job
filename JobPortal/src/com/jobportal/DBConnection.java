package com.jobportal;   // or com.bank (match your project)

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {
        Connection con = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/jobportal", // change if needed
                "root",
                "root123"
            );

        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }

    // ✅ MAIN METHOD (IMPORTANT)
    public static void main(String[] args) {

        System.out.println("Testing DB Connection...");

        Connection con = getConnection();

        if (con != null) {
            System.out.println("✅ Connected Successfully!");
        } else {
            System.out.println("❌ Connection Failed!");
        }
    }
}