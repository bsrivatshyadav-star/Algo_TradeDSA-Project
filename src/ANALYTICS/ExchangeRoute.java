package ANALYTICS;

import java.util.*;

public class ExchangeRoute {

    String exchanges[] = {
            "NSE",
            "BSE",
            "MCX",
            "NASDAQ",
            "NYSE"
    };

    int graph[][] = {
            {0,5,3,0,0},
            {5,0,0,8,0},
            {3,0,0,2,6},
            {0,8,2,0,4},
            {0,0,6,4,0}
    };

    public void findRoute() {

        Scanner sc = new Scanner(System.in);

        System.out.println("\n====================================");
        System.out.println("       FIND CHEAPEST ROUTE");
        System.out.println("====================================");

        System.out.println("\nAvailable Exchanges:");

        for(String e : exchanges) {
            System.out.println(e);
        }

        System.out.print("\nEnter Source Exchange : ");
        String source = sc.nextLine().toUpperCase();

        System.out.print("Enter Destination Exchange : ");
        String destination = sc.nextLine().toUpperCase();

        int src = getIndex(source);
        int dest = getIndex(destination);

        if(src == -1 || dest == -1) {
            System.out.println("\nInvalid Exchange");
            return;
        }

        dijkstra(src, dest);
    }

    public void dijkstra(int src, int dest) {

        int distance[] = new int[5];
        boolean visited[] = new boolean[5];
        int parent[] = new int[5];

        Arrays.fill(distance, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);

        distance[src] = 0;

        for(int i = 0; i < 5 - 1; i++) {

            int min = minimumDistance(distance, visited);
            visited[min] = true;

            for(int j = 0; j < 5; j++) {

                if(graph[min][j] != 0 &&
                        !visited[j] &&
                        distance[min] != Integer.MAX_VALUE &&
                        distance[min] + graph[min][j] < distance[j]) {

                    distance[j] = distance[min] + graph[min][j];
                    parent[j] = min;
                }
            }
        }

        System.out.println("\nMinimum Cost : ₹" + distance[dest]);

        System.out.print("Best Route : ");
        printPath(parent, dest);

        System.out.println();
    }

    public int minimumDistance(int distance[], boolean visited[]) {

        int min = Integer.MAX_VALUE;
        int index = -1;

        for(int i = 0; i < 5; i++) {

            if(!visited[i] && distance[i] < min) {
                min = distance[i];
                index = i;
            }
        }

        return index;
    }

    public void printPath(int parent[], int node) {

        if(parent[node] == -1) {
            System.out.print(exchanges[node]);
            return;
        }

        printPath(parent, parent[node]);
        System.out.print(" → " + exchanges[node]);
    }

    public int getIndex(String name) {

        for(int i = 0; i < 5; i++) {

            if(exchanges[i].equalsIgnoreCase(name)) {
                return i;
            }
        }

        return -1;
    }
}