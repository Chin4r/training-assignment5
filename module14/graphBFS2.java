package module14;
import java.util.*;

public class graphBFS2 {
        public static void main(String[] args) {
            int V = 4;
            ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

            for (int i = 0; i < V; i++)
                adj.add(new ArrayList<>());

            adj.get(0).add(1);
            adj.get(0).add(2);
            adj.get(1).add(3);

            boolean visited[] = new boolean[V];
            Queue<Integer> q = new LinkedList<>();

            q.add(0);
            visited[0] = true;

            while (!q.isEmpty()) {
                int node = q.poll();
                System.out.print(node + " ");

                for (int n : adj.get(node)) {
                    if (!visited[n]) {
                        visited[n] = true;
                        q.add(n);
                    }
                }
            }

    }
}
