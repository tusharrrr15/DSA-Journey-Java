
class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {

        boolean[] result = new boolean[requests.length];

        int[] parent = new int[n];

        // Initially, everyone belongs to their own group
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        for (int i = 0; i < requests.length; i++) {

            int u = find(parent, requests[i][0]);
            int v = find(parent, requests[i][1]);

            // Already in the same group
            if (u == v) {
                result[i] = true;
                continue;
            }

            boolean canBeFriends = true;

            // Check all restrictions
            for (int[] r : restrictions) {

                int x = find(parent, r[0]);
                int y = find(parent, r[1]);

                // Would merging u and v violate a restriction?
                if ((u == x && v == y) ||
                    (u == y && v == x)) {

                    canBeFriends = false;
                    break;
                }
            }

            if (canBeFriends) {
                result[i] = true;

                // Merge both groups
                parent[u] = v;
            } else {
                result[i] = false;
            }
        }

        return result;
    }

    // Find with path compression
    private int find(int[] parent, int x) {

        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }

        return parent[x];
    }
}
