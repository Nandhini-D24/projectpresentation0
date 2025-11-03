package org.example.dao;

import org.example.model.Employee;
import org.example.util.DBConnection;
import org.example.util.LoggerUtil;

import java.util.logging.Level;
import java.util.logging.Logger;


import java.sql.*;
import java.util.Scanner;

public class EmployeeDAOImpl implements EmployeeDAO {
    private static final Logger logger = LoggerUtil.getLogger();


    private final Scanner sc = new Scanner(System.in);


    public boolean employeeExists(int empId) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT emp_id FROM employee WHERE emp_id=?")) {
            ps.setInt(1, empId);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    public boolean departmentExists(String deptName) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT dept_name FROM department WHERE dept_name=? AND flg='Y'")) {
            ps.setString(1, deptName);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    public boolean designationExists(String designation) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT desig_name FROM designation WHERE desig_name=? AND flg='Y'")) {
            ps.setString(1, designation);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    public boolean validateUsername(String username) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT username FROM user_login WHERE username=? AND flg='Y'")) {
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    public boolean validatePassword(String username, String password) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT password FROM user_login WHERE username=? AND password=? AND flg='Y'")) {
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    @Override


    public void addEmployee(Employee emp) throws SQLException {

        Connection conn = DBConnection.getConnection();

        int empId;
        String empName;
        String dept;
        String desig;
        double salary;

        logger.info("Add Employee process started.");

        System.out.println("(Type 'exit' anytime to cancel and return to menu)\n");

        // 🔹 Employee ID validation
        while (true) {
            System.out.print("Enter Employee ID: ");
            String idInput = sc.nextLine().trim();

            if (idInput.equalsIgnoreCase("exit")) {
                System.out.println(" Add employee cancelled.");
                logger.warning("Add Employee cancelled by user during Employee ID entry.");
                return;
            }

            if (!idInput.matches("\\d+")) {
                System.out.println(" Invalid ID! Only numbers allowed.");
                logger.warning("Invalid Employee ID entered: " + idInput);
                continue;
            }

            empId = Integer.parseInt(idInput);
            if (employeeExists(empId)) {
                System.out.println(" Employee ID already exists! Please enter a unique ID.");
                logger.warning("Duplicate Employee ID attempt: " + empId);
                continue;
            }
            break;
        }

        // 🔹 Employee Name validation
        while (true) {
            System.out.print("Enter Employee Name: ");
            empName = sc.nextLine().trim();

            if (empName.equalsIgnoreCase("exit")) {
                System.out.println(" Add employee cancelled.");
                logger.warning("Add Employee cancelled by user during Employee Name entry.");
                return;
            }
            if (!empName.matches("[A-Za-z ]+")) {
                System.out.println(" Invalid name! Only alphabets and spaces allowed.");
                logger.warning("Invalid Employee Name entered: " + empName);
                continue;
            }
            break;
        }

        // 🔹 Department validation
        while (true) {
            System.out.print("Enter Department Name: ");
            dept = sc.nextLine().trim();

            if (dept.equalsIgnoreCase("exit")) {
                System.out.println(" Add employee cancelled.");
                logger.warning("Add Employee cancelled by user during Department entry.");
                return;
            }
            if (!departmentExists(dept)) {
                System.out.println("Invalid department! Available departments:");
                Statement st = conn.createStatement();
                ResultSet rs = st.executeQuery("SELECT dept_name FROM department WHERE flg='Y'");
                while (rs.next()) {
                    System.out.println("- " + rs.getString("dept_name"));
                }
                logger.warning("Invalid department entered: " + dept);
                continue;
            }
            break;
        }

        // 🔹 Designation validation
        while (true) {
            System.out.print("Enter Designation: ");
            desig = sc.nextLine().trim();

            if (desig.equalsIgnoreCase("exit")) {
                System.out.println(" Add employee cancelled.");
                logger.warning("Add Employee cancelled by user during Designation entry.");
                return;
            }
            if (!designationExists(desig)) {
                System.out.println(" Invalid designation! Available designations:");
                Statement st = conn.createStatement();
                ResultSet rs = st.executeQuery("SELECT desig_name FROM designation WHERE flg='Y'");
                while (rs.next()) {
                    System.out.println("- " + rs.getString("desig_name"));
                }
                logger.warning("Invalid designation entered: " + desig);
                continue;
            }
            break;
        }

        // 🔹 Salary validation
        while (true) {
            System.out.print("Enter Salary: ");
            String salaryInput = sc.nextLine();

            if (salaryInput.equalsIgnoreCase("exit")) {
                System.out.println(" Add employee cancelled.");
                logger.warning("Add Employee cancelled by user during Salary entry.");
                return;
            }

            try {
                salary = Double.parseDouble(salaryInput);
                if (salary <= 0) {
                    System.out.println(" Salary must be greater than 0!");
                    logger.warning("Invalid (non-positive) salary entered: " + salary);
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println(" Invalid salary! Please enter a numeric value.");
                logger.warning("Invalid salary input (non-numeric): " + salaryInput);
            }
        }

        System.out.print("\nDo you want to save this employee? (yes/no): ");
        String confirm = sc.nextLine().trim();

        if (!confirm.equalsIgnoreCase("yes")) {
            System.out.println(" Operation cancelled. Returning to Employee Menu...");
            logger.warning("User cancelled employee save operation for Employee ID: " + empId);
            return;
        }


        String sql = "INSERT INTO employee (emp_id, emp_name, dept_name, designation, salary) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, empId);
        ps.setString(2, empName);
        ps.setString(3, dept);
        ps.setString(4, desig);
        ps.setDouble(5, salary);
        ps.executeUpdate();

        System.out.println("\n Employee added successfully!");
        logger.info("New employee added successfully: ID=" + empId + ", Name=" + empName + ", Dept=" + dept + ", Designation=" + desig + ", Salary=" + salary);
    }

    // ✅ Update Employee
    @Override
    /*public void updateEmployee(int empId) throws SQLException {
        if (!employeeExists(empId)) {
            System.out.println(" Employee ID not found!");
            return;
        }

        System.out.print("Enter new salary: ");
        double newSalary = sc.nextDouble();
        sc.nextLine();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement("UPDATE employee SET salary = ? WHERE emp_id = ?")) {
            ps.setDouble(1, newSalary);
            ps.setInt(2, empId);
            ps.executeUpdate();
            System.out.println(" Employee salary updated successfully for this "+empId);
        }
    }*/

    public void updateEmployee(int empId) throws SQLException {
        Scanner sc = new Scanner(System.in);
        logger.info("Update Employee process started for Employee ID: " + empId);

        // Validate Employee ID
        while (!employeeExists(empId)) {
            System.out.println(" Invalid Employee ID! Please enter a valid one or type 'exit' to cancel.");
            logger.warning("Invalid Employee ID entered: " + empId);
            System.out.print("Enter Employee ID again: ");
            String idInput = sc.nextLine().trim();
            if (idInput.equalsIgnoreCase("exit")) {
                System.out.println("Returning to Main Menu...");
                logger.warning("Update Employee cancelled by user during Employee ID validation.");
                return;
            }
            try {
                empId = Integer.parseInt(idInput);
            } catch (NumberFormatException e) {
                System.out.println(" Please enter a numeric Employee ID!");
                logger.warning("Non-numeric Employee ID entered during update: " + idInput);
                continue;
            }
        }

        while (true) {
            System.out.println("\n--- UPDATE EMPLOYEE MENU ---");
            System.out.println("1. Update Name");
            System.out.println("2. Update Department");
            System.out.println("3. Update Designation");
            System.out.println("4. Update Salary");
            System.out.println("5. Update All Fields");
            System.out.println("6. Exit to Main Menu");
            System.out.print("Enter your choice: ");
            String choiceInput = sc.nextLine().trim();

            if (choiceInput.equalsIgnoreCase("exit")) {
                System.out.println(" Returning to Main Menu...");
                logger.info("User exited Update Employee menu for Employee ID: " + empId);
                return;
            }

            int choice;
            try {
                choice = Integer.parseInt(choiceInput);
            } catch (NumberFormatException e) {
                System.out.println(" Invalid choice! Please enter 1–6.");
                logger.warning("Invalid menu choice entered: " + choiceInput);
                continue;
            }

            switch (choice) {
                case 1 -> {
                    String newName;
                    while (true) {
                        System.out.print("Enter new name (or type 'exit' to cancel): ");
                        newName = sc.nextLine().trim();

                        if (newName.equalsIgnoreCase("exit")) {
                            System.out.println("↩ Name update cancelled.");
                            logger.warning("Name update cancelled for Employee ID: " + empId);
                            return;
                        }
                        if (!newName.matches("[A-Za-z ]+")) {
                            System.out.println(" Invalid name! Only alphabets and spaces allowed.");
                            logger.warning("Invalid name entered for Employee ID: " + empId);
                            continue;
                        }
                        break;
                    }
                    updateField(empId, "emp_name", newName);
                    System.out.println(" Employee name updated successfully for ID: " + empId);
                    logger.info("Employee ID " + empId + " - Name updated to " + newName);
                }

                case 2 -> {
                    String newDept;
                    while (true) {
                        System.out.print("Enter new department (or 'exit' to cancel): ");
                        newDept = sc.nextLine().trim();

                        if (newDept.equalsIgnoreCase("exit")) {
                            System.out.println("↩ Department update cancelled.");
                            logger.warning("Department update cancelled for Employee ID: " + empId);
                            return;
                        }

                        if (!departmentExists(newDept)) {
                            System.out.println(" Invalid department! Available ones:");
                            displayDepartments();
                            logger.warning("Invalid department entered for Employee ID: " + empId);
                            continue;
                        }
                        break;
                    }
                    updateField(empId, "dept_name", newDept);
                    System.out.println(" Department updated successfully for ID: " + empId);
                    logger.info("Employee ID " + empId + " - Department updated to " + newDept);
                }

                case 3 -> {
                    String newDesig;
                    while (true) {
                        System.out.print("Enter new designation (or 'exit' to cancel): ");
                        newDesig = sc.nextLine().trim();

                        if (newDesig.equalsIgnoreCase("exit")) {
                            System.out.println("↩ Designation update cancelled.");
                            logger.warning("Designation update cancelled for Employee ID: " + empId);
                            return;
                        }

                        if (!designationExists(newDesig)) {
                            System.out.println(" Invalid designation! Available ones:");
                            displayDesignations();
                            logger.warning("Invalid designation entered for Employee ID: " + empId);
                            continue;
                        }
                        break;
                    }
                    updateField(empId, "designation", newDesig);
                    System.out.println(" Designation updated successfully for ID: " + empId);
                    logger.info("Employee ID " + empId + " - Designation updated to " + newDesig);
                }

                case 4 -> {
                    double newSalary;
                    while (true) {
                        System.out.print("Enter new salary (or 'exit' to cancel): ");
                        String salaryInput = sc.nextLine().trim();

                        if (salaryInput.equalsIgnoreCase("exit")) {
                            System.out.println(" Salary update cancelled.");
                            logger.warning("Salary update cancelled for Employee ID: " + empId);
                            return;
                        }

                        try {
                            newSalary = Double.parseDouble(salaryInput);
                            if (newSalary <= 0) {
                                System.out.println(" Salary must be greater than 0!");
                                logger.warning("Invalid (non-positive) salary entered for Employee ID: " + empId);
                                continue;
                            }
                            break;
                        } catch (NumberFormatException e) {
                            System.out.println("⚠ Please enter a valid numeric salary!");
                            logger.warning("Non-numeric salary entered for Employee ID: " + empId);
                        }
                    }
                    updateSalary(empId, newSalary);
                    System.out.println(" Salary updated successfully for ID: " + empId);
                    logger.info("Employee ID " + empId + " - Salary updated to " + newSalary);
                }

                case 5 -> {
                    String name, dept, desig;
                    double sal;

                    // Name validation
                    while (true) {
                        System.out.print("Enter new name (or 'exit' to cancel): ");
                        name = sc.nextLine().trim();
                        if (name.equalsIgnoreCase("exit")) {
                            logger.warning("Full update cancelled at name entry for Employee ID: " + empId);
                            return;
                        }
                        if (!name.matches("[A-Za-z ]+")) {
                            System.out.println(" Invalid name! Only alphabets and spaces allowed.");
                            logger.warning("Invalid name entered for full update Employee ID: " + empId);
                            continue;
                        }
                        break;
                    }

                    // Department validation
                    while (true) {
                        System.out.print("Enter new department (or 'exit' to cancel): ");
                        dept = sc.nextLine().trim();
                        if (dept.equalsIgnoreCase("exit")) {
                            logger.warning("Full update cancelled at department entry for Employee ID: " + empId);
                            return;
                        }
                        if (!departmentExists(dept)) {
                            System.out.println(" Invalid department! Available ones:");
                            displayDepartments();
                            logger.warning("Invalid department entered for full update Employee ID: " + empId);
                            continue;
                        }
                        break;
                    }

                    // Designation validation
                    while (true) {
                        System.out.print("Enter new designation (or 'exit' to cancel): ");
                        desig = sc.nextLine().trim();
                        if (desig.equalsIgnoreCase("exit")) {
                            logger.warning("Full update cancelled at designation entry for Employee ID: " + empId);
                            return;
                        }
                        if (!designationExists(desig)) {
                            System.out.println(" Invalid designation! Available ones:");
                            displayDesignations();
                            logger.warning("Invalid designation entered for full update Employee ID: " + empId);
                            continue;
                        }
                        break;
                    }

                    // Salary validation
                    while (true) {
                        System.out.print("Enter new salary (or 'exit' to cancel): ");
                        String salInput = sc.nextLine().trim();
                        if (salInput.equalsIgnoreCase("exit")) {
                            logger.warning("Full update cancelled at salary entry for Employee ID: " + empId);
                            return;
                        }
                        try {
                            sal = Double.parseDouble(salInput);
                            if (sal <= 0) {
                                System.out.println(" Salary must be greater than 0!");
                                logger.warning("Invalid (non-positive) salary in full update for Employee ID: " + empId);
                                continue;
                            }
                            break;
                        } catch (NumberFormatException e) {
                            System.out.println(" Please enter a valid numeric salary!");
                            logger.warning("Non-numeric salary entered for full update Employee ID: " + empId);
                        }
                    }

                    updateAllFields(empId, name, dept, desig, sal);
                    System.out.println(" All employee details updated successfully for ID: " + empId);
                    logger.info("Employee ID " + empId + " - All details updated (Name: " + name + ", Dept: " + dept + ", Desig: " + desig + ", Salary: " + sal + ")");
                }

                case 6 -> {
                    System.out.println(" Returning to Main Menu...");
                    logger.info("User exited Update Employee menu (option 6) for Employee ID: " + empId);
                    return;
                }

                default -> {
                    System.out.println(" Invalid choice! Please enter between 1–6.");
                    logger.warning("Invalid menu choice entered for Employee update: " + choice);
                }
            }
        }
    }


    private void updateField(int empId, String field, String newValue) throws SQLException {
        String sql = "UPDATE employee SET " + field + " = ? WHERE emp_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, newValue);
            ps.setInt(2, empId);
            ps.executeUpdate();
        }
    }

    private void updateSalary(int empId, double salary) throws SQLException {
        String sql = "UPDATE employee SET salary = ? WHERE emp_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, salary);
            ps.setInt(2, empId);
            ps.executeUpdate();
        }
    }

    private void updateAllFields(int empId, String name, String dept, String desig, double salary) throws SQLException {
        String sql = "UPDATE employee SET emp_name=?, dept_name=?, designation=?, salary=? WHERE emp_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, dept);
            ps.setString(3, desig);
            ps.setDouble(4, salary);
            ps.setInt(5, empId);
            ps.executeUpdate();
        }
    }

    private void displayDepartments() throws SQLException {
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT dept_name FROM department WHERE flg='Y'")) {
            while (rs.next()) {
                System.out.println("- " + rs.getString("dept_name"));
            }
        }
    }

    private void displayDesignations() throws SQLException {
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT desig_name FROM designation WHERE flg='Y'")) {
            while (rs.next()) {
                System.out.println("- " + rs.getString("desig_name"));
            }
        }
    }


    @Override
    public boolean deleteEmployee(int empId) throws SQLException {
        Scanner sc = new Scanner(System.in);

        // 🔍 Check if employee exists
        if (!employeeExists(empId)) {
            logger.warning("Attempt to delete non-existing employee ID: " + empId);
            return false;
        }


        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM employee WHERE emp_id = ?")) {

            ps.setInt(1, empId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    System.out.println("\n--- EMPLOYEE DETAILS ---");
                    System.out.println("Employee ID   : " + rs.getInt("emp_id"));
                    System.out.println("Employee Name : " + rs.getString("emp_name"));
                    System.out.println("Department    : " + rs.getString("dept_name"));
                    System.out.println("Designation   : " + rs.getString("designation"));
                    System.out.println("Salary        : " + rs.getDouble("salary"));
                    logger.info("Employee details fetched for deletion - ID: " + empId);
                }
            }
        }


        System.out.print("\nDo you really want to delete this employee? (yes/no): ");
        String confirm = sc.nextLine().trim();

        if (!confirm.equalsIgnoreCase("yes")) {
            System.out.println(" Deletion cancelled.\n");
            logger.info("Employee deletion cancelled for ID: " + empId);
            return true;
        }

        // 🗑️ Perform Deletion (with payroll)
        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false); // start transaction

            // 1️⃣ Delete payroll record first
            try (PreparedStatement ps1 = conn.prepareStatement("DELETE FROM payroll WHERE emp_id = ?")) {
                ps1.setInt(1, empId);
                ps1.executeUpdate();
                logger.info("Payroll record deleted for employee ID: " + empId);
            }

            // 2️⃣ Then delete employee record
            try (PreparedStatement ps2 = conn.prepareStatement("DELETE FROM employee WHERE emp_id = ?")) {
                ps2.setInt(1, empId);
                int rowsDeleted = ps2.executeUpdate();

                if (rowsDeleted > 0) {
                    conn.commit(); // success
                    System.out.println(" Employee and payroll record deleted successfully for ID: " + empId + "\n");
                    logger.info("Employee and payroll deleted successfully for ID: " + empId);
                } else {
                    conn.rollback(); // failure
                    System.out.println(" Employee ID not found or deletion failed.\n");
                    logger.warning("Deletion failed or employee not found for ID: " + empId);
                }
            } catch (SQLException e) {
                conn.rollback();
                logger.severe("Error while deleting employee ID " + empId + ": " + e.getMessage());
                throw e;
            }
        } catch (SQLException e) {
            System.out.println(" Database error: " + e.getMessage());
            logger.severe("Database error during deletion of employee ID " + empId + ": " + e.getMessage());
        }

        logger.info("Employee deletion process completed for ID: " + empId);
        return true;
    }



    // ✅ View All Employees
    @Override
    public void viewAllEmployees() throws SQLException {
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM employee")) {

            logger.info("Fetching all employee details from database...");

            System.out.println("\n===== EMPLOYEE LIST =====");
            int count = 0;

            while (rs.next()) {
                System.out.printf("ID: %d | Name: %s | Dept: %s | Desig: %s | Salary: %.2f%n",
                        rs.getInt("emp_id"),
                        rs.getString("emp_name"),
                        rs.getString("dept_name"),
                        rs.getString("designation"),
                        rs.getDouble("salary"));
                count++;
            }

            if (count > 0) {
                logger.info("Displayed " + count + " employee records successfully.");
            } else {
                logger.warning("No employee records found in the database.");
                System.out.println(" No employees found.");
            }

        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error viewing employee details", e);
            System.err.println(" Error retrieving employee data.");
        }
    }



    // ✅ Generate Payroll
    // @Override
    @Override

    public void generatePayroll(int empId) throws SQLException {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("Enter Employee ID to Generate Payroll (or type 'exit' to return): ");
            String input = sc.nextLine().trim();

            if (input.equalsIgnoreCase("exit")) {
                System.out.println(" Returning to Main Menu...");
                logger.info("User exited payroll generation.");
                return;
            }

            if (!input.matches("\\d+")) {
                System.out.println("⚠ Please enter a valid numeric Employee ID!");
                continue;
            }

            empId = Integer.parseInt(input);

            if (!employeeExists(empId)) {
                System.out.println(" Employee ID not found! Please try again or type 'exit'.");
                logger.warning("Attempted payroll generation for invalid Employee ID: " + empId);
                continue; // ask again
            }

            // 🛑 Check if payroll already exists
            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement check = conn.prepareStatement("SELECT emp_id FROM payroll WHERE emp_id = ?")) {

                check.setInt(1, empId);
                ResultSet rsCheck = check.executeQuery();

                if (rsCheck.next()) {
                    System.out.println("⚠ Payroll already generated for this Employee ID. Duplicate not allowed.\n");
                    logger.warning("Duplicate payroll generation attempt for Employee ID: " + empId);
                    return;
                }
            }

            // ✅ Generate payroll once
            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement ps = conn.prepareStatement(
                         "SELECT e.salary, d.deduction FROM employee e JOIN department d ON e.dept_name = d.dept_name WHERE e.emp_id = ?")) {

                ps.setInt(1, empId);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    double basic = rs.getDouble("salary");
                    double deduction = rs.getDouble("deduction");
                    double net = basic - deduction;


                    try (PreparedStatement insert = conn.prepareStatement(
                            "INSERT INTO payroll (emp_id, basic_salary, deduction, net_salary) VALUES (?, ?, ?, ?)")) {
                        insert.setInt(1, empId);
                        insert.setDouble(2, basic);
                        insert.setDouble(3, deduction);
                        insert.setDouble(4, net);
                        insert.executeUpdate();
                    }

                    System.out.printf("Payroll Generated Successfully! Net Salary = %.2f%n", net);
                    logger.info("Payroll generated successfully for Employee ID: " + empId +
                            " | Basic Salary: " + basic +
                            " | Deduction: " + deduction +
                            " | Net Salary: " + net);
                    return; // ✅ stop after success
                } else {
                    System.out.println(" Error generating payroll — department not found.");
                    logger.warning("Department not found while generating payroll for Employee ID: " + empId);
                }

            } catch (SQLException e) {
                logger.log(Level.SEVERE, "Error generating payroll for Employee ID: " + empId, e);
                System.out.println(" Database error while generating payroll. Try again later.");
                return;
            }
        }
    }

    public void viewPayroll() throws SQLException {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM payroll");
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n===== ALL PAYROLL DETAILS =====");
            System.out.printf("%-5s %-10s %-15s %-15s %-15s%n",
                    "S.No", "Emp ID", "Basic Salary", "Deduction", "Net Salary");
            System.out.println("-------------------------------------------------------------");

            boolean found = false;
            int count = 0;

            while (rs.next()) {
                found = true;
                count++;
                System.out.printf("%-5d %-10d %-15.2f %-15.2f %-15.2f%n",
                        rs.getInt("s_no"),
                        rs.getInt("emp_id"),
                        rs.getDouble("basic_salary"),
                        rs.getDouble("deduction"),
                        rs.getDouble("net_salary"));
            }

            if (!found) {
                System.out.println(" No payroll records found.");
                logger.warning("No payroll records found in database.");
            } else {
                logger.info("Displayed " + count + " payroll records successfully.");
            }

        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error fetching payroll data", e);
            System.out.println(" Error fetching payroll data: " + e.getMessage());
        }
    }
}
