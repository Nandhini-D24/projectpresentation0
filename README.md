# 💼 Employee Payroll Management System

## 📖 Overview
The **Employee Payroll Management System** is a **Java-based application** designed to automate the management of employee details and salary processing.  
It allows administrators to **add, update, delete, and view employee records**, as well as **generate payroll reports automatically**.  
The system ensures data integrity through input validation and prevents duplicate employee entries.

---

## 🎯 Objectives
- Maintain accurate employee records  
- Automatically calculate salaries  
- Prevent duplicate Employee IDs  
- Validate name and salary inputs  
- Provide payroll reports efficiently  

---

## 🧰 Tech Stack
| Component | Technology Used |
|------------|----------------|
| **Programming Language** | Java |
| **IDE** | IntelliJ IDEA |
| **Database** | MySQL |
| **Connectivity** | JDBC |
| **Logger** | Java LoggerUtil |
| **Design Pattern** | DAO (Data Access Object) |

---

## 🧩 System Architecture
1. **User Interface Layer** – Console-based Java menu for interaction.  
2. **Service Layer** – Handles business logic, validations, and payroll calculations.  
3. **DAO Layer** – Performs database operations like insert, update, delete, and fetch.  
4. **Database Layer** – Stores employee and payroll data in MySQL.

---

## ⚙️ Functional Modules
1. **Add Employee** – Validates and inserts employee details.  
2. **Update Employee** – Modifies existing records.  
3. **Delete Employee** – Removes employee data.  
4. **View Employees** – Displays all employees in tabular format.  
5. **Generate Payroll** – Calculates net salary with allowance and deduction logic.  
6. **View Payroll** – Displays payroll history and reports.

---

## 🗄️ Database Design

### **Tables**

#### 🧍 Employee Table
| Column Name | Data Type | Description |
|--------------|------------|-------------|
| Emp_ID | INT (Primary Key) | Unique Employee ID |
| Name | VARCHAR | Employee Name |
| Department | VARCHAR | Department Name |
| Basic_Salary | DOUBLE | Base Salary Amount |

#### 💰 Payroll Table
| Column Name | Data Type | Description |
|--------------|------------|-------------|
| Payroll_ID | INT (Primary Key) | Unique Payroll ID |
| Emp_ID | INT (Foreign Key) | Linked to Employee Table |
| Allowance | DOUBLE | Additional Allowances |
| Deduction | DOUBLE | Salary Deductions |
| Net_Salary | DOUBLE | Final Calculated Salary |



