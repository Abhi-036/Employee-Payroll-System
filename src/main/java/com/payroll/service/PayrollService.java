package com.payroll.service;

import com.payroll.dao.EmployeeDAO;
import com.payroll.dao.PayrollDAO;
import com.payroll.model.Employee;
import com.payroll.model.Payroll;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

public class PayrollService {
    private EmployeeDAO employeeDAO;
    private PayrollDAO payrollDAO;

    public PayrollService() {
        this.employeeDAO = new EmployeeDAO();
        this.payrollDAO = new PayrollDAO();
    }

    public boolean processPayroll(String employeeId, YearMonth month, double hoursWorked, double otherDeductions) {
        Employee employee = employeeDAO.getEmployeeById(employeeId);
        if (employee == null || !employee.isActive()) {
            System.err.println("Employee not found or inactive!");
            return false;
        }

        Payroll existingPayroll = payrollDAO.getPayrollByEmployeeAndMonth(employeeId, month);
        if (existingPayroll != null) {
            System.err.println("Payroll already exists for this employee and month!");
            return false;
        }

        Payroll payroll = new Payroll(employeeId, month, employee.getBaseSalary(), hoursWorked);
        payroll.setOtherDeductions(otherDeductions);

        PayrollCalculationService.calculatePayroll(payroll);
        payroll.setStatus("PENDING");

        return payrollDAO.addPayroll(payroll);
    }

    public boolean approvePayroll(String employeeId, YearMonth month) {
        Payroll payroll = payrollDAO.getPayrollByEmployeeAndMonth(employeeId, month);
        if (payroll == null) {
            System.err.println("Payroll not found!");
            return false;
        }

        payroll.setStatus("APPROVED");
        payroll.setPaymentDate(LocalDate.now());
        return payrollDAO.updatePayroll(payroll);
    }

    public boolean rejectPayroll(String employeeId, YearMonth month) {
        Payroll payroll = payrollDAO.getPayrollByEmployeeAndMonth(employeeId, month);
        if (payroll == null) {
            System.err.println("Payroll not found!");
            return false;
        }

        payroll.setStatus("REJECTED");
        return payrollDAO.updatePayroll(payroll);
    }

    public Payroll getPayrollDetails(String employeeId, YearMonth month) {
        return payrollDAO.getPayrollByEmployeeAndMonth(employeeId, month);
    }

    public List<Payroll> getEmployeePayrollHistory(String employeeId) {
        return payrollDAO.getPayrollsByEmployee(employeeId);
    }

    public List<Payroll> getMonthlyPayrolls(YearMonth month) {
        return payrollDAO.getPayrollsByMonth(month);
    }

    public double getMonthlyPayrollTotal(YearMonth month) {
        return payrollDAO.getTotalPayrollAmount(month);
    }

    public void printPayrollReport(YearMonth month) {
        List<Payroll> payrolls = payrollDAO.getPayrollsByMonth(month);

        System.out.println("\n========================================");
        System.out.println("PAYROLL REPORT - " + month);
        System.out.println("========================================");

        if (payrolls.isEmpty()) {
            System.out.println("No payroll records found for this month.");
            return;
        }

        double totalGross = 0;
        double totalDeductions = 0;
        double totalNet = 0;

        System.out.printf("%-15s %-25s %-12s %-12s %-12s%n",
                "Employee ID", "Month", "Gross", "Deductions", "Net Salary");
        System.out.println("-".repeat(80));

        for (Payroll payroll : payrolls) {
            System.out.printf("%-15s %-25s %-12.2f %-12.2f %-12.2f%n",
                    payroll.getEmployeeId(),
                    payroll.getPayrollMonth(),
                    payroll.getGrossSalary(),
                    PayrollCalculationService.calculateTotalDeductions(payroll),
                    payroll.getNetSalary());

            totalGross += payroll.getGrossSalary();
            totalDeductions += PayrollCalculationService.calculateTotalDeductions(payroll);
            totalNet += payroll.getNetSalary();
        }

        System.out.println("-".repeat(80));
        System.out.printf("%-15s %-25s %-12.2f %-12.2f %-12.2f%n",
                "", "TOTAL", totalGross, totalDeductions, totalNet);
        System.out.println("========================================\n");
    }
}
