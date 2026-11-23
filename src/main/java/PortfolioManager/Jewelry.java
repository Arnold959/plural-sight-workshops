package PortfolioManager;


// Jewelry inherits from FixedAsset
public class Jewelry extends FixedAsset {

    // Property
    private double karat;

    // Constructor
    public Jewelry(String name, double karat) {
        super(name, 0);
        this.karat = karat;
    }

    // Get karat
    public double getKarat() {
        return karat;
    }

    // Override the getValue method
    @Override
    public double getValue() {
        return getMarketValue();
    }
}
