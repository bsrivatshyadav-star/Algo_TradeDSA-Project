package USER;

import java.util.Scanner;
import java.io.*;

public class SellStock {

    public static final String RESET = "\u001B[0m";
    public static final String BRIGHT_CYAN = "\u001B[96m";
    public static final String BRIGHT_GREEN = "\u001B[92m";
    public static final String BRIGHT_RED = "\u001B[91m";
    public static final String BRIGHT_YELLOW = "\u001B[93m";
    public static final String BRIGHT_WHITE = "\u001B[97m";
    public static final String BRIGHT_BLUE = "\u001B[94m";

    public void sell(String username) {

        Scanner sc = new Scanner(System.in);

        try {

            File portfolioFile = new File("Portfolio.txt");

            if(!portfolioFile.exists()) {
                System.out.println(BRIGHT_RED);
                System.out.println("====================================================");
                System.out.println("               NO STOCKS OWNED");
                System.out.println("====================================================");
                System.out.println(RESET);
                return;
            }

            BufferedReader showReader =
                    new BufferedReader(
                            new FileReader(portfolioFile));

            String line;
            boolean foundStocks = false;

            // HEADER
            System.out.println();
            System.out.println(BRIGHT_CYAN);
            System.out.println("====================================================");
            System.out.println("                  SELL STOCK");
            System.out.println("====================================================");
            System.out.println(RESET);

            // TABLE HEADER
            System.out.println(BRIGHT_YELLOW);

            System.out.printf(
                    "%-25s %-15s\n",
                    "STOCK NAME",
                    "SHARES");

            System.out.println("----------------------------------------------------");
            System.out.println(RESET);

            // DISPLAY USER STOCKS
            while((line = showReader.readLine()) != null) {

                String data[] = line.split(",");

                if(data[0].equalsIgnoreCase(username)) {

                    System.out.print(BRIGHT_WHITE);

                    System.out.printf(
                            "%-25s %-15s\n",
                            data[1],
                            data[2] + " Shares");

                    System.out.print(RESET);

                    foundStocks = true;
                }
            }

            showReader.close();

            if(foundStocks == false) {
                System.out.println(BRIGHT_RED);
                System.out.println("====================================================");
                System.out.println("               NO STOCKS OWNED");
                System.out.println("====================================================");
                System.out.println(RESET);
                return;
            }

            String stockName;
            int quantity;
            boolean found = false;
            int currentPrice = 0;

            System.out.print(BRIGHT_YELLOW +
                    "Enter Stock Name To Sell : " + RESET);
            stockName = sc.nextLine();

            System.out.print(BRIGHT_YELLOW +
                    "Enter Quantity To Sell   : " + RESET);
            quantity = sc.nextInt();

            BufferedReader stockReader =
                    new BufferedReader(
                            new FileReader("Stocks.txt"));

            while((line = stockReader.readLine()) != null) {

                String data[] = line.split(",");

                if(data[0].equalsIgnoreCase(stockName)) {
                    currentPrice = Integer.parseInt(data[2]);
                }
            }

            stockReader.close();

            File tempFile = new File("Temp.txt");

            BufferedReader br =
                    new BufferedReader(
                            new FileReader(portfolioFile));

            FileWriter fw = new FileWriter(tempFile);

            while((line = br.readLine()) != null) {

                String data[] = line.split(",");

                if(data[0].equalsIgnoreCase(username)
                        &&
                        data[1].equalsIgnoreCase(stockName)) {

                    int oldQuantity = Integer.parseInt(data[2]);

                    if(oldQuantity >= quantity) {

                        int remaining = oldQuantity - quantity;
                        int totalCredit = currentPrice * quantity;

                        System.out.println(BRIGHT_CYAN);
                        System.out.println("====================================================");
                        System.out.println("                SELL SUMMARY");
                        System.out.println("====================================================");
                        System.out.println(RESET);

                        System.out.println(BRIGHT_WHITE);
                        System.out.println("Stock Name    : " + stockName.toUpperCase());
                        System.out.println("Selling Price : ₹" + currentPrice);
                        System.out.println("Quantity Sold : " + quantity);
                        System.out.println("Total Credit  : ₹" + totalCredit);
                        System.out.println(RESET);

                        System.out.println(BRIGHT_BLUE);
                        System.out.println("Processing Transaction...");
                        System.out.println("Updating Portfolio...");
                        System.out.println(RESET);

                        System.out.println(BRIGHT_GREEN);
                        System.out.println("====================================================");
                        System.out.println("            TRANSACTION SUCCESSFUL");
                        System.out.println("====================================================");
                        System.out.println(RESET);

                        if(remaining > 0) {

                            fw.write(username + ","
                                    + stockName + ","
                                    + remaining + ","
                                    + data[3]);

                            fw.write("\n");
                        }

                        found = true;
                    }

                    else {

                        System.out.println(BRIGHT_RED);
                        System.out.println("====================================================");
                        System.out.println("              NOT ENOUGH SHARES");
                        System.out.println("====================================================");
                        System.out.println(RESET);

                        fw.write(line);
                        fw.write("\n");
                    }
                }

                else {
                    fw.write(line);
                    fw.write("\n");
                }
            }

            br.close();
            fw.close();

            portfolioFile.delete();
            tempFile.renameTo(portfolioFile);

            if(found) {

                FileWriter transaction =
                        new FileWriter("Transactions.txt", true);

                transaction.write(username +
                        " SOLD " +
                        stockName +
                        " Quantity " +
                        quantity);

                transaction.write("\n");
                transaction.close();

                System.out.println(BRIGHT_GREEN);
                System.out.println("====================================================");
                System.out.println("           STOCK SOLD SUCCESSFULLY");
                System.out.println("====================================================");
                System.out.println(RESET);
            }

            else {

                System.out.println(BRIGHT_RED);
                System.out.println("====================================================");
                System.out.println("               STOCK NOT FOUND");
                System.out.println("====================================================");
                System.out.println(RESET);
            }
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