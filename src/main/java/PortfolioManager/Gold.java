package PortfolioManager;


// Gold inherits from FixedAsset
public class Gold extends FixedAsset {

    // Property
    private double weight;

    // Constructor
    public Gold(double weight) {
        super("Gold", 0);
        this.weight = weight;
    }

    // Get the weight
    public double getWeight() {
        return weight;
    }

    // Override getValue
    @Override
    public double getValue() {
        return getMarketValue();
    }
}