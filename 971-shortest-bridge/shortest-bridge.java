class Solution {
    int n;
    int[][] dir = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
    public int shortestBridge(int[][] grid) {
        n = grid.length;
        boolean[][] vis = new boolean[n][n];

        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                if(grid[i][j] == 1){
                    dfs(grid, i, j, vis);
                    return bfs(grid, vis);
                }
            }
        }
        return -1;
    }
    public boolean isValid(int i, int j){
        return i >= 0 && i < n && j >= 0 && j < n;
    }

    public void dfs(int[][] grid, int i, int j, boolean[][] vis){
        if(!isValid(i, j) || grid[i][j] == 0 || vis[i][j]){
            return;
        }

        vis[i][j] = true;

        for(int[] d : dir){
            dfs(grid, i + d[0], j + d[1], vis);
        }
    }

    public int bfs(int[][] grid, boolean[][] vis){
        Queue<int[]> q = new LinkedList<>();

        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                if(vis[i][j]){
                    q.offer(new int[]{i, j});
                }
            }
        }

        int flips = 0;

        while(!q.isEmpty()){
            int size = q.size();

            for(int i = 0; i < size; i++){
                int[] cell = q.poll();
                
                for(int[] d : dir){
                    int nr = cell[0] + d[0];
                    int nc = cell[1] + d[1];

                    if(isValid(nr, nc) && !vis[nr][nc]){
                        vis[nr][nc] = true;

                        if(grid[nr][nc] == 1){
                            return flips;
                        }
                        q.offer(new int[]{nr, nc});
                    }
                }
            }
            flips++;
        }            
        return -1;
    }
}