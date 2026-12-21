class Solution {
    private boolean[][][] visited;
    private String s1, s2;
    private int n1, n2;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.n1 = s1.length();
        this.n2 = s2.length();
        // diff is bounded in [-999, 999], offset by 1000 -> [1, 1999]
        this.visited = new boolean[n1 + 1][n2 + 1][2000];
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == n1 && j == n2) {
            return diff == 0;
        }
        if (visited[i][j][diff + 1000]) {
            return false;
        }
        visited[i][j][diff + 1000] = true;

        // Both strings are aligned and start with the same literal letter
        if (diff == 0 && i < n1 && j < n2
                && !Character.isDigit(s1.charAt(i))
                && s1.charAt(i) == s2.charAt(j)) {
            if (dfs(i + 1, j + 1, 0)) {
                return true;
            }
        }

        // s1 is behind or aligned: advance s1
        if (diff <= 0 && i < n1) {
            if (Character.isDigit(s1.charAt(i))) {
                int num = 0;
                for (int k = i; k < n1 && Character.isDigit(s1.charAt(k)); k++) {
                    num = num * 10 + (s1.charAt(k) - '0');
                    if (dfs(k + 1, j, diff + num)) {
                        return true;
                    }
                }
            } else if (diff < 0) {
                if (dfs(i + 1, j, diff + 1)) {
                    return true;
                }
            }
        }

        // s2 is behind or aligned: advance s2
        if (diff >= 0 && j < n2) {
            if (Character.isDigit(s2.charAt(j))) {
                int num = 0;
                for (int k = j; k < n2 && Character.isDigit(s2.charAt(k)); k++) {
                    num = num * 10 + (s2.charAt(k) - '0');
                    if (dfs(i, k + 1, diff - num)) {
                        return true;
                    }
                }
            } else if (diff > 0) {
                if (dfs(i, j + 1, diff - 1)) {
                    return true;
                }
            }
        }

        return false;
    }
}
