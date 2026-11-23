package PortfolioManager;


import java.math.BigDecimal;

public class FinanceApplication {

    public static void main(String[] args) {

        // Create the first account using BankAccount
        BankAccount account1 = new BankAccount(
                123, "Pam", new BigDecimal("12500"));

        // Create the second account using Valuable
        Valuable account2 = new BankAccount(
                456, "Gary", new BigDecimal("1500"));

        // Deposit money into the first account
        account1.deposit(100);



        // Display the values of both accounts
        System.out.println("Account 1: $" + account1.getValue());
        System.out.println("Account 2: $" + account2.getValue());
    }
}