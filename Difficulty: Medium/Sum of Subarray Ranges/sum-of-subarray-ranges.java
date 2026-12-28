import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int subarrayRanges(int[] arr) {
        int n = arr.length;
        long sumMax = 0;
        long sumMin = 0;
        Deque<Integer> stack = new ArrayDeque<>();

        // 1. Sum of subarray maximums (Monotonic Decreasing Stack)
        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() && (i == n || arr[stack.peek()] <= arr[i])) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                int right = i;
                long count = (long) (mid - left) * (right - mid);
                sumMax += count * arr[mid];
            }
            stack.push(i);
        }

        stack.clear();

        // 2. Sum of subarray minimums (Monotonic Increasing Stack)
        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() && (i == n || arr[stack.peek()] >= arr[i])) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                int right = i;
                long count = (long) (mid - left) * (right - mid);
                sumMin += count * arr[mid];
            }
            stack.push(i);
        }

        return (int) (sumMax - sumMin);
    }
}