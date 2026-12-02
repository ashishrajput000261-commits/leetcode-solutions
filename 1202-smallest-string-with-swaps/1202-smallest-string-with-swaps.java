import java.util.*;

class Solution {
    private int[] parent;
    private int[] rank;

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // Group indices that can be swapped with one another
        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }

        // Collect characters of each connected component in a min-heap
        Map<Integer, PriorityQueue<Character>> components = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int root = find(i);
            components.computeIfAbsent(root, k -> new PriorityQueue<>()).offer(s.charAt(i));
        }

        // Place the smallest available character for each index's component
        char[] result = new char[n];
        for (int i = 0; i < n; i++) {
            result[i] = components.get(find(i)).poll();
        }

        return new String(result);
    }

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]); // Path compression
        }
        return parent[x];
    }

    private void union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);
        if (rootX == rootY) {
            return;
        }

        // Union by rank
        if (rank[rootX] < rank[rootY]) {
            parent[rootX] = rootY;
        } else if (rank[rootX] > rank[rootY]) {
            parent[rootY] = rootX;
        } else {
            parent[rootY] = rootX;
            rank[rootX]++;
        }
    }
}