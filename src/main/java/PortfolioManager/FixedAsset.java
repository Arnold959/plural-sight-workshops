package PortfolioManager;

// Abstract parent class
public abstract class FixedAsset implements Valuable {

    // Properties
    private String name;
    private double marketValue;

    // Constructor
    public FixedAsset(String name, double marketValue) {
        this.name = name;
        this.marketValue = marketValue;
    }

    // Get the name
    public String getName() {
        return name;
    }

    // Get the market value
    public double getMarketValue() {
        return marketValue;
    }

    // Return the asset value
    @Override
    public double getValue() {
        return marketValue;
    }
}
