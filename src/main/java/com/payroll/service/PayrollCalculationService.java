package com.payroll.service;

import com.payroll.model.Payroll;

public class PayrollCalculationService {
    private static final double TAX_RATE = 0.12;
    private static final double INSURANCE_RATE = 0.05;
    private static final double STANDARD_HOURS_PER_MONTH = 160;
    private static final double OVERTIME_MULTIPLIER = 1.5;

    public static void calculatePayroll(Payroll payroll) {
        double hourlyRate = payroll.getBaseSalary() / STANDARD_HOURS_PER_MONTH;

        double regularHours = Math.min(payroll.getHoursWorked(), STANDARD_HOURS_PER_MONTH);
        double overtimeHours = Math.max(0, payroll.getHoursWorked() - STANDARD_HOURS_PER_MONTH);

        double regularPay = regularHours * hourlyRate;
        double overtimePay = overtimeHours * hourlyRate * OVERTIME_MULTIPLIER;

        double grossSalary = regularPay + overtimePay;
        double taxDeduction = calculateTax(grossSalary);
        double insuranceDeduction = grossSalary * INSURANCE_RATE;

        double netSalary = grossSalary - taxDeduction - insuranceDeduction - payroll.getOtherDeductions();

        payroll.setGrossSalary(Math.round(grossSalary * 100.0) / 100.0);
        payroll.setTaxDeduction(Math.round(taxDeduction * 100.0) / 100.0);
        payroll.setInsuranceDeduction(Math.round(insuranceDeduction * 100.0) / 100.0);
        payroll.setNetSalary(Math.round(netSalary * 100.0) / 100.0);
    }

    private static double calculateTax(double grossSalary) {
        if (grossSalary <= 10000) {
            return 0;
        } else if (grossSalary <= 30000) {
            return (grossSalary - 10000) * 0.05;
        } else if (grossSalary <= 60000) {
            return 1000 + (grossSalary - 30000) * 0.10;
        } else {
            return 4000 + (grossSalary - 60000) * TAX_RATE;
        }
    }

    public static double calculateBonus(double baseSalary, int yearsOfService) {
        if (yearsOfService < 1) {
            return 0;
        } else if (yearsOfService < 3) {
            return baseSalary * 0.05;
        } else if (yearsOfService < 5) {
            return baseSalary * 0.10;
        } else if (yearsOfService < 10) {
            return baseSalary * 0.15;
        } else {
            return baseSalary * 0.20;
        }
    }

    public static double calculateProvidentFund(double baseSalary) {
        return baseSalary * 0.12;
    }

    public static double calculateTotalDeductions(Payroll payroll) {
        return payroll.getTaxDeduction() +
               payroll.getInsuranceDeduction() +
               payroll.getOtherDeductions();
    }

    public static double calculateTakeHome(Payroll payroll) {
        return payroll.getNetSalary();
    }
}
