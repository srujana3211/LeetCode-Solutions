class Solution {
    public void helper(int[][] image, int sr, int sc, int color, int delrow[], int delcol[], int initial){
        Queue<int[]> q = new LinkedList<>();
        int n = image.length, m = image[0].length;
        q.add(new int[]{sr, sc});
        image[sr][sc] = color;
        while(!q.isEmpty()){
            int mat[] = q.remove();
            for(int i=0; i<4; i++){
                int row = mat[0]+delrow[i];
                int col = mat[1]+delcol[i];
                if(row>=0 && row<n && col>=0 && col<m && image[row][col]==initial){
                    q.add(new int[]{row, col});
                    image[row][col] = color;
                }
            }
        }
        return;
    }
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int n = image.length, m = image[0].length;
        int delrow[] = {-1, 0, 1, 0};
        int delcol[] = {0, 1, 0, -1};
        int initial = image[sr][sc];
        if(initial==color) return image;
        helper(image, sr, sc, color, delrow, delcol, initial);
        return image;
    }
}