class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefNums = new long[n + 1];
        long[] prefCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefNums[i + 1] = prefNums[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }

        // dp[l] = minimum cost to divide the suffix nums[l..n-1]
        long[] dp = new long[n + 1];
        dp[n] = 0;

        for (int l = n - 1; l >= 0; l--) {
            long minTotal = Long.MAX_VALUE;
            long remainingCostSum = prefCost[n] - prefCost[l];
            long cutPenalty = k * remainingCostSum;

            for (int r = l; r < n; r++) {
                long subarrayCostSum = prefCost[r + 1] - prefCost[l];
                long currentCost = prefNums[r + 1] * subarrayCostSum + cutPenalty + dp[r + 1];
                minTotal = Math.min(minTotal, currentCost);
            }
            dp[l] = minTotal;
        }

        return dp[0];
    }
}