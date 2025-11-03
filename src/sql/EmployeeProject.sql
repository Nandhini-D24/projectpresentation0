-- Create the database
CREATE DATABASE IF NOT EXISTS project;
USE project;

-- Drop tables if they already exist (to avoid errors)
DROP TABLE IF EXISTS payroll;
DROP TABLE IF EXISTS employee;
DROP TABLE IF EXISTS department;
DROP TABLE IF EXISTS designation;
DROP TABLE IF EXISTS user_login;

-- Create Employee Table
CREATE TABLE employee (
    s_no INT AUTO_INCREMENT PRIMARY KEY,
    emp_id INT UNIQUE NOT NULL,
    emp_name VARCHAR(100) NOT NULL,
    dept_name VARCHAR(50) NOT NULL,
    designation VARCHAR(50) NOT NULL,
    salary DECIMAL(10,2) CHECK (salary > 0)
);

-- Create Department Table
CREATE TABLE department (
    dept_id INT AUTO_INCREMENT PRIMARY KEY,
    dept_name VARCHAR(50) UNIQUE,
    deduction DECIMAL(10,2),
    flg CHAR(1) DEFAULT 'Y'
);

-- Insert departments
INSERT INTO department (dept_name, deduction) VALUES
('HR', 3000),
('IT', 2000),
('Finance', 2500),
('Admin', 1500),
('Sales', 1800);

-- Create Designation Table
CREATE TABLE designation (
    desig_name VARCHAR(50) UNIQUE NOT NULL,
    flg CHAR(1) DEFAULT 'Y' CHECK (flg IN ('Y', 'N'))
);

-- Insert designations
INSERT INTO designation (desig_name, flg) VALUES
('Developer', 'Y'),
('Manager', 'Y'),
('Tester', 'Y'),
('Accountant', 'Y'),
('Recruiter', 'Y');

-- Create Payroll Table
CREATE TABLE payroll (
    s_no INT AUTO_INCREMENT PRIMARY KEY,
    emp_id INT,
    basic_salary DECIMAL(10,2),
    deduction DECIMAL(10,2),
    net_salary DECIMAL(10,2)
);

-- Create User Login Table
CREATE TABLE user_login (
    s_no INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,  -- store encrypted passwords ideally
    flg CHAR(1) DEFAULT 'Y'
);
drop table user_login;
-- Insert admin login
INSERT INTO user_login (username, password) VALUES
('admin', 'admin123'),('manager','manager123');
-- View inserted data
SELECT * FROM department;
SELECT * FROM designation;
SELECT * FROM user_login;
use project;
SELECT * FROM employee;
drop table employee;
drop table payroll;
select * from payroll;
ALTER TABLE payroll
ADD CONSTRAINT fk_emp
FOREIGN KEY (emp_id) REFERENCES employee(emp_id)
ON DELETE CASCADE;
CREATE TABLE payroll (
    s_no INT AUTO_INCREMENT PRIMARY KEY,
    emp_id INT,
    basic_salary DECIMAL(10,2),
    deduction DECIMAL(10,2),
    net_salary DECIMAL(10,2),
    CONSTRAINT fk_emp FOREIGN KEY (emp_id)
        REFERENCES employee(emp_id)
        ON DELETE CASCADE
);


