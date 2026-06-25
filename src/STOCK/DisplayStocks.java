package STOCK;

import java.io.*;

public class DisplayStocks {

    // DARK THEME COLORS
    public static final String RESET = "\u001B[0m";
    public static final String BRIGHT_CYAN = "\u001B[96m";
    public static final String BRIGHT_GREEN = "\u001B[92m";
    public static final String BRIGHT_RED = "\u001B[91m";
    public static final String BRIGHT_YELLOW = "\u001B[93m";
    public static final String BRIGHT_WHITE = "\u001B[97m";
    public static final String BRIGHT_BLUE = "\u001B[94m";

    BST tree = new BST();
    int totalStocks = 0;

    public void display() {

        loadStocks();

        // NO STOCKS
        if(totalStocks == 0) {

            System.out.println(BRIGHT_RED);
            System.out.println("====================================================");
            System.out.println("              NO STOCKS AVAILABLE");
            System.out.println("====================================================");
            System.out.println(RESET);

            return;
        }

        // HEADER
        System.out.println();
        System.out.println(BRIGHT_CYAN);
        System.out.println("====================================================");
        System.out.println("                  STOCK MARKET");
        System.out.println("====================================================");
        System.out.println(RESET);

        // TABLE HEADER
        System.out.println(BRIGHT_YELLOW);

        System.out.printf(
                "%-10s %-25s %-15s\n",
                "ID",
                "STOCK NAME",
                "PRICE");

        System.out.println("----------------------------------------------------");
        System.out.println(RESET);

        // DISPLAY STOCKS
        tree.inorder(tree.root);

        // FOOTER
        System.out.println(BRIGHT_CYAN);
        System.out.println("====================================================");
        System.out.println("            TOTAL STOCKS : " + totalStocks);
        System.out.println("====================================================");
        System.out.println(RESET);
    }

    // LOAD STOCKS
    public void loadStocks() {

        try {

            File file = new File("Stocks.txt");

            if(!file.exists()) {
                return;
            }

            BufferedReader br =
                    new BufferedReader(
                            new FileReader(file));

            String line;

            while((line = br.readLine()) != null) {

                String data[] = line.split(",");

                tree.root =
                        tree.insert(tree.root,
                                data[0],
                                Integer.parseInt(data[1]));

                totalStocks++;
            }

            br.close();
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