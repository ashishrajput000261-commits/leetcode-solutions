class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int idx = 0;
        int n = s.length();

        for (String word : words) {
            for (int j = 0; j < word.length(); j++) {
                // If s ends mid-word or characters don't match
                if (idx == n || s.charAt(idx) != word.charAt(j)) {
                    return false;
                }
                idx++;
            }
            // If we matched the entire string s at the end of a word
            if (idx == n) {
                return true;
            }
        }

        return false;
    }
}