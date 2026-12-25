import java.util.Arrays;

class Solution {
    public int minDeques(int[] arr) {
        int n = arr.length;
        if (n <= 1) return n;

        // Pair each element with its original index and sort by value
        int[][] pairs = new int[n][2];
        for (int i = 0; i < n; i++) {
            pairs[i][0] = arr[i];
            pairs[i][1] = i;
        }
        Arrays.sort(pairs, (a, b) -> Integer.compare(a[0], b[0]));

        int deques = 1;
        boolean increasing = false; // Each deque starts in decreasing-index mode

        for (int i = 1; i < n; i++) {
            int prevIdx = pairs[i - 1][1];
            int currIdx = pairs[i][1];

            if (!increasing) {
                if (currIdx > prevIdx) {
                    increasing = true; // Reached the bottom of the V-shape
                }
            } else {
                if (currIdx < prevIdx) {
                    // Cannot extend this deque; start a new one
                    deques++;
                    increasing = false;
                }
            }
        }

        return deques;
    }
}