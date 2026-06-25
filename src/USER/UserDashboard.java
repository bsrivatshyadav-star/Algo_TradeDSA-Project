package USER;

import java.util.Scanner;

import ANALYTICS.ExchangeRoute;
import STOCK.DisplayStocks;
import ANALYTICS.MarketGraph;
import ANALYTICS.MergeSortStocks;
import ANALYTICS.QuickSortStocks;
import ANALYTICS.RiskMonitor;
import ANALYTICS.TradingStrategy;
import ANALYTICS.SegmentTreeAnalysis;

public class UserDashboard {

    public static final String RESET = "\u001B[0m";
    public static final String BRIGHT_CYAN = "\u001B[96m";
    public static final String BRIGHT_GREEN = "\u001B[92m";
    public static final String BRIGHT_RED = "\u001B[91m";
    public static final String BRIGHT_YELLOW = "\u001B[93m";
    public static final String BRIGHT_WHITE = "\u001B[97m";
    public static final String BRIGHT_BLUE = "\u001B[94m";

    public void menu(String username) {

        Scanner sc = new Scanner(System.in);
        int choice;

        while(true) {

            System.out.println();
            System.out.println(BRIGHT_CYAN);
            System.out.println("====================================================");
            System.out.println("                USER DASHBOARD");
            System.out.println("====================================================");
            System.out.println(RESET);

            System.out.println(BRIGHT_WHITE);
            System.out.println("Welcome Back : " + username.toUpperCase());
            System.out.println("Status       : ACTIVE USER");
            System.out.println(RESET);

            System.out.println(BRIGHT_YELLOW);
            System.out.println("----------------------------------------------------");
            System.out.println("               AVAILABLE OPTIONS");
            System.out.println("----------------------------------------------------");
            System.out.println(RESET);

            System.out.println(BRIGHT_GREEN + "[1]  View Stocks");
            System.out.println(BRIGHT_GREEN + "[2]  Buy Stock");
            System.out.println(BRIGHT_GREEN + "[3]  Sell Stock");
            System.out.println(BRIGHT_GREEN + "[4]  View Portfolio");
            System.out.println(BRIGHT_GREEN + "[5]  Transaction History");
            System.out.println(BRIGHT_GREEN + "[6]  Sort Stocks");
            System.out.println(BRIGHT_GREEN + "[7]  Top Performing Stocks");
            System.out.println(BRIGHT_GREEN + "[8]  Risk Monitor");
            System.out.println(BRIGHT_GREEN + "[9]  Trading Strategy");
            System.out.println(BRIGHT_GREEN + "[10] Stock Price Range Analysis");
            System.out.println(BRIGHT_GREEN + "[11] Find Related Stocks");
            System.out.println(BRIGHT_GREEN + "[12] Find Cheapest Trading Route");
            System.out.println(BRIGHT_RED + "[13] Logout");

            System.out.print(BRIGHT_YELLOW +
                    "Enter Choice : " + RESET);

            choice = sc.nextInt();
            sc.nextLine();

            if(choice == 1) {
                System.out.println(BRIGHT_BLUE + "Loading Stock Market..." + RESET);
                DisplayStocks display = new DisplayStocks();
                display.display();
            }

            else if(choice == 2) {
                System.out.println(BRIGHT_BLUE + "Opening Buy Portal..." + RESET);
                BuyStock buy = new BuyStock();
                buy.buy(username);
            }

            else if(choice == 3) {
                System.out.println(BRIGHT_BLUE + "Opening Sell Portal..." + RESET);
                SellStock sell = new SellStock();
                sell.sell(username);
            }

            else if(choice == 4) {
                System.out.println(BRIGHT_BLUE + "Loading Portfolio..." + RESET);
                Portfolio p = new Portfolio();
                p.showPortfolio(username);
            }

            else if(choice == 5) {
                System.out.println(BRIGHT_BLUE + "Loading Transaction History..." + RESET);
                TransactionHistory t = new TransactionHistory();
                t.showHistory(username);
            }

            else if(choice == 6) {
                System.out.println(BRIGHT_BLUE + "Sorting Stocks..." + RESET);
                MergeSortStocks merge = new MergeSortStocks();
                merge.loadStocks();
            }

            else if(choice == 7) {
                System.out.println(BRIGHT_BLUE + "Analyzing Market Trends..." + RESET);
                QuickSortStocks quick = new QuickSortStocks();
                quick.loadStocks();
            }

            else if(choice == 8) {
                System.out.println(BRIGHT_BLUE + "Checking Market Risks..." + RESET);
                RiskMonitor risk = new RiskMonitor();
                risk.checkRisk(username);
            }

            else if(choice == 9) {
                System.out.println(BRIGHT_BLUE + "Generating Trading Strategy..." + RESET);
                TradingStrategy strategy = new TradingStrategy();
                strategy.suggest();
            }

            else if(choice == 10) {
                System.out.println(BRIGHT_BLUE + "Opening Range Analysis..." + RESET);
                SegmentTreeAnalysis segment = new SegmentTreeAnalysis();
                segment.analyze();
            }

            else if(choice == 11) {
                System.out.println(BRIGHT_BLUE + "Finding Related Stocks..." + RESET);
                MarketGraph graph = new MarketGraph();
                graph.analyze();
            }

            else if(choice == 12) {
                System.out.println(BRIGHT_BLUE + "Finding Cheapest Trading Route..." + RESET);
                ExchangeRoute route = new ExchangeRoute();
                route.findRoute();
            }

            else if(choice == 13) {

                System.out.println(BRIGHT_GREEN);
                System.out.println("====================================================");
                System.out.println("            LOGGED OUT SUCCESSFULLY");
                System.out.println("====================================================");
                System.out.println(RESET);

                System.out.println(BRIGHT_WHITE +
                        "Thank You For Using AlgoTrade!" + RESET);

                break;
            }

            else {

                System.out.println(BRIGHT_RED);
                System.out.println("====================================================");
                System.out.println("               INVALID CHOICE");
                System.out.println("====================================================");
                System.out.println(RESET);

                System.out.println(BRIGHT_WHITE +
                        "Please Enter A Valid Option!" + RESET);
            }
        }
    }
}