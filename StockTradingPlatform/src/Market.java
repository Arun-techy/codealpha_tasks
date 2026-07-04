import java.util.ArrayList;

public class Market {

    // List to store available stocks
    private ArrayList<Stock> stocks;

    // Constructor
    public Market() {
        stocks = new ArrayList<>();

        // Add sample stocks
        stocks.add(new Stock("TCS", "Tata Consultancy Services", 4200.00));
        stocks.add(new Stock("INFY", "Infosys", 1650.00));
        stocks.add(new Stock("RELI", "Reliance Industries", 2950.00));
        stocks.add(new Stock("HDFC", "HDFC Bank", 1810.00));
        stocks.add(new Stock("ITC", "ITC Limited", 460.00));
    }

    // Display all stocks
    public void displayStocks() {

        System.out.println("\n========== STOCK MARKET ==========");
        System.out.printf("%-10s %-30s %-10s%n",
                "Symbol", "Company", "Price");
        System.out.println("--------------------------------------------------------------");

        for (Stock stock : stocks) {
            stock.display();
        }
    }

    // Find stock by symbol
    public Stock findStock(String symbol) {

        for (Stock stock : stocks) {

            if (stock.getSymbol().equalsIgnoreCase(symbol)) {
                return stock;
            }
        }

        return null;
    }

    // Return stock list
    public ArrayList<Stock> getStocks() {
        return stocks;
    }
}
