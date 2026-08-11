package com.crimsonlogic.bankingloanmanagementsystem.model;

import java.time.LocalDate;
import java.util.Objects;

public abstract class Account {

    private long accountNumber;
    private double balance;
    private LocalDate openedDate;

    private String accountStatus;
    private String mpin;

    private String customerId;

    public Account() {
    }

    public Account(long accountNumber,
                   double balance,
                   LocalDate openedDate,
                   String accountStatus,
                   String mpin,
                   String customerId) {

        this.accountNumber = accountNumber;
        this.balance = balance;
        this.openedDate = openedDate;
        this.accountStatus = accountStatus;
        this.mpin = mpin;
        this.customerId = customerId;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public abstract void withdraw(double amount);

    public long getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(long accountNumber) {
        this.accountNumber = accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public LocalDate getOpenedDate() {
        return openedDate;
    }

    public void setOpenedDate(LocalDate openedDate) {
        this.openedDate = openedDate;
    }

    public String getAccountStatus() {
        return accountStatus;
    }

    public void setAccountStatus(String accountStatus) {
        this.accountStatus = accountStatus;
    }

    public String getMpin() {
        return mpin;
    }

    public void setMpin(String mpin) {
        this.mpin = mpin;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Account account = (Account) o;

        return accountNumber == account.accountNumber
                && Double.compare(account.balance, balance) == 0
                && customerId == account.customerId
                && Objects.equals(openedDate, account.openedDate)
                && Objects.equals(accountStatus, account.accountStatus)
                && Objects.equals(mpin, account.mpin);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                accountNumber,
                balance,
                openedDate,
                accountStatus,
                mpin,
                customerId
        );
    }

    @Override
    public String toString() {
        return "Account{" +
                "accountNumber=" + accountNumber +
                ", balance=" + balance +
                ", openedDate=" + openedDate +
                ", accountStatus='" + accountStatus + '\'' +
                ", customerId=" + customerId +
                '}';
    }
}