import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Queue;

class Solution {
    public int shortCycle(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();
        int minCycle = Integer.MAX_VALUE;
        int[] dist = new int[V];
        int[] parent = new int[V];

        for (int start = 0; start < V; start++) {
            Arrays.fill(dist, -1);
            Arrays.fill(parent, -1);

            Queue<Integer> queue = new ArrayDeque<>();
            dist[start] = 0;
            queue.offer(start);

            while (!queue.isEmpty()) {
                int u = queue.poll();

                if (2 * dist[u] + 1 >= minCycle) {
                    continue;
                }

                for (int v : adj.get(u)) {
                    if (dist[v] == -1) {
                        dist[v] = dist[u] + 1;
                        parent[v] = u;
                        queue.offer(v);
                    } else if (parent[u] != v) {
                        int cycleLength = dist[u] + dist[v] + 1;
                        minCycle = Math.min(minCycle, cycleLength);
                        if (minCycle == 3) {
                            return 3;
                        }
                    }
                }
            }
        }

        return minCycle == Integer.MAX_VALUE ? -1 : minCycle;
    }
}