import java.util.ArrayList;
import java.util.HashMap;

public class Portfolio {

    // Stores stock symbol and quantity
    private HashMap<String, Integer> holdings;

    // Stores transaction history
    private ArrayList<Transaction> transactions;

    // Constructor
    public Portfolio() {
        holdings = new HashMap<>();
        transactions = new ArrayList<>();
    }

    // Buy Stock
    public void buyStock(Stock stock, int quantity) {

        int currentQty = holdings.getOrDefault(stock.getSymbol(), 0);
        holdings.put(stock.getSymbol(), currentQty + quantity);

        transactions.add(new Transaction(
                "BUY",
                stock.getSymbol(),
                quantity,
                stock.getPrice()));

        System.out.println("\nStock purchased successfully!");
    }

    // Sell Stock
    public void sellStock(Stock stock, int quantity) {

        int currentQty = holdings.getOrDefault(stock.getSymbol(), 0);

        if (currentQty < quantity) {
            System.out.println("\nNot enough shares to sell.");
            return;
        }

        holdings.put(stock.getSymbol(), currentQty - quantity);

        transactions.add(new Transaction(
                "SELL",
                stock.getSymbol(),
                quantity,
                stock.getPrice()));

        System.out.println("\nStock sold successfully!");
    }

    // Display Portfolio
    public void showPortfolio(Market market) {

        System.out.println("\n========== MY PORTFOLIO ==========");

        double totalValue = 0;

        if (holdings.isEmpty()) {
            System.out.println("Portfolio is empty.");
            return;
        }

        for (String symbol : holdings.keySet()) {

            int quantity = holdings.get(symbol);

            if (quantity == 0)
                continue;

            Stock stock = market.findStock(symbol);

            double value = quantity * stock.getPrice();

            totalValue += value;

            System.out.printf("%-10s Quantity: %-5d Value: ₹%.2f%n",
                    symbol,
                    quantity,
                    value);
        }

        System.out.println("-------------------------------------");
        System.out.printf("Total Portfolio Value : ₹%.2f%n", totalValue);
    }

    // Display Transaction History
    public void showTransactions() {

        System.out.println("\n========== TRANSACTION HISTORY ==========");

        if (transactions.isEmpty()) {
            System.out.println("No transactions available.");
            return;
        }

        for (Transaction transaction : transactions) {
            System.out.println(transaction);
        }
    }

    // Return Holdings
    public HashMap<String, Integer> getHoldings() {
        return holdings;
    }
}
