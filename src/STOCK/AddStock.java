package STOCK;

import java.util.Scanner;
import java.io.*;

public class AddStock {

    // DARK THEME COLORS
    public static final String RESET = "\u001B[0m";
    public static final String BRIGHT_CYAN = "\u001B[96m";
    public static final String BRIGHT_GREEN = "\u001B[92m";
    public static final String BRIGHT_RED = "\u001B[91m";
    public static final String BRIGHT_YELLOW = "\u001B[93m";
    public static final String BRIGHT_WHITE = "\u001B[97m";
    public static final String BRIGHT_BLUE = "\u001B[94m";

    BST tree = new BST();

    public void add() {

        Scanner sc = new Scanner(System.in);

        String stockName;
        int stockPrice;

        // HEADER
        System.out.println();
        System.out.println(BRIGHT_CYAN);
        System.out.println("====================================================");
        System.out.println("                    ADD STOCK");
        System.out.println("====================================================");
        System.out.println(RESET);

        // STOCK NAME
        System.out.print(BRIGHT_YELLOW +
                "Enter Stock Name : " + RESET);
        stockName = sc.nextLine();

        // STOCK PRICE
        System.out.print(BRIGHT_YELLOW +
                "Enter Stock Price : ₹" + RESET);
        stockPrice = sc.nextInt();

        // INSERT INTO BST
        tree.root =
                tree.insert(tree.root,
                        stockName,
                        stockPrice);

        try {

            FileWriter fw =
                    new FileWriter("Stocks.txt", true);

            fw.write(stockName
                    + ","
                    + stockPrice
                    + ","
                    + stockPrice
                    + ","
                    + stockPrice);

            fw.write("\n");
            fw.close();

            // SUCCESS MESSAGE
            System.out.println(BRIGHT_GREEN);
            System.out.println("====================================================");
            System.out.println("            STOCK ADDED SUCCESSFULLY");
            System.out.println("====================================================");
            System.out.println(RESET);

            // STOCK DETAILS
            System.out.println(BRIGHT_WHITE);
            System.out.println("Stock Name  : " + stockName);
            System.out.println("Stock Price : ₹" + stockPrice);
            System.out.println("Status      : LISTED ON ALGOTRADE");
            System.out.println(RESET);

            System.out.println(BRIGHT_BLUE +
                    "Market Updated Successfully!" + RESET);
        }

        catch(Exception e) {

            System.out.println(BRIGHT_RED);
            System.out.println("====================================================");
            System.out.println("                SYSTEM ERROR");
            System.out.println("====================================================");
            System.out.println(RESET);

            System.out.println(BRIGHT_WHITE + e + RESET);
        }
    }
}