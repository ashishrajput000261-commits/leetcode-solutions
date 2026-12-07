import java.util.Arrays;

class Solution {
    public int findCheapestCost(int n, int[][] edges, int src, int dst, int k) {
        if (src == dst) {
            return 0;
        }

        final int INF = (int) 1e9;
        int[] dist = new int[n];
        Arrays.fill(dist, INF);
        dist[src] = 0;

        // At most k intermediate nodes => at most k + 1 edges
        for (int step = 0; step <= k; step++) {
            int[] nextDist = Arrays.copyOf(dist, n);

            for (int[] edge : edges) {
                int u = edge[0];
                int v = edge[1];
                int w = edge[2];

                if (dist[u] != INF && dist[u] + w < nextDist[v]) {
                    nextDist[v] = dist[u] + w;
                }
            }

            dist = nextDist;
        }

        return dist[dst] == INF ? -1 : dist[dst];
    }
}