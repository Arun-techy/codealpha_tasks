import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Market market = new Market();
        Portfolio portfolio = new Portfolio();

        int choice;

        do {

            System.out.println("\n====================================");
            System.out.println("      STOCK TRADING PLATFORM");
            System.out.println("====================================");
            System.out.println("1. View Market");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Transaction History");
            System.out.println("6. Save Portfolio");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    market.displayStocks();
                    break;

                case 2:

                    market.displayStocks();

                    System.out.print("\nEnter Stock Symbol: ");
                    String buySymbol = scanner.next();

                    Stock buyStock = market.findStock(buySymbol);

                    if (buyStock == null) {
                        System.out.println("Stock not found.");
                        break;
                    }

                    System.out.print("Enter Quantity: ");
                    int buyQty = scanner.nextInt();

                    portfolio.buyStock(buyStock, buyQty);

                    break;

                case 3:

                    market.displayStocks();

                    System.out.print("\nEnter Stock Symbol: ");
                    String sellSymbol = scanner.next();

                    Stock sellStock = market.findStock(sellSymbol);

                    if (sellStock == null) {
                        System.out.println("Stock not found.");
                        break;
                    }

                    System.out.print("Enter Quantity: ");
                    int sellQty = scanner.nextInt();

                    portfolio.sellStock(sellStock, sellQty);

                    break;

                case 4:
                    portfolio.showPortfolio(market);
                    break;

                case 5:
                    portfolio.showTransactions();
                    break;

                case 6:
                    FileManager.savePortfolio(portfolio);
                    break;

                case 7:
                    System.out.println("\nThank you for using Stock Trading Platform.");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 7);

        scanner.close();
    }
}