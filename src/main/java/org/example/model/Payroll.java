package org.example.model;

public class Payroll {

    private int empId;
    private double basicSalary;
    private double deduction;
    private double netSalary;

    public Payroll(int empId, double basicSalary, double deduction, double netSalary) {
        this.empId = empId;
        this.basicSalary = basicSalary;
        this.deduction = deduction;
        this.netSalary = netSalary;
    }

    public int getEmpId() { return empId; }
    public double getBasicSalary() { return basicSalary; }
    public double getDeduction() { return deduction; }
    public double getNetSalary() { return netSalary; }
}
