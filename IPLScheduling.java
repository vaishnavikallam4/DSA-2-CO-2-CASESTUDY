import java.util.*;

public class IPLScheduling {

    // BFS Algorithm
    static void bfs(int start, List<List<Integer>> graph, String[] stadiums) {

        boolean[] visited = new boolean[graph.size()];
        Queue<Integer> q = new LinkedList<>();

        visited[start] = true;
        q.add(start);

        System.out.print("BFS Traversal: ");

        while (!q.isEmpty()) {

            int node = q.poll();

            System.out.print(stadiums[node] + " -> ");

            for (int nbr : graph.get(node)) {

                if (!visited[nbr]) {

                    visited[nbr] = true;
                    q.add(nbr);
                }
            }
        }

        System.out.println("END");
    }

    // DFS Algorithm
    static void dfs(int node,
                    boolean[] visited,
                    List<List<Integer>> graph,
                    String[] stadiums) {

        visited[node] = true;

        System.out.print(stadiums[node] + " -> ");

        for (int nbr : graph.get(node)) {

            if (!visited[nbr]) {

                dfs(nbr, visited, graph, stadiums);
            }
        }
    }

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println(" IPL Match Scheduling System");
        System.out.println("=================================");

        // Match Schedule
        System.out.println("\nScheduled Matches:");

        System.out.println("M1 : MI vs RCB  -> Wankhede");
        System.out.println("M2 : CSK vs MI  -> Chepauk");
        System.out.println("M3 : RCB vs CSK -> Chinnaswamy");

        // Stadium Names
        String[] stadiums = {
                "Wankhede",
                "Chinnaswamy",
                "Chepauk"
        };

        int V = 3;

        List<List<Integer>> graph =
                new ArrayList<>();

        for (int i = 0; i < V; i++) {

            graph.add(new ArrayList<>());
        }

        // Connections
        graph.get(0).add(1);
        graph.get(1).add(0);

        graph.get(1).add(2);
        graph.get(2).add(1);

        System.out.println("\n=================================");
        System.out.println(" Stadium Connectivity Analysis");
        System.out.println("=================================\n");

        bfs(0, graph, stadiums);

        System.out.print("DFS Traversal: ");

        boolean[] visited =
                new boolean[V];

        dfs(0, visited, graph, stadiums);

        System.out.println("END");
    }
}
