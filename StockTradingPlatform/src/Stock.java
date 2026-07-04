public class Stock {

    // Attributes
    private String symbol;
    private String name;
    private double price;

    // Constructor
    public Stock(String symbol, String name, double price) {
        this.symbol = symbol;
        this.name = name;
        this.price = price;
    }

    // Getters
    public String getSymbol() {
        return symbol;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    // Setter
    public void setPrice(double price) {
        this.price = price;
    }

    // Display Stock Details
    public void display() {
        System.out.printf("%-8s %-20s ₹%.2f%n",
                symbol,
                name,
                price);
    }

    @Override
    public String toString() {
        return symbol + " - " + name + " : ₹" + price;
    }
}
