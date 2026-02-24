package com.spring.poorvapatel.web.flux.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "savings_accounts")
public class Savings {

    @Id
    private String id;

    private String accountHolder;
    private double balance;

    private double interestRate; // percent

    public Savings() {
    }

    public Savings(String id, String accountHolder, double balance, double interestRate) {
        this.id = id;
        this.accountHolder = accountHolder;
        this.balance = balance;
        this.interestRate = interestRate;
    }

    public String getId() {
        return id;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setAccountHolder(String accountHolder) {
        this.accountHolder = accountHolder;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }
}