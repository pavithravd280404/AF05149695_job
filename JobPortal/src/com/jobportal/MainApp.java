package com.jobportal;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        UserOperations userOps = new UserOperations();
        JobOperations jobOps = new JobOperations();

        int userId;

        while (true) {
            System.out.println("\n===== JOB PORTAL =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    userOps.register();
                    break;

                case 2:
                    userId = userOps.login();

                    if (userId != -1) {
                        while (true) {
                            System.out.println("\n1. View Jobs");
                            System.out.println("2. Apply Job");
                            System.out.println("3. Logout");

                            System.out.print("Choose: ");
                            int ch = sc.nextInt();

                            switch (ch) {
                                case 1:
                                    jobOps.viewJobs();
                                    break;
                                case 2:
                                    jobOps.applyJob(userId);
                                    break;
                                case 3:
                                    System.out.println("Logged out!");
                                    break;
                            }
                            if (ch == 3) break;
                        }
                    }
                    break;

                case 3:
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}