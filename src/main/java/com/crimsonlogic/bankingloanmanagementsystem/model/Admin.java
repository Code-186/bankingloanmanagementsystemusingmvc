package com.crimsonlogic.bankingloanmanagementsystem.model;


import java.util.Objects;

public class Admin extends User {

    private String role;
    private double salary;
    private String branchId;

    public Admin() {
    }

    public Admin(String userId,
                 String name,
                 String phoneNumber,
                 String email,
                 String address,
                 String password,
                 String dateOfBirth,
                 String bankName,
                 String status,
                 String role,
                 double salary,
                 String branchId) {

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

        this.role = role;
        this.salary = salary;
        this.branchId = branchId;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getBranchId() {
        return branchId;
    }

    public void setBranchId(String branchId) {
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

        Admin admin = (Admin) o;

        return Double.compare(admin.salary, salary) == 0
                && branchId == admin.branchId
                && Objects.equals(role, admin.role);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                super.hashCode(),
                role,
                salary,
                branchId
        );
    }

    @Override
    public String toString() {

        return "Admin{" +
                "userId=" + getUserId() +
                ", name='" + getName() + '\'' +
                ", phoneNumber='" + getPhoneNumber() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", address='" + getAddress() + '\'' +
                ", bankName='" + getBankName() + '\'' +
                ", dateOfBirth='" + getDateOfBirth() + '\'' +
                ", status='" + getStatus() + '\'' +
                ", role='" + role + '\'' +
                ", salary=" + salary +
                ", branchId=" + branchId +
                '}';
    }
}