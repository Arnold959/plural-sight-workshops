package PortfolioManager;

import java.math.BigDecimal;

// BankAccount implements the Valuable interface
public class BankAccount implements Valuable {

    // Properties
    private int accountNumber;
    private String name;
    private BigDecimal balance;

    // Constructor
    public BankAccount(int accountNumber, String name,
                       BigDecimal balance) {

        this.accountNumber = accountNumber;
        this.name = name;
        this.balance = balance;
    }

    // Deposit money into the account
    public void deposit(double amount) {
        balance = balance.add(BigDecimal.valueOf(amount));
    }

    // Withdraw money from the account
    public void withdraw(double amount) {
        balance = balance.subtract(BigDecimal.valueOf(amount));
    }

    // Get the current balance
    public BigDecimal getBalance() {
        return balance;
    }

    // Implement the method from Valuable
    @Override
    public double getValue() {
        return balance.doubleValue();
    }
}
