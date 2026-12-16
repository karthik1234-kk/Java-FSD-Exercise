package com.chennairide.model;

import com.chennairide.exception.InsufficientBalanceException;

public class Rider extends Person {
    private double walletBalance;

    public Rider(String name, String phone, double walletBalance) {
        super(name, phone);
        this.walletBalance = walletBalance;
    }

    @Override public String getRole() { return "Rider"; }

    public double getWalletBalance() { return walletBalance; }

    public void topUp(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
        walletBalance += amount;
    }

    /** Pays for a ride. Only WALLET payments touch the balance. */
    public void pay(double amount, PaymentMethod method) {
        if (method == PaymentMethod.WALLET) {
            if (walletBalance < amount) {
                throw new InsufficientBalanceException(String.format(
                        "Wallet balance Rs.%.2f is less than fare Rs.%.2f", walletBalance, amount));
            }
            walletBalance -= amount;
        }
    }
}
