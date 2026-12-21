class Solution {
    private String s1, s2;
    private boolean[][][] visited;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        // diff lies in [-999, 999], so offset it by 1000
        visited = new boolean[s1.length() + 1][s2.length() + 1][2000];
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        int n = s1.length(), m = s2.length();
        if (i == n && j == m) return diff == 0;

        // Any successful path returns immediately, so a revisited state has failed
        if (visited[i][j][diff + 1000]) return false;
        visited[i][j][diff + 1000] = true;

        // Read a number from s1
        int num = 0;
        for (int k = i; k < n && Character.isDigit(s1.charAt(k)); k++) {
            num = num * 10 + (s1.charAt(k) - '0');
            if (dfs(k + 1, j, diff + num)) return true;
        }

        // Read a number from s2
        num = 0;
        for (int k = j; k < m && Character.isDigit(s2.charAt(k)); k++) {
            num = num * 10 + (s2.charAt(k) - '0');
            if (dfs(i, k + 1, diff - num)) return true;
        }

        boolean letter1 = i < n && !Character.isDigit(s1.charAt(i));
        boolean letter2 = j < m && !Character.isDigit(s2.charAt(j));

        if (diff > 0) {
            // s2's letter is absorbed by s1's wildcards
            return letter2 && dfs(i, j + 1, diff - 1);
        }
        if (diff < 0) {
            // s1's letter is absorbed by s2's wildcards
            return letter1 && dfs(i + 1, j, diff + 1);
        }

        return letter1 && letter2
                && s1.charAt(i) == s2.charAt(j)
                && dfs(i + 1, j + 1, 0);
    }
}