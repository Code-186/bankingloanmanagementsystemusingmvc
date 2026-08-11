package com.crimsonlogic.bankingloanmanagementsystem.model;


import java.time.LocalDate;
import java.util.Objects;

public class CurrentAccount extends Account {

    private double overdraftLimit;

    public CurrentAccount() {
    }

    public CurrentAccount(long accountNumber,
                          double balance,
                          LocalDate openedDate,
                          String accountStatus,
                          String mpin,
                          String customerId,
                          double overdraftLimit) {

        super(
                accountNumber,
                balance,
                openedDate,
                accountStatus,
                mpin,
                customerId
        );

        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) {

        if (amount <= 0) {

            throw new InsufficientBalanceException(
                    "Invalid Withdrawal Amount");
        }

        if (getBalance() + overdraftLimit < amount) {

            throw new InsufficientBalanceException(
                    "Overdraft Limit Exceeded");
        }

        setBalance(
                getBalance() - amount);
    }

    public double getOverdraftLimit() {
        return overdraftLimit;
    }

    public void setOverdraftLimit(double overdraftLimit) {
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public String toString() {

        return "CurrentAccount{" +
                "accountNumber=" + getAccountNumber() +
                ", balance=" + getBalance() +
                ", openedDate=" + getOpenedDate() +
                ", accountStatus='" + getAccountStatus() + '\'' +
                ", customerId=" + getCustomerId() +
                ", overdraftLimit=" + overdraftLimit +
                '}';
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

        CurrentAccount that = (CurrentAccount) o;

        return Double.compare(
                that.overdraftLimit,
                overdraftLimit) == 0;
    }

    @Override
    public int hashCode() {

        return Objects.hash(
                super.hashCode(),
                overdraftLimit);
    }
}