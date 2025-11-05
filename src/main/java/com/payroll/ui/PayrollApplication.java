package com.payroll.ui;

import com.payroll.config.MongoDBConfig;
import com.payroll.model.Employee;
import com.payroll.model.Payroll;
import com.payroll.service.EmployeeService;
import com.payroll.service.PayrollService;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Scanner;

public class PayrollApplication {
    private Scanner scanner;
    private EmployeeService employeeService;
    private PayrollService payrollService;

    public PayrollApplication() {
        this.scanner = new Scanner(System.in);
        this.employeeService = new EmployeeService();
        this.payrollService = new PayrollService();
    }

    public void start() {
        System.out.println("========================================");
        System.out.println("EMPLOYEE PAYROLL MANAGEMENT SYSTEM");
        System.out.println("========================================\n");

        boolean running = true;
        while (running) {
            displayMainMenu();
            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    employeeMenu();
                    break;
                case 2:
                    payrollMenu();
                    break;
                case 3:
                    reportMenu();
                    break;
                case 4:
                    running = false;
                    System.out.println("\nThank you for using the Payroll System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

        scanner.close();
        MongoDBConfig.closeConnection();
    }

    private void displayMainMenu() {
        System.out.println("\n========== MAIN MENU ==========");
        System.out.println("1. Employee Management");
        System.out.println("2. Payroll Processing");
        System.out.println("3. Reports");
        System.out.println("4. Exit");
        System.out.println("==============================");
    }

    private void employeeMenu() {
        boolean inMenu = true;
        while (inMenu) {
            System.out.println("\n===== EMPLOYEE MANAGEMENT =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employee Details");
            System.out.println("3. View All Employees");
            System.out.println("4. Update Employee");
            System.out.println("5. Deactivate Employee");
            System.out.println("6. Back to Main Menu");
            System.out.println("==============================");

            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    addEmployee();
                    break;
                case 2:
                    viewEmployeeDetails();
                    break;
                case 3:
                    employeeService.printAllEmployees();
                    break;
                case 4:
                    updateEmployee();
                    break;
                case 5:
                    deactivateEmployee();
                    break;
                case 6:
                    inMenu = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void addEmployee() {
        System.out.println("\n===== ADD NEW EMPLOYEE =====");
        String employeeId = getStringInput("Enter Employee ID: ");
        String name = getStringInput("Enter Name: ");
        String position = getStringInput("Enter Position: ");
        String department = getStringInput("Enter Department: ");
        double baseSalary = getDoubleInput("Enter Base Salary: ");
        String email = getStringInput("Enter Email: ");
        String phoneNumber = getStringInput("Enter Phone Number: ");

        if (employeeService.addEmployee(employeeId, name, position, department, baseSalary, LocalDate.now(), email, phoneNumber)) {
            System.out.println("Employee added successfully!");
        } else {
            System.out.println("Failed to add employee.");
        }
    }

    private void viewEmployeeDetails() {
        String employeeId = getStringInput("Enter Employee ID: ");
        employeeService.printEmployeeDetails(employeeId);
    }

    private void updateEmployee() {
        System.out.println("\n===== UPDATE EMPLOYEE =====");
        String employeeId = getStringInput("Enter Employee ID: ");
        Employee employee = employeeService.getEmployeeById(employeeId);

        if (employee == null) {
            System.out.println("Employee not found!");
            return;
        }

        String name = getStringInput("Enter new name (current: " + employee.getName() + "): ");
        String position = getStringInput("Enter new position (current: " + employee.getPosition() + "): ");
        String department = getStringInput("Enter new department (current: " + employee.getDepartment() + "): ");
        double baseSalary = getDoubleInput("Enter new base salary (current: " + employee.getBaseSalary() + "): ");
        String email = getStringInput("Enter new email (current: " + employee.getEmail() + "): ");
        String phoneNumber = getStringInput("Enter new phone (current: " + employee.getPhoneNumber() + "): ");

        if (employeeService.updateEmployee(employeeId, name, position, department, baseSalary, email, phoneNumber)) {
            System.out.println("Employee updated successfully!");
        } else {
            System.out.println("Failed to update employee.");
        }
    }

    private void deactivateEmployee() {
        String employeeId = getStringInput("Enter Employee ID to deactivate: ");
        if (employeeService.deactivateEmployee(employeeId)) {
            System.out.println("Employee deactivated successfully!");
        } else {
            System.out.println("Failed to deactivate employee.");
        }
    }

    private void payrollMenu() {
        boolean inMenu = true;
        while (inMenu) {
            System.out.println("\n===== PAYROLL PROCESSING =====");
            System.out.println("1. Process Payroll");
            System.out.println("2. View Payroll Details");
            System.out.println("3. Approve Payroll");
            System.out.println("4. View Employee Payroll History");
            System.out.println("5. Back to Main Menu");
            System.out.println("==============================");

            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    processPayroll();
                    break;
                case 2:
                    viewPayrollDetails();
                    break;
                case 3:
                    approvePayroll();
                    break;
                case 4:
                    viewPayrollHistory();
                    break;
                case 5:
                    inMenu = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void processPayroll() {
        System.out.println("\n===== PROCESS PAYROLL =====");
        String employeeId = getStringInput("Enter Employee ID: ");
        String monthStr = getStringInput("Enter Month (YYYY-MM): ");
        double hoursWorked = getDoubleInput("Enter Hours Worked: ");
        double otherDeductions = getDoubleInput("Enter Other Deductions: ");

        try {
            YearMonth month = YearMonth.parse(monthStr);
            if (payrollService.processPayroll(employeeId, month, hoursWorked, otherDeductions)) {
                System.out.println("Payroll processed successfully!");
            } else {
                System.out.println("Failed to process payroll.");
            }
        } catch (Exception e) {
            System.out.println("Invalid month format. Please use YYYY-MM");
        }
    }

    private void viewPayrollDetails() {
        System.out.println("\n===== VIEW PAYROLL DETAILS =====");
        String employeeId = getStringInput("Enter Employee ID: ");
        String monthStr = getStringInput("Enter Month (YYYY-MM): ");

        try {
            YearMonth month = YearMonth.parse(monthStr);
            Payroll payroll = payrollService.getPayrollDetails(employeeId, month);

            if (payroll == null) {
                System.out.println("Payroll record not found!");
                return;
            }

            System.out.println("\n========== PAYROLL DETAILS ==========");
            System.out.println("Employee ID: " + payroll.getEmployeeId());
            System.out.println("Month: " + payroll.getPayrollMonth());
            System.out.println("Hours Worked: " + payroll.getHoursWorked());
            System.out.println("Base Salary: " + payroll.getBaseSalary());
            System.out.println("Gross Salary: " + payroll.getGrossSalary());
            System.out.println("Tax Deduction: " + payroll.getTaxDeduction());
            System.out.println("Insurance Deduction: " + payroll.getInsuranceDeduction());
            System.out.println("Other Deductions: " + payroll.getOtherDeductions());
            System.out.println("Net Salary: " + payroll.getNetSalary());
            System.out.println("Status: " + payroll.getStatus());
            System.out.println("=====================================\n");
        } catch (Exception e) {
            System.out.println("Invalid month format. Please use YYYY-MM");
        }
    }

    private void approvePayroll() {
        System.out.println("\n===== APPROVE PAYROLL =====");
        String employeeId = getStringInput("Enter Employee ID: ");
        String monthStr = getStringInput("Enter Month (YYYY-MM): ");

        try {
            YearMonth month = YearMonth.parse(monthStr);
            if (payrollService.approvePayroll(employeeId, month)) {
                System.out.println("Payroll approved successfully!");
            } else {
                System.out.println("Failed to approve payroll.");
            }
        } catch (Exception e) {
            System.out.println("Invalid month format. Please use YYYY-MM");
        }
    }

    private void viewPayrollHistory() {
        String employeeId = getStringInput("Enter Employee ID: ");
        List<Payroll> history = payrollService.getEmployeePayrollHistory(employeeId);

        if (history.isEmpty()) {
            System.out.println("No payroll history found for this employee.");
            return;
        }

        System.out.println("\n========== PAYROLL HISTORY ==========");
        System.out.printf("%-12s %-12s %-12s %-12s %-12s %-12s%n",
                "Month", "Hours", "Gross", "Deductions", "Net Salary", "Status");
        System.out.println("-".repeat(80));

        for (Payroll payroll : history) {
            System.out.printf("%-12s %-12.0f %-12.2f %-12.2f %-12.2f %-12s%n",
                    payroll.getPayrollMonth(),
                    payroll.getHoursWorked(),
                    payroll.getGrossSalary(),
                    payroll.getTaxDeduction() + payroll.getInsuranceDeduction() + payroll.getOtherDeductions(),
                    payroll.getNetSalary(),
                    payroll.getStatus());
        }
        System.out.println("=====================================\n");
    }

    private void reportMenu() {
        boolean inMenu = true;
        while (inMenu) {
            System.out.println("\n===== REPORTS =====");
            System.out.println("1. Monthly Payroll Report");
            System.out.println("2. Employee Statistics");
            System.out.println("3. Back to Main Menu");
            System.out.println("===================");

            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    monthlyPayrollReport();
                    break;
                case 2:
                    employeeStatistics();
                    break;
                case 3:
                    inMenu = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void monthlyPayrollReport() {
        String monthStr = getStringInput("Enter Month (YYYY-MM): ");
        try {
            YearMonth month = YearMonth.parse(monthStr);
            payrollService.printPayrollReport(month);
        } catch (Exception e) {
            System.out.println("Invalid month format. Please use YYYY-MM");
        }
    }

    private void employeeStatistics() {
        System.out.println("\n========== EMPLOYEE STATISTICS ==========");
        System.out.println("Total Employees: " + employeeService.getTotalEmployees());
        System.out.println("Active Employees: " + employeeService.getActiveEmployees());
        System.out.println("=========================================\n");
    }

    private String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private int getIntInput(String prompt) {
        System.out.print(prompt);
        try {
            int value = Integer.parseInt(scanner.nextLine().trim());
            return value;
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a valid number.");
            return -1;
        }
    }

    private double getDoubleInput(String prompt) {
        System.out.print(prompt);
        try {
            double value = Double.parseDouble(scanner.nextLine().trim());
            return value;
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a valid number.");
            return 0;
        }
    }
}
