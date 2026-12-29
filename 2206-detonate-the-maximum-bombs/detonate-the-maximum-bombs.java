class Solution {
    public int maximumDetonation(int[][] bombs) {
        int n = bombs.length;

        List<List<Integer>> graph = new ArrayList<>();
        for(int i = 0; i < n; i++){
            graph.add(new ArrayList<>());
        }

        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                if(i == j) continue;

                long dx = (long) bombs[i][0] - bombs[j][0];
                long dy = (long) bombs[i][1] - bombs[j][1];

                long dis = dx * dx + dy * dy;
                long rad = (long) bombs[i][2] * bombs[i][2];

                if(dis <= rad){
                    graph.get(i).add(j);
                }
            }
        }
        int res = 0;

        for(int i = 0; i < n; i++){
            boolean[] vis = new boolean[n];

            int count = dfs(graph, i, vis);

            res = Math.max(res, count);
        }

        return res;
    }
    public int dfs(List<List<Integer>> graph, int node, boolean[] vis){
        vis[node] = true;
        int count = 1;

        for(int neigh : graph.get(node)){
            if(!vis[neigh]){
                count += dfs(graph, neigh, vis);
            }
        }
        return count;
    }
}