class Solution {
    int m, n;
    int dir[][] = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public boolean exist(char[][] board, String word) {
        m = board.length;
        n = board[0].length;

        boolean[][] vis = new boolean[m][n];

        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(board[i][j] == word.charAt(0)){
                    if(dfs(board, i, j, word, 0, vis)){
                        return true;
                    }
                }
            }
        }
        return false;
    }
    public boolean dfs(char[][] board, int i, int j, String word, int index, boolean[][] vis){
        if(index == word.length()) return true;
        if(i < 0 || i >= m || j < 0 || j >= n || board[i][j] != word.charAt(index) || vis[i][j]){
            return false;
        }

        vis[i][j] = true;

        for(int[] d : dir){
            if(dfs(board, i + d[0], j + d[1], word, index +1, vis)){
                return true;
            }
        }

        vis[i][j] = false;
        return false;
    }
}