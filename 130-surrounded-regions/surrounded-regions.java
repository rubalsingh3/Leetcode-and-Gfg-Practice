class Solution {
    int m, n;
    int[][] dir = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    public void solve(char[][] board) {
        m = board.length;
        n = board[0].length;

        boolean[][] vis = new boolean[m][n];

        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if((i == 0 || j == 0 || i == m-1 || j == n-1) && board[i][j] == 'O'){
                    dfs(board, i, j, vis);
                }
            }
        }

        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(board[i][j] == 'O' && !vis[i][j]){
                    board[i][j] = 'X';
                }
            }
        }
    }

    public void dfs(char[][] board, int i, int j, boolean[][] vis){
        if(i < 0 || i >= m || j < 0 || j >= n || vis[i][j] || board[i][j] == 'X') return;
        
        vis[i][j] = true;

        for(int[] d : dir){
            dfs(board, i + d[0], j + d[1], vis);
        }
    }
}