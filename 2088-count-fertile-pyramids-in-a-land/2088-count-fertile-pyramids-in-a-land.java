class Solution {
    public int countPyramids(int[][] grid) {
        // bottom-to-top counts pyramids, top-to-bottom counts inverse ones
        return count(grid, grid.length - 1, -1) + count(grid, 0, 1);
    }

    private int count(int[][] grid, int start, int step) {
        int m = grid.length, n = grid[0].length;
        int[] prev = new int[n + 2];   // padded with 0 on both sides
        int[] curr = new int[n + 2];
        int total = 0;

        for (int i = start; i >= 0 && i < m; i += step) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    curr[j + 1] = 1 + Math.min(prev[j + 1],
                                      Math.min(prev[j], prev[j + 2]));
                    total += curr[j + 1] - 1;
                } else {
                    curr[j + 1] = 0;
                }
            }
            int[] tmp = prev;
            prev = curr;
            curr = tmp;
        }
        return total;
    }
}