package com.crimsonlogic.bankingloanmanagementsystem.model;


import java.util.Objects;

public class Employee extends User {

    private String designation;
    private double salary;
    private int branchId;

    public Employee() {
    }

    public Employee(String userId,
                    String name,
                    String phoneNumber,
                    String email,
                    String address,
                    String password,
                    String dateOfBirth,
                    String bankName,
                    String status,
                    String designation,
                    double salary,
                    int branchId) {

        super(
                userId,
                name,
                phoneNumber,
                email,
                address,
                password,
                dateOfBirth,
                bankName,
                status
        );

        this.designation = designation;
        this.salary = salary;
        this.branchId = branchId;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public int getBranchId() {
        return branchId;
    }

    public void setBranchId(int branchId) {
        this.branchId = branchId;
    }

    @Override
    public boolean equals(Object o) {

        if (this == o) {
            return true;
        }

        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        if (!super.equals(o)) {
            return false;
        }

        Employee employee = (Employee) o;

        return Double.compare(employee.salary, salary) == 0
                && branchId == employee.branchId
                && Objects.equals(designation, employee.designation);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                super.hashCode(),
                designation,
                salary,
                branchId
        );
    }

    @Override
    public String toString() {
        return "Employee{" +
                "userId=" + getUserId() +
                ", name='" + getName() + '\'' +
                ", phoneNumber='" + getPhoneNumber() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", address='" + getAddress() + '\'' +
                ", bankName='" + getBankName() + '\'' +
                ", dateOfBirth='" + getDateOfBirth() + '\'' +
                ", status='" + getStatus() + '\'' +
                ", designation='" + designation + '\'' +
                ", salary=" + salary +
                ", branchId=" + branchId +
                '}';
    }
}