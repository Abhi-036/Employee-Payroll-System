package com.payroll.service;

import com.payroll.dao.EmployeeDAO;
import com.payroll.model.Employee;

import java.time.LocalDate;
import java.util.List;

public class EmployeeService {
    private EmployeeDAO employeeDAO;

    public EmployeeService() {
        this.employeeDAO = new EmployeeDAO();
    }

    public boolean addEmployee(String employeeId, String name, String position, String department,
                               double baseSalary, LocalDate dateOfJoining, String email, String phoneNumber) {
        Employee employee = new Employee(employeeId, name, position, department, baseSalary, dateOfJoining, email, phoneNumber);
        return employeeDAO.addEmployee(employee);
    }

    public Employee getEmployeeById(String employeeId) {
        return employeeDAO.getEmployeeById(employeeId);
    }

    public List<Employee> getAllEmployees() {
        return employeeDAO.getAllEmployees();
    }

    public List<Employee> getEmployeesByDepartment(String department) {
        return employeeDAO.getEmployeesByDepartment(department);
    }

    public boolean updateEmployee(String employeeId, String name, String position, String department,
                                  double baseSalary, String email, String phoneNumber) {
        Employee employee = employeeDAO.getEmployeeById(employeeId);
        if (employee == null) {
            return false;
        }

        employee.setName(name);
        employee.setPosition(position);
        employee.setDepartment(department);
        employee.setBaseSalary(baseSalary);
        employee.setEmail(email);
        employee.setPhoneNumber(phoneNumber);

        return employeeDAO.updateEmployee(employee);
    }

    public boolean deleteEmployee(String employeeId) {
        return employeeDAO.deleteEmployee(employeeId);
    }

    public boolean deactivateEmployee(String employeeId) {
        return employeeDAO.deactivateEmployee(employeeId);
    }

    public long getTotalEmployees() {
        return employeeDAO.getTotalEmployeeCount();
    }

    public long getActiveEmployees() {
        return employeeDAO.getActiveEmployeeCount();
    }

    public void printEmployeeDetails(String employeeId) {
        Employee employee = employeeDAO.getEmployeeById(employeeId);

        if (employee == null) {
            System.out.println("Employee not found!");
            return;
        }

        System.out.println("\n========================================");
        System.out.println("EMPLOYEE DETAILS");
        System.out.println("========================================");
        System.out.println("Employee ID: " + employee.getEmployeeId());
        System.out.println("Name: " + employee.getName());
        System.out.println("Position: " + employee.getPosition());
        System.out.println("Department: " + employee.getDepartment());
        System.out.println("Base Salary: " + employee.getBaseSalary());
        System.out.println("Hourly Rate: " + employee.getHourlyRate());
        System.out.println("Date of Joining: " + employee.getDateOfJoining());
        System.out.println("Email: " + employee.getEmail());
        System.out.println("Phone: " + employee.getPhoneNumber());
        System.out.println("Status: " + (employee.isActive() ? "Active" : "Inactive"));
        System.out.println("========================================\n");
    }

    public void printAllEmployees() {
        List<Employee> employees = employeeDAO.getAllEmployees();

        if (employees.isEmpty()) {
            System.out.println("No employees found!");
            return;
        }

        System.out.println("\n========================================");
        System.out.println("ALL EMPLOYEES");
        System.out.println("========================================");
        System.out.printf("%-12s %-20s %-15s %-15s %-12s %-8s%n",
                "ID", "Name", "Position", "Department", "Salary", "Status");
        System.out.println("-".repeat(95));

        for (Employee emp : employees) {
            System.out.printf("%-12s %-20s %-15s %-15s %-12.2f %-8s%n",
                    emp.getEmployeeId(),
                    emp.getName(),
                    emp.getPosition(),
                    emp.getDepartment(),
                    emp.getBaseSalary(),
                    emp.isActive() ? "Active" : "Inactive");
        }

        System.out.println("========================================");
        System.out.println("Total Employees: " + employees.size());
        System.out.println("Active Employees: " + employeeDAO.getActiveEmployeeCount());
        System.out.println("========================================\n");
    }
}
