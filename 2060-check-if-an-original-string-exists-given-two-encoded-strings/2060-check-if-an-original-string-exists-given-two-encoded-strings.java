class Solution {
    private boolean[][][] visited;
    private char[] a, b;
    private int n, m;
    private static final int OFFSET = 1000;

    public boolean possiblyEquals(String s1, String s2) {
        a = s1.toCharArray();
        b = s2.toCharArray();
        n = a.length;
        m = b.length;
        // diff is strictly in [-999, 999]; shift by OFFSET to index [1..1999]
        visited = new boolean[n + 1][m + 1][2000];
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == n && j == m) {
            return diff == 0;
        }
        if (visited[i][j][diff + OFFSET]) {
            return false;
        }
        visited[i][j][diff + OFFSET] = true;

        if (diff == 0) {
            // Remaining characters always add length >= 1 (digits are 1-9)
            if (i == n || j == m) {
                return false;
            }
            if (isDigit(a[i])) {
                int num = 0;
                for (int k = i; k < n && isDigit(a[k]); k++) {
                    num = num * 10 + (a[k] - '0');
                    if (dfs(k + 1, j, num)) {
                        return true;
                    }
                }
            } else if (isDigit(b[j])) {
                int num = 0;
                for (int k = j; k < m && isDigit(b[k]); k++) {
                    num = num * 10 + (b[k] - '0');
                    if (dfs(i, k + 1, -num)) {
                        return true;
                    }
                }
            } else if (a[i] == b[j]) {
                return dfs(i + 1, j + 1, 0);
            }
        } else if (diff < 0) {
            // s1 is behind s2: advance s1 to catch up
            if (i < n) {
                if (isDigit(a[i])) {
                    int num = 0;
                    for (int k = i; k < n && isDigit(a[k]); k++) {
                        num = num * 10 + (a[k] - '0');
                        if (dfs(k + 1, j, diff + num)) {
                            return true;
                        }
                    }
                } else {
                    return dfs(i + 1, j, diff + 1);
                }
            }
        } else {
            // diff > 0: s2 is behind s1, advance s2 to catch up
            if (j < m) {
                if (isDigit(b[j])) {
                    int num = 0;
                    for (int k = j; k < m && isDigit(b[k]); k++) {
                        num = num * 10 + (b[k] - '0');
                        if (dfs(i, k + 1, diff - num)) {
                            return true;
                        }
                    }
                } else {
                    return dfs(i, j + 1, diff - 1);
                }
            }
        }

        return false;
    }

    private boolean isDigit(char c) {
        return c >= '1' && c <= '9';
    }
}