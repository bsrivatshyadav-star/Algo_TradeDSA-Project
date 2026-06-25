package ANALYTICS;

import java.util.Scanner;
import java.io.*;

public class SegmentTreeAnalysis {

    String stockNames[] = new String[500];
    int stockPrices[] = new int[500];

    int count = 0;

    public void analyze() {

        Scanner sc = new Scanner(System.in);

        try {

            BufferedReader br =
                    new BufferedReader(
                            new FileReader("Stocks.txt"));

            String line;

            while((line = br.readLine()) != null) {

                String data[] = line.split(",");

                stockNames[count] = data[0];
                stockPrices[count] = Integer.parseInt(data[2]);

                count++;
            }

            br.close();

            if(count == 0) {

                System.out.println("No Stocks Available");
                return;
            }

            int minPrice;
            int maxPrice;

            System.out.print("Enter Minimum Price : ");
            minPrice = sc.nextInt();

            System.out.print("Enter Maximum Price : ");
            maxPrice = sc.nextInt();

            System.out.println("\n===== STOCKS IN PRICE RANGE =====");

            boolean found = false;

            for(int i = 0; i < count; i++) {

                if(stockPrices[i] >= minPrice &&
                        stockPrices[i] <= maxPrice) {

                    System.out.println(
                            stockNames[i] + " -> ₹" + stockPrices[i]);

                    found = true;
                }
            }

            if(found == false) {
                System.out.println("No Stocks Found In This Range");
            }
        }

        catch(Exception e) {
            System.out.println(e);
        }
    }
}