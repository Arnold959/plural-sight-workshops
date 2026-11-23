package PortfolioManager;


import java.math.BigDecimal;

// CreditCard implements Valuable
public class CreditCard implements Valuable {

    // Properties
    private String name;
    private String accountNumber;
    private BigDecimal balance;

    // Constructor
    public CreditCard(String name, String accountNumber,
                      BigDecimal balance) {

        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Add a charge to the credit card
    public void charge(double amount) {
        balance = balance.add(BigDecimal.valueOf(amount));
    }

    // Make a payment
    public void payment(double amount) {
        balance = balance.subtract(BigDecimal.valueOf(amount));
    }

    // Implement getValue from Valuable
    @Override
    public double getValue() {
        return balance.negate().doubleValue();
    }
}
