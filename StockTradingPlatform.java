import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class Stock {
    String name;
    double price;

    Stock(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

class User {
    double balance;
    Map<String, Integer> portfolio;

    User(double balance) {
        this.balance = balance;
        portfolio = new HashMap<>();
    }

    void buyStock(String stockName, int quantity, double price) {
        double totalCost = quantity * price;

        if (balance >= totalCost) {
            balance -= totalCost;
            portfolio.put(stockName, portfolio.getOrDefault(stockName, 0) + quantity);
            System.out.println("Bought " + quantity + " shares of " + stockName);
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    void sellStock(String stockName, int quantity, double price) {
        if (portfolio.containsKey(stockName) && portfolio.get(stockName) >= quantity) {
            portfolio.put(stockName, portfolio.get(stockName) - quantity);
            balance += quantity * price;
            System.out.println("Sold " + quantity + " shares of " + stockName);
        } else {
            System.out.println("Not enough shares to sell!");
        }
    }

    void viewPortfolio() {
        System.out.println("\nPortfolio:");
        for (String stock : portfolio.keySet()) {
            System.out.println(stock + " : " + portfolio.get(stock) + " shares");
        }
        System.out.println("Balance: ₹" + balance);
    }
}

public class StockTradingPlatform {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        HashMap<String, Stock> market = new HashMap<>();
        market.put("TCS", new Stock("TCS", 3500));
        market.put("INFY", new Stock("INFY", 1500));
        market.put("RELIANCE", new Stock("RELIANCE", 2800));

        User user = new User(100000); // Initial balance

        while (true) {
            System.out.println("\n--- Stock Trading Platform ---");
            System.out.println("1. View Market");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("\nMarket Data:");
                    for (String key : market.keySet()) {
                        System.out.println(key + " : ₹" + market.get(key).price);
                    }
                    break;

                case 2:
                    System.out.print("Enter stock name: ");
                    String buyStock = sc.next().toUpperCase();
                    System.out.print("Enter quantity: ");
                    int buyQty = sc.nextInt();

                    if (market.containsKey(buyStock)) {
                        user.buyStock(buyStock, buyQty, market.get(buyStock).price);
                    } else {
                        System.out.println("Stock not found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter stock name: ");
                    String sellStock = sc.next().toUpperCase();
                    System.out.print("Enter quantity: ");
                    int sellQty = sc.nextInt();

                    if (market.containsKey(sellStock)) {
                        user.sellStock(sellStock, sellQty, market.get(sellStock).price);
                    } else {
                        System.out.println("Stock not found!");
                    }
                    break;

                case 4:
                    user.viewPortfolio();
                    break;

                case 5:
                    System.out.println("Thank you!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}