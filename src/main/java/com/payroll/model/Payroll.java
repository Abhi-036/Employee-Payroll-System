package com.payroll.model;

import org.bson.types.ObjectId;
import java.time.LocalDate;
import java.time.YearMonth;

public class Payroll {
    private ObjectId id;
    private String employeeId;
    private YearMonth payrollMonth;
    private double baseSalary;
    private double hoursWorked;
    private double grossSalary;
    private double taxDeduction;
    private double insuranceDeduction;
    private double otherDeductions;
    private double netSalary;
    private LocalDate paymentDate;
    private String status;

    public Payroll() {
    }

    public Payroll(String employeeId, YearMonth payrollMonth, double baseSalary, double hoursWorked) {
        this.employeeId = employeeId;
        this.payrollMonth = payrollMonth;
        this.baseSalary = baseSalary;
        this.hoursWorked = hoursWorked;
        this.status = "PENDING";
    }

    public ObjectId getId() {
        return id;
    }

    public void setId(ObjectId id) {
        this.id = id;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public YearMonth getPayrollMonth() {
        return payrollMonth;
    }

    public void setPayrollMonth(YearMonth payrollMonth) {
        this.payrollMonth = payrollMonth;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(double baseSalary) {
        this.baseSalary = baseSalary;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    public void setHoursWorked(double hoursWorked) {
        this.hoursWorked = hoursWorked;
    }

    public double getGrossSalary() {
        return grossSalary;
    }

    public void setGrossSalary(double grossSalary) {
        this.grossSalary = grossSalary;
    }

    public double getTaxDeduction() {
        return taxDeduction;
    }

    public void setTaxDeduction(double taxDeduction) {
        this.taxDeduction = taxDeduction;
    }

    public double getInsuranceDeduction() {
        return insuranceDeduction;
    }

    public void setInsuranceDeduction(double insuranceDeduction) {
        this.insuranceDeduction = insuranceDeduction;
    }

    public double getOtherDeductions() {
        return otherDeductions;
    }

    public void setOtherDeductions(double otherDeductions) {
        this.otherDeductions = otherDeductions;
    }

    public double getNetSalary() {
        return netSalary;
    }

    public void setNetSalary(double netSalary) {
        this.netSalary = netSalary;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Payroll{" +
                "id='" + id + '\'' +
                ", employeeId='" + employeeId + '\'' +
                ", payrollMonth=" + payrollMonth +
                ", baseSalary=" + baseSalary +
                ", hoursWorked=" + hoursWorked +
                ", grossSalary=" + grossSalary +
                ", taxDeduction=" + taxDeduction +
                ", insuranceDeduction=" + insuranceDeduction +
                ", otherDeductions=" + otherDeductions +
                ", netSalary=" + netSalary +
                ", paymentDate=" + paymentDate +
                ", status='" + status + '\'' +
                '}';
    }
}
