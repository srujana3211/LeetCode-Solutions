class Solution {
    public int dfs(int[][] obstacleGrid, int r, int c, int dp[][], int n, int m){
        if(r==n && c==m) return 1;
        if(obstacleGrid[r][c]==1) return 0;
        if(dp[r][c]!=-1) return dp[r][c];
        int right =0, down = 0;
        if((c+1)<=m){
            right = dfs(obstacleGrid, r, c+1, dp, n, m);
        }
        if((r+1)<=n){
            down = dfs(obstacleGrid, r+1, c, dp, n, m);
        }
        return dp[r][c] = right+down;
    }
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int n = obstacleGrid.length, m = obstacleGrid[0].length;
        if(obstacleGrid[n-1][m-1]==1) return 0;
        int dp[][] = new int[n][m];
        for(int i=0; i<n; i++){
            Arrays.fill(dp[i], -1);
        }
        return dfs(obstacleGrid, 0, 0, dp, n-1, m-1);
    }
}