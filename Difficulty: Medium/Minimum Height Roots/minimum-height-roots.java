import java.util.*;

class Solution {
    public ArrayList<Integer> minHeightRoot(ArrayList<ArrayList<Integer>> adj) {
        int v = adj.size();
        ArrayList<Integer> result = new ArrayList<>();

        if (v == 1) {
            result.add(0);
            return result;
        }

        int[] degree = new int[v];
        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0; i < v; i++) {
            degree[i] = adj.get(i).size();
            if (degree[i] == 1) {
                queue.offer(i);
            }
        }

        int remainingNodes = v;
        while (remainingNodes > 2) {
            int leafCount = queue.size();
            remainingNodes -= leafCount;

            for (int i = 0; i < leafCount; i++) {
                int leaf = queue.poll();
                for (int neighbor : adj.get(leaf)) {
                    degree[neighbor]--;
                    if (degree[neighbor] == 1) {
                        queue.offer(neighbor);
                    }
                }
            }
        }

        result.addAll(queue);
        return result;
    }
}