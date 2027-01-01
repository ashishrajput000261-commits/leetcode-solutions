class Solution {
    public int minDecreasingSub(ArrayList<Integer> arr) {
        int n = arr.size();
        int[] tails = new int[n];
        int size = 0;

        for (int num : arr) {
            int left = 0;
            int right = size;

            // Binary search for the first element strictly greater than num
            while (left < right) {
                int mid = left + (right - left) / 2;
                if (tails[mid] > num) {
                    right = mid;
                } else {
                    left = mid + 1;
                }
            }

            // Place num at the found position
            tails[left] = num;

            // If num is greater than or equal to all tails, start a new subsequence
            if (left == size) {
                size++;
            }
        }

        return size;
    }
}