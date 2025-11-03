package org.example.dao;

import org.example.model.Employee;
import java.sql.SQLException;


public interface EmployeeDAO {
    void addEmployee(Employee emp) throws SQLException;
    void updateEmployee(int empId) throws SQLException;
    boolean deleteEmployee(int empId) throws SQLException;
    void viewAllEmployees() throws SQLException;
    void generatePayroll(int empId) throws SQLException;
    void viewPayroll() throws SQLException;
}

