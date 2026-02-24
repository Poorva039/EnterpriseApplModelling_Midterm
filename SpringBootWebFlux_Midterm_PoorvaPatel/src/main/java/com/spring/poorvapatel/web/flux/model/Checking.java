package com.spring.poorvapatel.web.flux.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "checking_accounts")
public class Checking {

    @Id
    private String id;

    private String accountHolder;
    private double balance;

    private double insufficientFundFee;

    public Checking() {
    }

    public Checking(String id, String accountHolder, double balance, double insufficientFundFee) {
        this.id = id;
        this.accountHolder = accountHolder;
        this.balance = balance;
        this.insufficientFundFee = insufficientFundFee;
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

    public double getInsufficientFundFee() {
        return insufficientFundFee;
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

    public void setInsufficientFundFee(double insufficientFundFee) {
        this.insufficientFundFee = insufficientFundFee;
    }
}