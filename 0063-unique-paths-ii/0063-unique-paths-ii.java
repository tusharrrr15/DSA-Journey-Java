class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        
        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;

        int [][] dp = new int [m][n];
        if(obstacleGrid[0][0] == 1 || obstacleGrid[m-1][n-1]==1) return 0;
        for(int[] row : dp){
            Arrays.fill(row,-1);
        }

        return solve(0,0,m,n,obstacleGrid,dp);
    }

    private int solve(int i, int j, int m, int n, int[][]obstacleGrid, int [][] dp){

        if(i>=m || j>=n) return 0;
        if(i == m-1 && j == n-1) return 1;
        if(obstacleGrid[i][j] == 1) return 0;
        if(dp[i][j] != -1) return dp[i][j];

        int right = solve(i, j+1, m, n, obstacleGrid, dp);
        int down = solve(i+1, j, m, n, obstacleGrid, dp);

        dp[i][j] = right+down;
        return dp[i][j];
    }
}