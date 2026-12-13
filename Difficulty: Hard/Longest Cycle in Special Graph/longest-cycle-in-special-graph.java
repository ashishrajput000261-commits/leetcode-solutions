import java.util.ArrayList;

class Solution {
    public int longestCycle(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int[] visitedTime = new int[n];
        int time = 1;
        int maxCycle = -1;

        for (int i = 0; i < n; i++) {
            if (visitedTime[i] != 0) {
                continue;
            }

            int startTime = time;
            int curr = i;

            while (curr != -1 && visitedTime[curr] == 0) {
                visitedTime[curr] = time++;
                curr = (!adj.get(curr).isEmpty()) ? adj.get(curr).get(0) : -1;
            }

            if (curr != -1 && visitedTime[curr] >= startTime) {
                maxCycle = Math.max(maxCycle, time - visitedTime[curr]);
            }
        }

        return maxCycle;
    }
}