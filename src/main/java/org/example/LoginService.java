package org.example;

import java.sql.*;
import java.util.Scanner;
import org.example.util.LoggerUtil;
import java.util.logging.Logger;


public class LoginService {
    private static final Logger logger = LoggerUtil.getLogger();


    private static final String URL = "jdbc:mysql://localhost:3306/project";
    private static final String USER = "root";
    private static final String PASSWORD = "Nandhini@good1";


    public boolean validateUser(Scanner sc) {
        boolean authenticated = false;
        String username = null;
        String dbPass = null;

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {
            while (true) {
                System.out.print("Please enter login ID: ");
                username = sc.nextLine();

                PreparedStatement ps = con.prepareStatement("SELECT password FROM user_login WHERE username=?");
                ps.setString(1, username);
                ResultSet rs = ps.executeQuery();

                if (!rs.next()) {
                    System.out.println(" Username invalid! Please enter correct username.\n");
                    continue; // re-ask username
                }

                // Username found in DB
                dbPass = rs.getString("password");
                break; // break out of username loop
            }

            // Now keep asking password until correct
            while (!authenticated) {
                System.out.print("Enter password: ");
                String password = sc.nextLine();

                if (dbPass.equals(password)) {
                    System.out.println("\n Access Granted!");
                    System.out.println("You can now Add, Update, or Delete Employee Records.\n");
                    authenticated = true;
                } else {
                    System.out.println(" Incorrect password! Please enter correct password.\n");
                }
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }

        return authenticated;
    }
}

