package org.example;

import org.example.dao.EmployeeDAOImpl;
import org.example.model.Employee;
import org.example.util.DBConnection;

import java.sql.*;
import java.util.Scanner;

import java.util.logging.Level;
import java.util.logging.Logger;



public class Main {
    private static final Logger logger = Logger.getLogger(Main.class.getName());


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LoginService loginService = new LoginService();
        EmployeeDAOImpl dao = new EmployeeDAOImpl();

        logger.info("Application started.");
        try (Connection conn = DBConnection.getConnection()) {
            while (true) {
                System.out.println("\n===== EMPLOYEE PAYROLL MENU =====");
                System.out.println("1. Add Employee");
                System.out.println("2. Update Employee");
                System.out.println("3. Delete Employee");
                System.out.println("4. View All Employees");
                System.out.println("5. Generate Payroll");
                System.out.println("6. View Payroll");
                System.out.println("7. Exit");
                System.out.print("Enter your choice: ");

                int choice;
                try {
                    choice = Integer.parseInt(sc.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println(" Invalid choice! Please enter a number between 1–7.");
                    continue;
                }

                // Login required for sensitive operations
                if (choice >= 1 && choice <= 5) {
                    if (!loginService.validateUser(sc)) {
                        System.out.println(" Access Denied!");
                        continue;
                    }
                }

                switch (choice) {
                    case 1 -> {
                        System.out.println("\n--- ADD NEW EMPLOYEE ---");
                        dao.addEmployee(new Employee(0, "", "", "", 0.0)); // logic handled inside DAO
                    }

                    case 2 -> {
                        System.out.print("Enter Employee ID to Update: ");
                        try {
                            int empId = Integer.parseInt(sc.nextLine());
                            dao.updateEmployee(empId);
                        } catch (Exception e) {
                            System.out.println(" Invalid input! Please enter a numeric Employee ID.");
                        }
                    }


                    case 3 -> {
                        while (true) {
                            System.out.print("Enter Employee ID to Delete (or type 'exit' to return): ");
                            String input = sc.nextLine().trim();


                            if (input.equalsIgnoreCase("exit")) {
                                System.out.println("↩ Returning to Main Menu...\n");
                                break;
                            }


                            int empId;
                            try {
                                empId = Integer.parseInt(input);
                            } catch (NumberFormatException e) {
                                System.out.println(" Invalid input! Please enter a numeric Employee ID.\n");
                                continue;
                            }


                            try {
                                boolean deleted = dao.deleteEmployee(empId); // returns true if successful
                                if (deleted) {
                                    System.out.println(" Employee and Payroll deleted successfully!\n");
                                    break;
                                } else {
                                    System.out.println(" Employee ID not found. Please try again or type 'exit' to return.\n");
                                }
                            } catch (SQLException e) {
                                System.out.println(" Database error: " + e.getMessage());
                            }
                        }
                    }



                    case 4 -> {
                        System.out.println("\n--- VIEW ALL EMPLOYEES ---");
                        dao.viewAllEmployees();
                    }
                    case 5 -> {
                        try {
                            dao.generatePayroll(0);
                        } catch (SQLException e) {
                            logger.log(Level.SEVERE, "Error generating payroll", e);
                            System.out.println(" Database error: " + e.getMessage());
                        }
                    }


                    case 6 -> {
                        try {
                            dao.viewPayroll();
                        } catch (Exception e) {
                            System.out.println(" Error displaying payroll records: " + e.getMessage());
                        }
                    }


                    case 7 -> {
                        System.out.println(" Exiting the system...");
                        System.exit(0);
                    }

                    default -> System.out.println(" Invalid choice! Please enter between 1–7.");
                }
            }
        } catch (Exception e) {
            System.out.println(" Database error: " + e.getMessage());
        }
    }
}




