class Solution {
    private int[] parent;

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]]; // path compression (halving)
            x = parent[x];
        }
        return x;
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;

        // Union all pairs
        for (List<Integer> p : pairs) {
            int a = find(p.get(0));
            int b = find(p.get(1));
            if (a != b) parent[a] = b;
        }

        // Count characters per component: cnt[root][c]
        // Use a map from root -> int[26] to keep memory small
        int[][] count = new int[n][];
        for (int i = 0; i < n; i++) {
            int r = find(i);
            if (count[r] == null) count[r] = new int[26];
            count[r][s.charAt(i) - 'a']++;
        }

        // Fill result: for each index in increasing order, take the
        // smallest remaining character from its component
        char[] res = new char[n];
        int[] ptr = new int[n]; // current smallest char pointer per root
        for (int i = 0; i < n; i++) {
            int r = find(i);
            int[] c = count[r];
            int k = ptr[r];
            while (c[k] == 0) k++;
            res[i] = (char) ('a' + k);
            c[k]--;
            ptr[r] = k;
        }

        return new String(res);
    }
}