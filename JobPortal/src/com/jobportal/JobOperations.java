package com.jobportal;

import java.sql.*;
import java.util.Scanner;

public class JobOperations {

    Scanner sc = new Scanner(System.in);

    // View Jobs
    public void viewJobs() {
        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM jobs";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            System.out.println("\n--- Available Jobs ---");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("job_id") + " | " +
                        rs.getString("title") + " | " +
                        rs.getString("company") + " | " +
                        rs.getString("location")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Apply Job
    public void applyJob(int userId) {
        try {
            Connection con = DBConnection.getConnection();

            System.out.print("Enter Job ID to apply: ");
            int jobId = sc.nextInt();

            String query = "INSERT INTO applications(user_id, job_id) VALUES(?,?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, userId);
            ps.setInt(2, jobId);

            ps.executeUpdate();
            System.out.println("✅ Applied Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
