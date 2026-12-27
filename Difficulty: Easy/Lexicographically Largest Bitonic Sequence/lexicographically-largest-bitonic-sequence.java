class Solution {
    public int[] bitonicArray(int n, int l, int r) {
        // Step 1: Check if valid sequence is possible
        if (n > 2L * (r - l) + 1) {
            return new int[]{-1};
        }

        int[] ans = new int[n];
        int idx = 0;

        // Step 2: Peak se pehle kitne elements aayenge
        int leftCount = (int) Math.max(1L, (long) n - 1 - (r - l));

        // Step 3a: Strictly Increasing part
        for (int i = r - leftCount; i < r; i++) {
            ans[idx++] = i;
        }

        // Step 3b: Peak element
        ans[idx++] = r;

        // Step 3c: Strictly Decreasing part
        int val = r - 1;
        while (idx < n) {
            ans[idx++] = val--;
        }

        return ans;
    }
}