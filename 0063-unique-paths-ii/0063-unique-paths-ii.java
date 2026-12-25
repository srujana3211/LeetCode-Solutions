class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int n = obstacleGrid.length, m = obstacleGrid[0].length;
        if(obstacleGrid[n-1][m-1]==1) return 0;
        int dp[][] = new int[n+1][m+1];
        for(int r = n-1; r>=0; r--){
            for(int c= m-1; c>=0; c--){
                if(obstacleGrid[r][c]==1){
                    dp[r][c] = 0;
                    continue;
                }
                if (r == n-1 && c == m-1){
                    dp[r][c] = 1;
                    continue;
                }
                int right =0, down = 0;
                if((c+1)<m){
                    right = dp[r][c+1];
                }
                if((r+1)<n){
                    down = dp[r+1][c];
                }
                dp[r][c] = right+down;
            }
        }
        return dp[0][0];
    }
}