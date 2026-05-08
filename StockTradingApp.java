import java.util.*;

class Stock {
    String name;
    double price;

    Stock(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

class Holding {
    Stock stock;
    int quantity;
    double buyPrice;

    Holding(Stock stock, int quantity, double buyPrice) {
        this.stock = stock;
        this.quantity = quantity;
        this.buyPrice = buyPrice;
    }
}

class Portfolio {
    ArrayList<Holding> holdings = new ArrayList<>();
    double balance = 10000;

    void buy(Stock stock, int qty) {
        double cost = stock.price * qty;
        if (cost <= balance) {
            holdings.add(new Holding(stock, qty, stock.price));
            balance -= cost;
        }
    }

    void sell(String name, int qty) {
        for (Holding h : holdings) {
            if (h.stock.name.equalsIgnoreCase(name) && h.quantity >= qty) {
                h.quantity -= qty;
                balance += h.stock.price * qty;
                return;
            }
        }
    }

    double value() {
        double total = balance;
        for (Holding h : holdings) {
            total += h.quantity * h.stock.price;
        }
        return total;
    }
}

public class StockTradingApp {
    static ArrayList<Stock> market = new ArrayList<>();
    static Portfolio portfolio = new Portfolio();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        market.add(new Stock("AAPL", 150));
        market.add(new Stock("GOOG", 2800));
        market.add(new Stock("TSLA", 700));

        while (true) {
            System.out.println("1 View Market");
            System.out.println("2 Buy Stock");
            System.out.println("3 Sell Stock");
            System.out.println("4 Portfolio Value");
            System.out.println("5 Exit");

            int ch = sc.nextInt();
            sc.nextLine();

            if (ch == 1) showMarket();
            else if (ch == 2) buy();
            else if (ch == 3) sell();
            else if (ch == 4) System.out.println(portfolio.value());
            else break;
        }
    }

    static void showMarket() {
        for (Stock s : market) {
            System.out.println(s.name + " " + s.price);
        }
    }

    static void buy() {
        String name = sc.nextLine();
        int qty = sc.nextInt();
        for (Stock s : market) {
            if (s.name.equalsIgnoreCase(name)) {
                portfolio.buy(s, qty);
                return;
            }
        }
    }

    static void sell() {
        String name = sc.nextLine();
        int qty = sc.nextInt();
        portfolio.sell(name, qty);
    }
}