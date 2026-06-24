import java.util.*;

public class RetailMindGraph {

    static void bfs(List<List<Integer>> graph) {

        boolean visited[] = new boolean[4];

        Queue<Integer> q = new LinkedList<>();

        q.add(0);
        visited[0] = true;

        String names[] = {
                "Supplier",
                "Store1",
                "Store2",
                "Store3"
        };

        System.out.println("BFS Traversal:");

        while (!q.isEmpty()) {

            int node = q.poll();

            System.out.print(names[node] + " ");

            for (int n : graph.get(node)) {

                if (!visited[n]) {
                    visited[n] = true;
                    q.add(n);
                }
            }
        }
    }

    static void dfs(int node,
                    boolean visited[],
                    List<List<Integer>> graph,
                    String names[]) {

        visited[node] = true;

        System.out.print(names[node] + " ");

        for (int n : graph.get(node)) {

            if (!visited[n]) {
                dfs(n, visited, graph, names);
            }
        }
    }

    public static void main(String[] args) {

        List<List<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < 4; i++) {
            graph.add(new ArrayList<>());
        }

        graph.get(0).add(1);
        graph.get(0).add(2);
        graph.get(1).add(2);
        graph.get(2).add(3);

        bfs(graph);

        System.out.println();

        boolean visited[] = new boolean[4];

        String names[] = {
                "Supplier",
                "Store1",
                "Store2",
                "Store3"
        };

        System.out.println("\nDFS Traversal:");

        dfs(0, visited, graph, names);
    }
}