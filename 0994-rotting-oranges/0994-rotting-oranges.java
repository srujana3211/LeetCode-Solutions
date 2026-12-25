class Tuple{
    int r, c, count;
    Tuple(int r, int c, int count){
        this.r = r;
        this.c = c;
        this.count = count;
    }
}
class Solution {
    public int orangesRotting(int[][] grid) {
        int dr[] = {0, +1, 0, -1};
        int dc[] = {+1, 0, -1, 0};
        int n = grid.length, m = grid[0].length;
        Queue<Tuple> q = new LinkedList<>();
        int i, j, ans =0;
        int vis[][] = new int[n][m];
        for(i=0; i<n; i++){
            for(j=0; j<m; j++){
                if(grid[i][j]==2){
                    vis[i][j] = 1;
                    q.add(new Tuple(i, j, 0));
                }
            }
        }
        while(!q.isEmpty()){
            Tuple t = q.remove();
            int row = t.r, col = t.c;
            for(i=0; i<4; i++){
                int nr = row + dr[i];
                int nc = col + dc[i];
                ans = Math.max(ans, t.count);
                if(nr>=0 && nr<n && nc>=0 && nc<m && grid[nr][nc]==1 && vis[nr][nc]==0){
                    q.add(new Tuple(nr, nc, t.count+1));
                    vis[nr][nc] = 1;
                }
            }
        }
        for(i=0; i<n; i++){
            for(j=0; j<m; j++){
                if(vis[i][j]==0 && grid[i][j]==1) return -1;
            }
        }
        return ans;
    }
}