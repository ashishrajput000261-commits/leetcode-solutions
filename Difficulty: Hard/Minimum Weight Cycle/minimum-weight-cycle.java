import java.util.*;

class Solution {
    public int findMinCycle(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int V = adj.size();
        int ans = Integer.MAX_VALUE;

        for (int u = 0; u < V; u++) {
            for (ArrayList<Integer> edge : adj.get(u)) {
                int v = edge.get(0);
                int w = edge.get(1);

                // Avoid checking the same undirected edge twice when distinct
                if (u > v) continue;

                int shortestPath = dijkstraWithoutEdge(V, adj, u, v, w);
                if (shortestPath != Integer.MAX_VALUE) {
                    ans = Math.min(ans, w + shortestPath);
                }
            }
        }

        return ans;
    }

    private int dijkstraWithoutEdge(int V, ArrayList<ArrayList<ArrayList<Integer>>> adj,
                                    int src, int dest, int skipWeight) {
        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        pq.offer(new int[]{src, 0});

        boolean skippedForward = false;
        boolean skippedBackward = false;

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int u = curr[0];
            int d = curr[1];

            if (d > dist[u]) continue;
            if (u == dest) return d;

            for (ArrayList<Integer> neighbor : adj.get(u)) {
                int v = neighbor.get(0);
                int weight = neighbor.get(1);

                // Skip only one instance of the chosen undirected edge (src, dest) with weight skipWeight
                if (!skippedForward && u == src && v == dest && weight == skipWeight) {
                    skippedForward = true;
                    continue;
                }
                if (!skippedBackward && u == dest && v == src && weight == skipWeight) {
                    skippedBackward = true;
                    continue;
                }

                if (dist[u] != Integer.MAX_VALUE && dist[u] + weight < dist[v]) {
                    dist[v] = dist[u] + weight;
                    pq.offer(new int[]{v, dist[v]});
                }
            }
        }

        return dist[dest];
    }
}