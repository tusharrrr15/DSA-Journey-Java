class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] P = new long[n + 1];
        long[] C = new long[n + 1];
        for (int i = 0; i < n; i++) {
            P[i + 1] = P[i] + nums[i];
            C[i + 1] = C[i] + cost[i];
        }

        long[] dp = new long[n + 1];
        java.util.Arrays.fill(dp, Long.MAX_VALUE);
        dp[0] = 0;

        for (int j = 1; j <= n; j++) {
            for (int i = 0; i < j; i++) {
                long val = dp[i]
                        + P[j] * (C[j] - C[i])
                        + (long) k * (C[n] - C[i]);
                if (val < dp[j]) {
                    dp[j] = val;
                }
            }
        }
        return dp[n];
    }
}