package com.payroll.model;

import org.bson.types.ObjectId;
import java.time.LocalDate;

public class Employee {
    private ObjectId id;
    private String employeeId;
    private String name;
    private String position;
    private String department;
    private double baseSalary;
    private double hourlyRate;
    private LocalDate dateOfJoining;
    private String email;
    private String phoneNumber;
    private boolean active;

    public Employee() {
    }

    public Employee(String employeeId, String name, String position, String department,
                    double baseSalary, LocalDate dateOfJoining, String email, String phoneNumber) {
        this.employeeId = employeeId;
        this.name = name;
        this.position = position;
        this.department = department;
        this.baseSalary = baseSalary;
        this.hourlyRate = baseSalary / 160;
        this.dateOfJoining = dateOfJoining;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.active = true;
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(double baseSalary) {
        this.baseSalary = baseSalary;
        this.hourlyRate = baseSalary / 160;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(double hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    public LocalDate getDateOfJoining() {
        return dateOfJoining;
    }

    public void setDateOfJoining(LocalDate dateOfJoining) {
        this.dateOfJoining = dateOfJoining;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id='" + id + '\'' +
                ", employeeId='" + employeeId + '\'' +
                ", name='" + name + '\'' +
                ", position='" + position + '\'' +
                ", department='" + department + '\'' +
                ", baseSalary=" + baseSalary +
                ", hourlyRate=" + hourlyRate +
                ", dateOfJoining=" + dateOfJoining +
                ", email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", active=" + active +
                '}';
    }
}
