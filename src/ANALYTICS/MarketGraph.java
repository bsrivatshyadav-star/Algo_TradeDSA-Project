package ANALYTICS;

import java.io.*;
import java.util.*;

public class MarketGraph {

    String stocks[] = new String[100];
    String sectors[] = new String[100];
    int graph[][] = new int[100][100];
    boolean visited[] = new boolean[100];
    int count = 0;

    public void analyze() {

        Scanner sc = new Scanner(System.in);

        loadData();
        buildGraph();

        String stockName;

        System.out.println("\n================================================");
        System.out.println("         MARKET DEPENDENCY ANALYSIS");
        System.out.println("================================================");

        System.out.print("\nEnter Stock Name : ");
        stockName = sc.nextLine().toUpperCase();

        int index = getIndex(stockName);

        if(index == -1) {
            System.out.println("\nStock Not Found");
            return;
        }

        for(int i = 0; i < count; i++) {
            visited[i] = false;
        }

        System.out.println("\nFinding similar stocks...");
        System.out.println("================================================");
        System.out.println("      RELATED STOCKS IN SAME MARKET SECTOR");
        System.out.println("================================================");

        dfs(index);
    }

    public void loadData() {

        try {

            BufferedReader br =
                    new BufferedReader(
                            new FileReader("StockSector.txt"));

            String line;

            while((line = br.readLine()) != null) {

                line = line.trim();

                // Skip empty lines
                if(line.isEmpty()) {
                    continue;
                }

                String data[] = line.split(",");

                // Skip invalid lines
                if(data.length < 2) {

                    System.out.println("Invalid Entry Found: " + line);
                    continue;
                }

                stocks[count] = data[0].trim();
                sectors[count] = data[1].trim();

                count++;
            }

            br.close();
        }

        catch(Exception e) {
            System.out.println("Error : " + e);
        }
    }

    public void buildGraph() {

        for(int i = 0; i < count; i++) {

            for(int j = i + 1; j < count; j++) {

                if(sectors[i].equalsIgnoreCase(sectors[j])) {

                    graph[i][j] = 1;
                    graph[j][i] = 1;
                }
            }
        }
    }

    public void dfs(int node) {

        visited[node] = true;

        System.out.println(
                stocks[node] + " [" + sectors[node] + "]");

        for(int i = 0; i < count; i++) {

            if(graph[node][i] == 1 &&
                    visited[i] == false) {

                dfs(i);
            }
        }
    }

    public int getIndex(String stockName) {

        for(int i = 0; i < count; i++) {

            if(stocks[i].equalsIgnoreCase(stockName)) {
                return i;
            }
        }

        return -1;
    }
}