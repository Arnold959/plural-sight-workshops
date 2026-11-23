package PortfolioManager;


// House inherits from FixedAsset
public class House extends FixedAsset {

    // Properties
    private int yearBuilt;
    private int squareFeet;
    private int bedrooms;

    // Constructor
    public House(int yearBuilt, int squareFeet, int bedrooms) {
        super("House", 0);

        this.yearBuilt = yearBuilt;
        this.squareFeet = squareFeet;
        this.bedrooms = bedrooms;
    }

    // Get the year built
    public int getYearBuilt() {
        return yearBuilt;
    }

    // Get the square feet
    public int getSquareFeet() {
        return squareFeet;
    }

    // Get the bedrooms
    public int getBedrooms() {
        return bedrooms;
    }

    // Override getValue
    @Override
    public double getValue() {
        return getMarketValue();
    }
}
