/*
 * Employee Payroll System
 * Demonstrates arrays, inheritance, constructors, encapsulation, and loops
 * Scenario: A company needs to calculate salaries for both full-time and part-time employees.
 * Author: lab_services_student
 */

package com.mycompany.employeeapp; // Package declaration

import java.util.Scanner; // Import Scanner for user input

// ==================== Base Class ====================
class Employee {
    private String name;       // Employee's name
    private int id;            // Employee's ID
    private double baseSalary; // Employee's base salary (for full-time staff)

    // Constructor to initialize Employee
    public Employee(String name, int id, double baseSalary) {
        this.name = name;
        this.id = id;
        this.baseSalary = baseSalary;
    }

    // Getter for name
    public String getName() { return name; }

    // Getter for ID
    public int getId() { return id; }

    // Getter for base salary
    public double getBaseSalary() { return baseSalary; }

    // Method to calculate salary will be overridden by subclass
    public double calculateSalary() {
        return baseSalary;
    }
}

// ==================== Subclass: Full-Time Employee ====================
class FullTimeEmployee extends Employee {
    private double bonus; // Extra payment for full-time employees

    // Constructor for full-time employee
    public FullTimeEmployee(String name, int id, double baseSalary, double bonus) {
        super(name, id, baseSalary); // Call parent constructor
        this.bonus = bonus;          // Initialize bonus
    }

    // Override calculateSalary to include bonus
    @Override
    public double calculateSalary() {
        return getBaseSalary() + bonus;
    }
}

// ==================== Subclass: Part-Time Employee ====================
class PartTimeEmployee extends Employee {
    private int hoursWorked;   // Number of hours worked
    private double hourlyRate; // Pay per hour

    // Constructor for part-time employee
    public PartTimeEmployee(String name, int id, double hourlyRate, int hoursWorked) {
        super(name, id, 0);        // Part-time employees don't have a fixed base salary
        this.hourlyRate = hourlyRate; // Set hourly rate
        this.hoursWorked = hoursWorked; // Set hours worked
    }

    // Override calculateSalary to calculate based on hours worked and hourly rate
    @Override
    public double calculateSalary() {
        return hoursWorked * hourlyRate;
    }
}

// ==================== Main Application ====================
public class EmployeeApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Create Scanner object for input

        // Ask user how many employees to enter
        System.out.print("Enter number of employees: ");
        int n = sc.nextInt(); // Read number of employees
        sc.nextLine();        // Consume newline character

        // Create an array to store employees
        Employee[] employees = new Employee[n];

        // Loop to input details for each employee
        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Employee " + (i + 1));

            // Input employee name
            System.out.print("Name: ");
            String name = sc.nextLine();

            // Input employee ID
            System.out.print("ID: ");
            int id = sc.nextInt();

            // Ask if employee is full-time or part-time
            System.out.print("Type (1 = FullTime, 2 = PartTime): ");
            int type = sc.nextInt();

            // If employee is full-time
            if (type == 1) {
                System.out.print("Base Salary: ");  // Ask for base salary
                double baseSalary = sc.nextDouble();
                System.out.print("Bonus: ");        // Ask for bonus
                double bonus = sc.nextDouble();
                employees[i] = new FullTimeEmployee(name, id, baseSalary, bonus); // Create full-time employee
            } 
            // If employee is part-time
            else {
                System.out.print("Hourly Rate: "); // Ask for hourly rate
                double rate = sc.nextDouble();
                System.out.print("Hours Worked: "); // Ask for number of hours worked
                int hours = sc.nextInt();
                employees[i] = new PartTimeEmployee(name, id, rate, hours); // Create part-time employee
            }

            sc.nextLine(); // Consume leftover newline
        }

        // ==================== Generate Payroll Report ====================
        System.out.println("\n=== Payroll Report ===");
        double total = 0; // Variable to store total payroll expense

        // Loop through all employees to print their salary details
        for (Employee e : employees) {
            double salary = e.calculateSalary(); // Calculate salary
            System.out.println("Employee: " + e.getName() +
                               " | ID: " + e.getId() +
                               " | Salary: " + salary);
            total += salary; // Add to total payroll
        }

        // Print total payroll expense
        System.out.println("-----------------------");
        System.out.println("Total Payroll Expense: " + total);

        // ==================== Simple Console Unit Tests ====================
        System.out.println("\n=== Running Simple Checks ===");

        // Test case 1: Full-time employee with base 20000 + bonus 5000
        FullTimeEmployee test1 = new FullTimeEmployee("TestFT", 999, 20000, 5000);
        System.out.println("Check FullTime Salary (expected 25000): " + test1.calculateSalary());

        // Test case 2: Part-time employee with rate 200 and 80 hours worked
        PartTimeEmployee test2 = new PartTimeEmployee("TestPT", 998, 200, 80);
        System.out.println("Check PartTime Salary (expected 16000): " + test2.calculateSalary());
    }
}
