import java.util.Arrays;

class Solution {
    int getMinDiff(int[] arr, int k) {
        int n = arr.length;
        if (n == 1) {
            return 0;
        }

        Arrays.sort(arr);

        // Initial difference without changing relative order (all +k or all -k)
        int ans = arr[n - 1] - arr[0];

        int smallest = arr[0] + k;
        int largest = arr[n - 1] - k;

        for (int i = 0; i < n - 1; i++) {
            // Tower height cannot become negative after decreasing by k
            if (arr[i + 1] - k < 0) {
                continue;
            }

            int min = Math.min(smallest, arr[i + 1] - k);
            int max = Math.max(largest, arr[i] + k);

            ans = Math.min(ans, max - min);
        }

        return ans;
    }
}