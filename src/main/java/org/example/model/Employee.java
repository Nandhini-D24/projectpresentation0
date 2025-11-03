package org.example.model;

public class Employee {
    private int empId;
    private String empName;
    private String deptName;


    private String designation;
    private double salary;

    public Employee(int empId, String empName, String deptName, String designation, double salary) {
        this.empId = empId;
        this.empName = empName;
        this.deptName = deptName;
        this.designation = designation;
        this.salary = salary;
    }

    public int getEmpId() { return empId; }
    public String getEmpName() { return empName; }
    public String getDeptName() { return deptName; }
    public String getDesignation() { return designation; }
    public double getSalary() { return salary; }

    public void setEmpId(int empId) { this.empId = empId; }
    public void setEmpName(String empName) { this.empName = empName; }
    public void setDeptName(String deptName) { this.deptName = deptName; }
    public void setDesignation(String designation) { this.designation = designation; }
    public void setSalary(double salary) { this.salary = salary; }
}

