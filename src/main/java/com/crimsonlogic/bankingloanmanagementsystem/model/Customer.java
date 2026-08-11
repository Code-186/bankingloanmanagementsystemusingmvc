package com.crimsonlogic.bankingloanmanagementsystem.model;

import java.util.Objects;

public class Customer extends User {

    private String branchId;

    private String nomineeName;
    private String nomineeRelationship;
    private String nomineePhoneNumber;

    public Customer() {
    }

    public Customer(String userId,
                    String name,
                    String phoneNumber,
                    String email,
                    String address,
                    String password,
                    String dateOfBirth,
                    String bankName,
                    String status,
                    String branchId,
                    String nomineeName,
                    String nomineeRelationship,
                    String nomineePhoneNumber) {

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

        this.branchId = branchId;
        this.nomineeName = nomineeName;
        this.nomineeRelationship = nomineeRelationship;
        this.nomineePhoneNumber = nomineePhoneNumber;
    }

    public String getBranchId() {
        return branchId;
    }

    public void setBranchId(String branchId) {
        this.branchId = branchId;
    }

    public String getNomineeName() {
        return nomineeName;
    }

    public void setNomineeName(String nomineeName) {
        this.nomineeName = nomineeName;
    }

    public String getNomineeRelationship() {
        return nomineeRelationship;
    }

    public void setNomineeRelationship(String nomineeRelationship) {
        this.nomineeRelationship = nomineeRelationship;
    }

    public String getNomineePhoneNumber() {
        return nomineePhoneNumber;
    }

    public void setNomineePhoneNumber(String nomineePhoneNumber) {
        this.nomineePhoneNumber = nomineePhoneNumber;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;

        Customer customer = (Customer) o;

        return branchId == customer.branchId
                && Objects.equals(nomineeName, customer.nomineeName)
                && Objects.equals(nomineeRelationship, customer.nomineeRelationship)
                && Objects.equals(nomineePhoneNumber, customer.nomineePhoneNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                super.hashCode(),
                branchId,
                nomineeName,
                nomineeRelationship,
                nomineePhoneNumber
        );
    }

    @Override
    public String toString() {
        return "Customer{" +
                "userId=" + getUserId() +
                ", name='" + getName() + '\'' +
                ", phoneNumber='" + getPhoneNumber() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", address='" + getAddress() + '\'' +
                ", bankName='" + getBankName() + '\'' +
                ", dateOfBirth='" + getDateOfBirth() + '\'' +
                ", status='" + getStatus() + '\'' +
                ", branchId=" + branchId +
                ", nomineeName='" + nomineeName + '\'' +
                ", nomineeRelationship='" + nomineeRelationship + '\'' +
                ", nomineePhoneNumber='" + nomineePhoneNumber + '\'' +
                '}';
    }
}