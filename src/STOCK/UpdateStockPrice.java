package STOCK;

import java.util.Scanner;
import java.io.*;

public class UpdateStockPrice {

    public static final String RESET = "\u001B[0m";
    public static final String BRIGHT_CYAN = "\u001B[96m";
    public static final String BRIGHT_GREEN = "\u001B[92m";
    public static final String BRIGHT_RED = "\u001B[91m";
    public static final String BRIGHT_YELLOW = "\u001B[93m";
    public static final String BRIGHT_WHITE = "\u001B[97m";
    public static final String BRIGHT_BLUE = "\u001B[94m";

    public void update() {

        Scanner sc = new Scanner(System.in);
        File stockFile = new File("Stocks.txt");

        // FILE CHECK
        if(!stockFile.exists()) {

            System.out.println(BRIGHT_RED);
            System.out.println("====================================================");
            System.out.println("              NO STOCKS AVAILABLE");
            System.out.println("====================================================");
            System.out.println(RESET);

            return;
        }

        try {

            BufferedReader showReader =
                    new BufferedReader(
                            new FileReader(stockFile));

            String line;
            boolean hasStocks = false;

            // HEADER
            System.out.println();
            System.out.println(BRIGHT_CYAN);
            System.out.println("====================================================");
            System.out.println("              UPDATE STOCK PRICE");
            System.out.println("====================================================");
            System.out.println(RESET);

            // TABLE HEADER
            System.out.println(BRIGHT_YELLOW);

            System.out.printf("%-12s | %-10s | %-10s\n",
                    "STOCK",
                    "OLD PRICE",
                    "CURRENT");

            System.out.println("----------------------------------------------------");
            System.out.println(RESET);

            // DISPLAY STOCKS
            while((line = showReader.readLine()) != null) {

                String data[] = line.split(",");

                System.out.print(BRIGHT_WHITE);

                System.out.printf("%-12s | ₹%-9s | ₹%-9s\n",
                        data[0],
                        data[1],
                        data[2]);

                System.out.print(RESET);

                hasStocks = true;
            }

            showReader.close();

            if(hasStocks == false) {

                System.out.println(BRIGHT_RED);
                System.out.println("====================================================");
                System.out.println("              NO STOCKS AVAILABLE");
                System.out.println("====================================================");
                System.out.println(RESET);

                return;
            }

            String stockName;
            int newPrice;

            // INPUT STOCK NAME
            System.out.print(BRIGHT_YELLOW +
                    "Enter Stock Name To Update : " + RESET);
            stockName = sc.nextLine();

            // INPUT NEW PRICE
            System.out.print(BRIGHT_YELLOW +
                    "Enter New Price : ₹" + RESET);
            newPrice = sc.nextInt();

            File tempFile = new File("Temp.txt");

            BufferedReader br =
                    new BufferedReader(
                            new FileReader(stockFile));

            FileWriter fw = new FileWriter(tempFile);

            boolean found = false;

            while((line = br.readLine()) != null) {

                String data[] = line.split(",");

                if(data[0].equalsIgnoreCase(stockName)) {

                    int currentPrice = Integer.parseInt(data[2]);

                    fw.write(data[0] + "," +
                            data[1] + "," +
                            newPrice + "," +
                            newPrice);

                    fw.write("\n");

                    found = true;

                    int difference = newPrice - currentPrice;

                    double growth =
                            ((double) difference / currentPrice) * 100;

                    // REPORT HEADER
                    System.out.println(BRIGHT_CYAN);
                    System.out.println("====================================================");
                    System.out.println("             STOCK UPDATE REPORT");
                    System.out.println("====================================================");
                    System.out.println(RESET);

                    // STOCK DETAILS
                    System.out.println(BRIGHT_WHITE);
                    System.out.println("Stock Name     : " + data[0]);
                    System.out.println("Previous Price : ₹" + currentPrice);
                    System.out.println("Updated Price  : ₹" + newPrice);

                    if(difference > 0) {

                        System.out.println(BRIGHT_GREEN);
                        System.out.println("Profit         : +₹" + difference);
                        System.out.println("Growth %       : +" +
                                String.format("%.2f", growth) + "%");
                        System.out.println("Market Trend   : BULLISH");
                        System.out.println(RESET);
                    }

                    else if(difference < 0) {

                        System.out.println(BRIGHT_RED);
                        System.out.println("Loss           : ₹" + difference);
                        System.out.println("Growth %       : " +
                                String.format("%.2f", growth) + "%");
                        System.out.println("Market Trend   : BEARISH");
                        System.out.println(RESET);
                    }

                    else {

                        System.out.println(BRIGHT_YELLOW);
                        System.out.println("No Price Change");
                        System.out.println("Market Trend   : STABLE");
                        System.out.println(RESET);
                    }
                }

                else {
                    fw.write(line);
                    fw.write("\n");
                }
            }

            br.close();
            fw.close();

            stockFile.delete();
            tempFile.renameTo(stockFile);

            // SUCCESS MESSAGE
            if(found) {

                System.out.println(BRIGHT_GREEN);
                System.out.println("====================================================");
                System.out.println("        STOCK PRICE UPDATED SUCCESSFULLY");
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