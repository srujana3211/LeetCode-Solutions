class Solution {
    public boolean helper(int idx, String word, int i, int j, char[][] board, int len, int delr[], int delc[], int n, int m){
        if(idx==len) return true;
        if(i<0 || i>=n || j<0 || j>=m) return false;
        if(board[i][j]=='.' || word.charAt(idx)!=board[i][j]) return false;
        char temp = board[i][j];
        board[i][j] = '.';
        for(int t =0; t<4; t++){
            int ni = i+delr[t];
            int nj = j+delc[t];
            if(helper(idx+1, word, ni, nj, board, len, delr, delc, n, m)){
                return true;
            }
        }
        board[i][j] = temp;
        return false;
    }
    public boolean exist(char[][] board, String word) {
        int delr[] = {0, +1, 0, -1};
        int delc[] = {+1, 0, -1, 0};
        int n = board.length, m = board[0].length, i, j;
        for(i=0; i<n; i++){
            for(j=0; j<m; j++){
                if(board[i][j]==word.charAt(0)){
                    if(helper(0, word, i, j, board, word.length(), delr, delc, n, m)) return true;
                }
            }
        }
        return false;
    }
}