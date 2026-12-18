import java.util.*;

class Solution {
    public ArrayList<Integer> shortestPath(ArrayList<ArrayList<ArrayList<Integer>>> adj, int src, int dest) {
        int V = adj.size();
        // 1-based indexing: adj.get(0) corresponds to vertex 1, adj.get(i) to vertex i+1
        long[] dist = new long[V + 1];
        Arrays.fill(dist, Long.MAX_VALUE);
        dist[dest] = 0;

        // Min-heap storing {distance, vertex}
        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));
        pq.offer(new long[]{0, dest});

        while (!pq.isEmpty()) {
            long[] curr = pq.poll();
            long d = curr[0];
            int u = (int) curr[1];

            if (d > dist[u]) continue;

            for (ArrayList<Integer> edge : adj.get(u - 1)) {
                int v = edge.get(0);
                int w = edge.get(1);
                if (dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                    pq.offer(new long[]{dist[v], v});
                }
            }
        }

        ArrayList<Integer> path = new ArrayList<>();
        // If src is unreachable from dest
        if (dist[src] == Long.MAX_VALUE) {
            path.add(-1);
            return path;
        }

        // Reconstruct lexicographically smallest shortest path from src to dest
        int curr = src;
        path.add(curr);

        while (curr != dest) {
            int nextNode = Integer.MAX_VALUE;
            for (ArrayList<Integer> edge : adj.get(curr - 1)) {
                int v = edge.get(0);
                int w = edge.get(1);
                if (dist[v] != Long.MAX_VALUE && dist[curr] == dist[v] + w) {
                    nextNode = Math.min(nextNode, v);
                }
            }
            curr = nextNode;
            path.add(curr);
        }

        return path;
    }
}