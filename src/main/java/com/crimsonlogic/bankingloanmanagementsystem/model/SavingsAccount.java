package com.crimsonlogic.bankingloanmanagementsystem.model;

import java.time.LocalDate;
import java.util.Objects;

public class SavingsAccount extends Account {

    private double interestRate;

    public SavingsAccount() {
    }

    public SavingsAccount(long accountNumber,
                          double balance,
                          LocalDate openedDate,
                          String accountStatus,
                          String mpin,
                          String customerId,
                          double interestRate) {

        super(
                accountNumber,
                balance,
                openedDate,
                accountStatus,
                mpin,
                customerId
        );

        this.interestRate = interestRate;
    }

    @Override
    public void withdraw(double amount) {

        if (amount <= 0) {

            throw new InsufficientBalanceException(
                    "Invalid Withdrawal Amount");
        }

        if (amount > getBalance()) {

            throw new InsufficientBalanceException(
                    "Insufficient Balance");
        }

        if ((getBalance() - amount) < 1000) {

            throw new InsufficientBalanceException(
                    "Minimum balance of 1000 must be maintained");
        }

        setBalance(
                getBalance() - amount);
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    @Override
    public String toString() {

        return "SavingsAccount{" +
                "accountNumber=" + getAccountNumber() +
                ", balance=" + getBalance() +
                ", openedDate=" + getOpenedDate() +
                ", accountStatus='" + getAccountStatus() + '\'' +
                ", customerId=" + getCustomerId() +
                ", interestRate=" + interestRate +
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

        SavingsAccount that = (SavingsAccount) o;

        return Double.compare(
                that.interestRate,
                interestRate) == 0;
    }

    @Override
    public int hashCode() {

        return Objects.hash(
                super.hashCode(),
                interestRate);
    }
}