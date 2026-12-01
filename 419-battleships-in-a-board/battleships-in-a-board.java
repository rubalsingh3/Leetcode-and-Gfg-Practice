class Solution {
    int m, n, res;
    int[][] dir = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    public int countBattleships(char[][] board) {
        m = board.length;
        n = board[0].length;

        res = 0;
        boolean[][] vis = new boolean[m][n];

        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(board[i][j] == 'X' && !vis[i][j]){
                    res++;
                    dfs(board, i, j, vis);
                    
                }
            }
        }
        
        
        return res;
    }
    public void dfs(char[][] board, int i, int j, boolean[][] vis){
        if(i < 0 || i >= m || j < 0 || j >= n || board[i][j] == '.' || vis[i][j]) return;

        vis[i][j] = true;

        for(int[] d : dir){
            dfs(board, i + d[0], j + d[1], vis);
        }
    }
}