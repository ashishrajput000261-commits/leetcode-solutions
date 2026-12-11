class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        
        if (n > m) {
            return false;
        }
        
        // pref[i] = earliest index in t immediately after matching s[0...i-1]
        int[] pref = new int[n + 1];
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            if (j < m) {
                j++;
                pref[i + 1] = j;
            } else {
                for (int k = i + 1; k <= n; k++) {
                    pref[k] = m + 1;
                }
                break;
            }
        }
        
        // Already a subsequence with 0 replacements
        if (pref[n] <= m) {
            return true;
        }
        
        // Match suffix from right to left and check if replacing s[i] works
        int suffStart = m;
        for (int i = n - 1; i >= 0; i--) {
            if (pref[i] < suffStart) {
                return true;
            }
            
            int ptr = suffStart - 1;
            while (ptr >= 0 && t.charAt(ptr) != s.charAt(i)) {
                ptr--;
            }
            if (ptr < 0) {
                break;
            }
            suffStart = ptr;
        }
        
        return false;
    }
}